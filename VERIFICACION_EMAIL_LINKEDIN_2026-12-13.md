# Verificación email + LinkedIn — paginas_amarillas_emprpubmad (v1.1.0, 2026-12-13)

Actualización masiva de la serie `paginas_amarillas_*`: búsqueda por correo y LinkedIn, verificación de correos e importación desde `sc_env_can (open)/enviados.json`.

- LinkedIn corporativo asignado: `https://www.linkedin.com/company/comunidad-de-madrid`
- Filas con LinkedIn tras la actualización: 164
- Correos con MX correcto en esta pasada: 52
- Correos importados desde enviados.json: 110

## Importados desde enviados.json

- `acceso.universidad@upm.es`
- `admisiongrado@upm.es`
- `ag.politicasvivienda@madrid.es`
- `ag.umam@madrid.es`
- `ana.munuera@emtmadrid.es`
- `ana@madrid.es`
- `asanchez@emtmadrid.es`
- `becas.mec@upm.es`
- `bertacaceres3@madrid.es`
- `cdturismo@madrid.es`
- `cepade@upm.es`
- `clientes@canaldeisabelsegunda.es`
- `cmsusera@madrid.es`
- `coie.practicas@upm.es`
- `comunicacion@canaldeisabelsegunda.es`
- `comunicacion@madrid.es`
- `comunicacion@telemadrid.es`
- `consultoria@emtmadrid.es`
- `dafmucm@ucm.es`
- `decmed@ucm.es`
- `dg.ambibliotecas@madrid.es`
- `dg.contraser@madrid.es`
- `dg.economia@madrid.es`
- `dg.regjururbanistico@madrid.es`
- `dgaciudadania@madrid.es`
- `dgactivculturales@madrid.es`
- `dgalcaldia@madrid.es`
- `dgarquitectura@madrid.es`
- `dgazv@madrid.es`
- `dgcirculacion@madrid.es`
- `dgcocg@madrid.es`
- `dgcomercio@madrid.es`
- `dgconservacionvias@madrid.es`
- `dgcostesgestpersonal@madrid.es`
- `dgdelespaciopublico@madrid.es`
- `dgdeporte@madrid.es`
- `dgedificacion@madrid.es`
- `dgejv@madrid.es`
- `dgemprendimiento@madrid.es`
- `dgfuncionpublica@madrid.es`
- `dggurbanistica@madrid.es`
- `dgie@madrid.es`
- `dgigualdad@madrid.es`
- `dginclusionsocial@madrid.es`
- `dgmayores@madrid.es`
- `dgorgregjuridico@madrid.es`
- `dgpartciudadana@madrid.es`
- `dgpatrimonio@madrid.es`
- `dgplaneamiento@madrid.es`
- `dgplanestrategico@madrid.es`
- `dgplanificacion@madrid.es`
- `dgplaniymovi@madrid.es`
- `dgpoliticafinanciera@madrid.es`
- `dgpresupuestos@madrid.es`
- `dgseguridad@madrid.es`
- `dgslimpiezayresiduos@madrid.es`
- `dgsostenibilidadyca@madrid.es`
- `dgssservcoordjcoadva@madrid.es`
- `dgtransparenciayc@madrid.es`
- `dgvivienda@madrid.es`
- `diego.bayo@emtmadrid.es`
- `diego.garcia@emtmadrid.es`
- `doctorado@upm.es`
- `dulcechacon6@madrid.es`
- `elenaarnedo3@madrid.es`
- `elenaarnedo6@madrid.es`
- `formacion.continua@upm.es`
- `gabinetealcaldia@madrid.es`
- `gabriel.carrasco@emtmadrid.es`
- `geoportal@madrid.es`
- `germed@ucm.es`
- `gestion.academica@upm.es`
- `identificador@alumnos.upm.es`
- `identificador@dominio.upm.es`
- `identificador@upm.es`
- `idmsanfermin@madrid.es`
- `informacion.medicina@uam.es`
- `ismael.casillas@emtmadrid.es`
- `javier@madrid.es`
- `jesus.gil@emtmadrid.es`
- `jose@madrid.es`
- `luciassaornil1@madrid.es`
- `lucreciaperez1@madrid.es`
- `mariatelo1@madrid.es`
- `marta.campomanes@emtmadrid.es`
- `natalia.chiarri@emtmadrid.es`
- `nombre.apellido@upm.es`
- `ntestimonios@madrid.es`
- `oficinadigital@madrid.es`
- `oficinaverde@madrid.es`
- `oficprotecciondatos@madrid.es`
- `pablo.rubio@uam.es`
- `paisajeypatrimonio@madrid.es`
- `paula@madrid.es`
- `proambiental@madrid.es`
- `proteccion.datos@emvs.es`
- `rehabilitacion@madrid.es`
- `relacionesinstitucionales@emtmadrid.es`
- `saltaempleo@madrid.es`
- `samur@madrid.es`
- `secre.alumnos@med.ucm.es`
- `secre.doctorado@ucm.es`
- `secre.ttpp@ucm.es`
- `secretaria.vinternacional@upm.es`
- `sergio.fernandez@emtmadrid.es`
- `sganalisisurbano@madrid.es`
- `sgtransfurbana@madrid.es`
- `titulocertificado@ucm.es`
- `titulos.propios@upm.es`
- `tramitacion.master.oficial@upm.es`

## Corréos con sintaxis válida pero SIN registro MX (revisar)

- `contacto@fundacion.madrid.org`

## Ficheros de datos

- CSV `data/empresas_publicas_madrid.csv`: 202 filas, 164 con LinkedIn

## Idiomas de documentación

- es: `README.md`
- en: `docs/README.en.md`
- eu: `docs/README.eu.md`
- ast: `docs/README.ast.md`

## Búsqueda por correo / LinkedIn

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```


Nota: `email_verificacion` = `ok_mx` (sintaxis + MX), `sintaxis_ok_sin_mx`, `sintaxis_invalida` o `sin_correo_publicado`. La titularidad de los correos importados desde enviados.json se infiere del localpart/dominio y debe confirmarse en la fuente oficial. No se han añadido perfiles personales de LinkedIn sin verificación concluyente.
