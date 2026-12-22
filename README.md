# Escalafón

App Android de práctica para la Prueba Nacional de nombramiento docente (Perú). Es la página `app/src/main/assets/index.html` dentro de un WebView: funciona sin internet y guarda el progreso en el teléfono.

Las preguntas son de elaboración propia, basadas en documentos oficiales del MINEDU citados en cada explicación; no son preguntas oficiales.

## Cómo obtener el APK
Cada cambio en `main` compila el APK con GitHub Actions y lo publica en **Releases** como `Escalafon.apk`.

## Firma
El APK se firma con `keystore/escalafon-v3.p12`. El archivo está protegido con una contraseña larga que **no** está en el repositorio: vive en el secreto de GitHub Actions `KEYSTORE_PASSWORD`. Sin ese secreto la compilación se detiene con un aviso. Todas las versiones usan la misma clave, así que cada APK nuevo se instala encima del anterior.

Las claves anteriores (`escalafon.jks` y `escalafon-v2.p12`, en el historial) ya no se usan.

## Google Play
La rama `play-store` compila `Escalafon-play.aab` con el flujo **Compilar AAB para Google Play** (se descarga desde Actions; no toca Releases). Apunta a API 36, no pide permiso de internet y numera sus versiones desde 1001. La política de privacidad está en la rama `gh-pages`.
