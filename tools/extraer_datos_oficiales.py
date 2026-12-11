#!/usr/bin/env python3
"""
Extrae las empresas/entidades públicas de la Comunidad de Madrid desde el
Portal de Transparencia (página «Sector Público Autonómico», Ley de
Presupuestos 2026) y genera data/empresas_publicas_madrid.csv y .json.

Uso:
    python3 tools/extraer_datos_oficiales.py
    python3 tools/extraer_datos_oficiales.py --solo-prueba   # 3 entidades

Los datos de contacto y la persona de referencia (titular/responsable,
presidente o consejero delegado cuando consta) se toman de la ficha oficial
de cada entidad. Verifica siempre el dato en la web oficial antes de usarlo
profesionalmente: los cargos cambian.
"""
import argparse, csv, html, json, re, subprocess, sys, time
from pathlib import Path

BASE = "https://www.comunidad.madrid"
SECTOR_URL = BASE + "/transparencia/organizacion-recursos/sector-publico-autonomico"
RAIZ = Path(__file__).resolve().parent.parent
SALIDA_CSV = RAIZ / "data" / "empresas_publicas_madrid.csv"
SALIDA_JSON = RAIZ / "data" / "empresas_publicas_madrid.json"
FECHA = time.strftime("%Y-%m-%d")

# Subunidades internas que aparecen enlazadas pero NO son entidades propias.
SUBUNIDADES = {
    "subdireccion-general-operaciones-0", "subdireccion-general-servicios",
    "gerencia-canal-isabel-ii-ente-publico", "consejero-delegado-metro-sa",
    "secretaria-general-metro-sa", "direccion-seguridad-y-proteccion-civil-metro-sa",
    "direccion-marca-y-medios-metro-sa", "direccion-explotacion-ferroviaria-metro-sa",
    "direccion-recursos-humanos-y-contratacion", "consejero-delegado-canal-isabel-ii-sa",
    "consejero-delegado-canal-extensia-sau",
}

CATEGORIAS = [
    ("Entes de Derecho público de régimen especial", "Ente público"),
    ("Entes de Derecho público sometidos al derecho privado", "Ente público"),
    ("Sociedades Mercantiles", "Sociedad mercantil pública"),
    ("Consorcios", "Consorcio"),
    ("Fundaciones", "Fundación"),
    ("Universidades públicas", "Universidad pública"),
]

def descargar(url):
    r = subprocess.run(["curl", "-Ls", "--max-time", "25", "-A", "Mozilla/5.0", url],
                       capture_output=True, text=True)
    return r.stdout or ""

def a_texto(h):
    h = re.sub(r"<script.*?</script>", " ", h, flags=re.S)
    h = re.sub(r"<style.*?</style>", " ", h, flags=re.S)
    return html.unescape(" ".join(re.sub(r"<[^>]+>", " ", h).split()))

def limpiar_direccion(t):
    t = re.sub(r"Transportes próximos:\s*Consorcio Regional de Transportes\s*", "", t)
    t = re.sub(r"Transportes próximos:\s*", "", t)
    return t.strip(" ·|")

