<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`java/PoliciaContactos.java`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/paginas-amarillas-policia-nac.cmd` / `windows/paginas-amarillas-policia-nac.ps1`, o el proyecto .NET: `dotnet/PoliciaContactos.csproj` | `powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-policia-nac.ps1 --list` · `windows\paginas-amarillas-policia-nac.cmd` |
| Android (APK) | `android/paginas-amarillas-policia-nac.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/paginas-amarillas-policia-nac.sh` | `bash termux/paginas-amarillas-policia-nac.sh --install` · `bash termux/paginas-amarillas-policia-nac.sh --list` · `bash termux/paginas-amarillas-policia-nac.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/paginas-amarillas-policia-nac · GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-policia-nac
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->
