# Espejo automático y bidireccional GitHub ↔ GitLab

El repositorio vive en dos sitios a la vez:

- 🌐 **GitHub (principal):** https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid
- 🦊 **GitLab (espejo):** https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid

Puedes trabajar en cualquiera de los dos: los cambios se propagan automáticamente al otro en **ambas direcciones**, incluidas creación y borrado de ramas y etiquetas.

## Cómo está configurado

```
   push a GitHub ──► GitHub Actions (.github/workflows/mirror-a-gitlab.yml)
                     clon --mirror limpio + push --mirror
                     con token de proyecto de GitLab (secreto GITLAB_TOKEN)
                                   │
                                   ▼
                              GitLab ◄── push directo a GitLab
                                   │
                                   ▼
                     push mirror nativo de GitLab (remote mirror)
                     + job de respaldo en .gitlab-ci.yml (variable
                       enmascarada GH_MIRROR_TOKEN)
                                   │
                                   ▼
                                GitHub
```

### 1) GitHub → GitLab (GitHub Actions)

- Workflow: [`.github/workflows/mirror-a-gitlab.yml`](../.github/workflows/mirror-a-gitlab.yml), se dispara en cada `push`.
- Hace un `git clone --mirror` del repositorio público en un directorio limpio y empuja con `git push --mirror` a GitLab usando el secreto `GITLAB_TOKEN` de GitHub.
- El token es un **token de acceso al proyecto de GitLab de mínimo privilegio** (solo `read_repository`/`write_repository` de este proyecto, caduca el **2027-12-11**). Se creó por API (`POST /projects/:id/access_tokens`). Un clon espejo limpio es necesario porque `actions/checkout` crea refs `origin/*` ocultas que GitLab rechaza («deny updating a hidden ref») y no trae todas las ramas.
- Sin el secreto, el paso se omite y el workflow termina correctamente (el espejo queda inactivo sin romper la CI).

> Nota: se intentó también el *pull mirror* nativo de GitLab (`PUT /projects/:id/mirror/pull`), pero la API devolvió `403 Forbidden` para este proyecto (configurado como push mirror / política de la instancia). La vía de GitHub Actions es además inmediata (se ejecuta al hacer push, sin esperar al intervalo de sincronización del pull mirror).

### 2) GitLab → GitHub (push mirror nativo de GitLab)

- Configurado en GitLab como **remote mirror de tipo push** (API `POST /projects/:id/remote_mirrors`, habilitado, `only_protected_branches=false`), con la URL de GitHub autenticada mediante token. En la interfaz de GitLab la URL aparece enmascarada (`https://*****:*****@github.com/...`).
- Es **independiente de la cuota de CI** de GitLab.com: funciona aunque los pipelines estén en `ci_quota_exceeded`.
- Como respaldo existe además el job `mirror-a-github` de [`.gitlab-ci.yml`](../.gitlab-ci.yml) (clon `--mirror` limpio + push a GitHub con la variable enmascarada `GH_MIRROR_TOKEN`). Los jobs de GitLab llevan `allow_failure: true` porque la cuota gratuita de CI del grupo puede agotarse; en GitHub Actions la CI principal (Java + .NET) sí corre en cada push.

### ¿Hay riesgo de bucle infinito?

No: un `push --mirror` sobre refs que ya están sincronizadas en destino no envía nada («Everything up-to-date») y no genera un nuevo evento de push. La cadena empuje → espejo → espejo inverso termina en el primer paso sin cambios.

## Verificación realizada (2026-12-11)

Se comprobó empíricamente con ramas temporales creadas **solo en un lado**:

1. Rama `prueba-espejo-gl` creada solo en GitLab → apareció en GitHub en segundos (push mirror nativo; estado del mirror: `finished`, sin errores).
2. Rama `prueba-espejo-gh` creada solo en GitHub → apareció en GitLab tras ejecutarse el workflow de espejo.
3. Borrado de ambas ramas de prueba en GitHub → el borrado se propagó a GitLab (`main` quedó como única rama en ambos).
4. `main` en local, GitHub y GitLab apuntan al mismo commit en todo momento tras la sincronización.

En local puedes ver los remotos con `git remote -v` (`origin` = GitHub, `gitlab` = GitLab) y hacer `git fetch origin` / `git fetch gitlab` para comprobar que ambos `main` coinciden.

## Rotación de tokens

Los valores nunca se guardan en el repositorio; solo en los ajustes secretos de cada plataforma (GitHub Secrets / variables de CI de GitLab / URL enmascarada del mirror). Para rotarlos:

1. **Token de GitLab (GitHub → GitLab):** crea un token nuevo en GitLab → *Settings → Access tokens* del proyecto (ámbitos `read_repository`, `write_repository`), y actualiza el secreto:
   ```bash
   gh secret set GITLAB_TOKEN --repo BENDER35/paginas-amarillas-empresas-publicas-madrid
   ```
   (te pedirá/pega el valor; revoca el antiguo en GitLab). Caducidad actual: **2027-12-11** — renovar antes.
2. **Token de GitHub (GitLab → GitHub):** actualiza la URL del push mirror en GitLab → *Settings → Repository → Mirroring*, y la variable de CI `GH_MIRROR_TOKEN` si se usa el job de respaldo.
3. Tras rotar, repite la prueba rápida: crea una rama temporal en un lado, comprueba que aparece en el otro y bórrala.

## Solución de problemas

- «deny updating a hidden ref»: el espejo se está haciendo desde un checkout con refs `origin/*`; usa el clon `--mirror` limpio de los workflows.
- Pipelines de GitLab en `ci_quota_exceeded`: cuota gratuita agotada del grupo en gitlab.com; el espejo nativo sigue funcionando y la CI principal corre en GitHub Actions.
- El workflow «Mirror to GitLab» dice «GITLAB_TOKEN no definido»: falta el secreto en GitHub (paso 1 de rotación).