def extraer_ficha(url):
    h = descargar(url)
    txt = a_texto(h)
    d = {"direccion": "", "telefono": "", "email": "", "web": "", "consejeria": "",
         "persona_referencia": "", "actividad": ""}
    m = re.search(r"Consejería adscripción:\s*(.+?)(?=\s+(?:Titular|Responsable|Competencias|El |La |Los |Las |Web|Página|Portal|Transportes próximos|Correo|Email|Teléfono|Fax)\b)", txt)
    if m:
        d["consejeria"] = m.group(1).strip()
        resto = txt[m.end():m.end() + 420]
        resto = re.split(r"\b(?:Competencias|Normativa aplicable|Teléfono|Email|Correo electrónico|Fax)\b", resto)[0]
        resto = re.sub(r"^(?:de (?:la|el) [A-ZÁÉÍÓÚ][^ ]+(?: [^ ]+){0,2})", "", resto)
        d["direccion"] = limpiar_direccion(resto)[:160]
    m = re.search(r"Teléfono:\s*([0-9][0-9 ]{7,14})", txt)
    if m: d["telefono"] = m.group(1).strip()
    m = re.search(r"[\w.+-]+@[\w-]+\.[\w.-]+", txt)
    if m: d["email"] = m.group(0)
    # Web externa enlazada desde la ficha
    for href, texto in re.findall(r'href="(https?://[^"]+)"[^>]*>(.*?)</a>', h, flags=re.S):
        if "comunidad.madrid" in href or "madrid.org" in href: continue
        t = html.unescape(re.sub(r"<[^>]+>", " ", texto)).strip()
        if re.search(r"web|portal|p[aá]gina", t, re.I) or len(t) < 3:
            d["web"] = href; break
    # Persona de referencia: titular/responsable, o presidente/consejero delegado
    for patron, cargo in [
        (r"Presidente del Consejo de Administración:\s*D\.?\s*([A-ZÁÉÍÓÚÑ][A-Za-zÁÉÍÓÚáéíóúñü ]{3,50})", "Presidente/a del Consejo de Administración"),
        (r"Consejero Delegado(?: de [^:]+)?:\s*D\.?\s*([A-ZÁÉÍÓÚÑ][A-Za-zÁÉÍÓÚáéíóúñü ]{3,50})", "Consejero/a delegado/a"),
        (r"(?:Titular|Responsable|Presidente|Director Gerente|Director/a Gerente|Rector):\s*(?:Dr\.|Dra\.|D\.|Dña\.)?\s*([A-ZÁÉÍÓÚÑ][A-Za-zÁÉÍÓÚáéíóúñü]+(?: [A-ZÁÉÍÓÚÑ][A-Za-zÁÉÍÓÚáéíóúñü]+){1,4})", "Titular/responsable (Portal de Transparencia)"),
    ]:
        m = re.search(patron, txt)
        if m:
            nombre = " ".join(m.group(1).split()).strip(" .")
            nombre = re.sub(r"\s+(Consejería|Competencias|Normativa|Web|Página|Fundación|Universidad|Consorcio|Agencia|Portal).*$", "", nombre)
            palabras = nombre.split()
            if palabras and palabras[0] in ("Entidad", "La", "El", "Los", "Las", "En", "Sin"): continue
            # Un nombre propio español rara vez supera 5 palabras
            nombre = " ".join(palabras[:5])
            if len(nombre.split()) >= 2:
                d["persona_referencia"] = f"{nombre} ({cargo})"; break
    # Actividad: primera frase descriptiva tras el nombre en la ficha
    m = re.search(r"(?:^|\s)((?:El Instituto|La Agencia|La Fundación|El Consorcio|La Universidad|El Canal|Metro|La Comunidad)[^.]{20,220}\.)", txt)
    if m: d["actividad"] = m.group(1).strip()[:230]
    return d

