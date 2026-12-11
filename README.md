# Escalafón

App Android de práctica para la Prueba Nacional de nombramiento docente (Perú). Es la página `app/src/main/assets/index.html` dentro de un WebView: funciona sin internet y guarda el progreso en el teléfono.

Las preguntas son de elaboración propia, basadas en documentos oficiales del MINEDU citados en cada explicación; no son preguntas oficiales.

## Cómo obtener el APK
Cada cambio en `main` compila el APK con GitHub Actions y lo publica en **Releases** como `Escalafon.apk`.

## Firma
`keystore/escalafon.jks` firma todas las versiones con la misma clave, para que cada APK nuevo se instale encima del anterior sin perder el progreso. Es una clave solo para uso personal; si algún día se publica en Play Store, hay que crear una clave nueva y guardarla como secreto.