def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--solo-prueba", action="store_true", help="solo 3 entidades")
    args = ap.parse_args()

    h_seccion = descargar(SECTOR_URL)
    txt_seccion = a_texto(h_seccion)
    enlaces = re.findall(r'href="(/transparencia/unidad-organizativa-responsable/([^"/]+))"[^>]*>(.*?)</a>', h_seccion, flags=re.S)

    # Clasificar por orden de aparición entre los encabezados de categoría
    posiciones = []
    for titulo, tipo in CATEGORIAS:
        i = txt_seccion.find(titulo)
        posiciones.append((i, tipo))
    SOCIEDADES = ("Planifica Madrid", "Madrid Activa", "Metro de Madrid", "Agencia Logística",
                  "Canal de Isabel II, S.A", "Canal Extensia", "Canal Gestión Lanzarote",
                  "Madrid Cultura y Turismo", "Radio Televisión Madrid", "Ciudad Residencial Universitaria",
                  "Universitas XXI", "Alcalingua", "Centro Superior de Investigación del Automóvil")
    def tipo_de(nombre):
        n = nombre.lower()
        if n.startswith("universidad") or n.startswith("fundación general de la universidad"): return "Universidad pública" if not n.startswith("fundación") else "Fundación"
        if n.startswith("fundación"): return "Fundación"
        if n.startswith("consorcio"): return "Consorcio"
        if any(s.lower() in n for s in SOCIEDADES): return "Sociedad mercantil pública"
        if n.startswith("agencia") or "servicio madrileño de salud" in n or "canal de isabel ii, ente" in n: return "Ente público / Agencia"
        return "Entidad pública"
    SECTORES = [
        (("metro",), "Transporte ferroviario urbano"),
        (("canal de isabel", "extensia", "gestión lanzarote"), "Agua potable y saneamiento"),
        (("radio televisión", "telemadrid"), "Medios públicos de comunicación"),
        (("imdea energía", "fundación de la energía"), "Energía e I+D"),
        (("imdea agua",), "Agua e I+D"),
        (("imdea",), "Investigación y desarrollo (institutos IMDEA)"),
        (("universidad",), "Educación superior e investigación"),
        (("hospital",), "Salud e investigación biomédica"),
        (("orcam", "ballet", "orquesta"), "Cultura y artes escénicas"),
        (("vivienda",), "Vivienda"),
        (("ciberseguridad",), "Ciberseguridad"),
        (("administración digital",), "Administración digital"),
        (("logística",), "Logística e infraestructuras"),
        (("emergencias", "112"), "Emergencias"),
        (("salud", "sanitaria"), "Sanidad"),
        (("discapacidad",), "Apoyo a personas con discapacidad"),
        (("deporte",), "Deporte"),
        (("poesía",), "Cultura y literatura"),
        (("carpetania", "molinos", "móstoles sur", "parla este", "bañuelo", "leganés", "la fortuna", "rivas", "tecnogetafe", "montencinar", "ciudad universitaria", "consorcio urbanístico"), "Desarrollo urbanístico"),
        (("planifica madrid",), "Proyectos y obras públicas"),
        (("madrid activa",), "Promoción económica"),
        (("madrid cultura y turismo",), "Cultura y turismo"),
        (("parque científico",), "Parques científicos y tecnología"),
        (("conocimiento madri",), "Ciencia y conocimiento"),
        (("competitividad",), "Competitividad empresarial"),
        (("mediación",), "Mediación y arbitraje"),
        (("automóvil",), "Automoción y seguridad vial"),
        (("universitas xxi",), "Tecnología universitaria"),
        (("madroño", "bibliotecaria"), "Cooperación bibliotecaria"),
        (("alcalá de henares patrimonio",), "Patrimonio histórico"),
        (("atención primaria", "investigación biomédica", "investigación e innovación biosanitaria"), "Investigación sanitaria"),
    ]
    def sector_de(nombre, consejeria, actividad):
        if actividad: return actividad
        n = nombre.lower()
        for claves, sector in SECTORES:
            if any(c in n for c in claves): return sector
        return consejeria or "Consultar ficha oficial"

    vistas, filas = set(), []
    for ruta, slug, nombre_html in enlaces:
        nombre = html.unescape(" ".join(re.sub(r"<[^>]+>", " ", nombre_html).split()))
        if slug in vistas or slug in SUBUNIDADES or len(nombre) < 4: continue
        vistas.add(slug)
        if " en liquidación" in nombre or "sin actividad" in nombre:
            estado = "En liquidación / sin actividad"
            nombre = nombre.replace(", en liquidación", "").replace(" (sin actividad o en proceso de liquidación)", "").strip()
        else:
            estado = "Activa"
        url = BASE + ruta
        print(f"[{len(filas)+1}] {nombre} …", flush=True)
        f = extraer_ficha(url)
        filas.append({
            "id": len(filas) + 1, "nombre": nombre, "tipo": tipo_de(nombre),
            "ambito": "Comunidad de Madrid", "sector_actividad": sector_de(nombre, f["consejeria"], f["actividad"]),
            "consejeria_adscripcion": f["consejeria"], "direccion": f["direccion"],
            "telefono": f["telefono"], "email": f["email"], "web": f["web"],
            "persona_referencia": f["persona_referencia"] or "Consultar organigrama oficial",
            "estado": estado, "fuente_url": url, "fecha_verificacion": FECHA,
        })
        if args.solo_prueba and len(filas) >= 3: break
        time.sleep(0.15)

    # Entidades municipales y consorcios destacados (Ayuntamiento de Madrid)
    municipales = [
        ("Empresa Municipal de Transportes de Madrid", "EMT Madrid", "Transporte urbano (autobús)",
         "Calle Cerro de la Plata, 4, 28007 Madrid", "915 068 960", "", "https://www.emtmadrid.es/Home",
         "Consultar organigrama oficial (emtmadrid.es)"),
        ("Madrid Destino, Cultura, Turismo y Negocio, S.A.U.", "Madrid Destino", "Cultura, turismo y eventos municipales",
         "Calle Conde Duque, 9-11, 28004 Madrid", "", "", "https://www.madrid.es",
         "Consultar organigrama oficial (madrid.es)"),
        ("Empresa Municipal de la Vivienda y Suelo de Madrid (EMVS Madrid)", "EMVS Madrid", "Vivienda pública municipal",
         "Calle Palos de Moguer, 11, 28014 Madrid", "915 167 500", "", "https://www.emvs.es/",
         "Consultar organigrama oficial (emvs.es)"),
        ("Mercamadrid, S.A.", "Mercamadrid", "Mercado mayorista agroalimentario",
         "Avenida de Madrid, s/n, 28053 Madrid", "+34 917 850 000", "mercamadrid@mercamadrid.es", "https://www.mercamadrid.es/",
         "Consultar organigrama oficial (mercamadrid.es)"),
        ("IFEMA Madrid (Consorcio)", "IFEMA Madrid", "Ferias, congresos y eventos",
         "Avenida del Partenón, 5, 28042 Madrid", "91 722 50 00", "", "https://www.ifema.es/",
         "Presidencia del Comité Ejecutivo (ifema.es)"),
        ("Consorcio Regional de Transportes de Madrid", "CRTM", "Planificación del transporte público regional",
         "Plaza del Descubrimiento, 6, 28004 Madrid", "", "", "https://www.crtm.es/",
         "Dirección Gerencia (crtm.es)"),
        ("Madrid Espacios y Congresos, S.A.U.", "Madrid Espacios y Congresos", "Palacios de congresos municipales",
         "Avenida de la Capital de España, 7, 28042 Madrid", "", "", "https://www.madrid.es",
         "Consultar organigrama oficial (madrid.es)"),
    ]
    if not args.solo_prueba:
        for nombre, sig, act, dire, tel, mail, web, pers in municipales:
            if any(f["nombre"] == nombre for f in filas): continue
            filas.append({
                "id": len(filas) + 1, "nombre": nombre,
                "tipo": "Sociedad mercantil pública municipal" if "S.A" in nombre or "EMT" in sig or "EMVS" in nombre else "Consorcio / organismo",
                "ambito": "Ayuntamiento de Madrid" if "IFEMA" not in nombre and "Regional" not in nombre else "Comunidad y Ayuntamiento de Madrid",
                "sector_actividad": act, "consejeria_adscripcion": "", "direccion": dire,
                "telefono": tel, "email": mail, "web": web, "persona_referencia": pers,
                "estado": "Activa", "fuente_url": web, "fecha_verificacion": FECHA,
            })

    campos = list(filas[0].keys()) if filas else []
    SALIDA_CSV.parent.mkdir(parents=True, exist_ok=True)
    with open(SALIDA_CSV, "w", newline="", encoding="utf-8") as fh:
        w = csv.DictWriter(fh, fieldnames=campos, quoting=csv.QUOTE_MINIMAL)
        w.writeheader(); w.writerows(filas)
    with open(SALIDA_JSON, "w", encoding="utf-8") as fh:
        json.dump(filas, fh, ensure_ascii=False, indent=2)
    print(f"\nOK: {len(filas)} entidades -> {SALIDA_CSV} y {SALIDA_JSON}")

if __name__ == "__main__":
    main()
