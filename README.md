# TuPerifericos — EP4 y EP5 (DSY1105)
Aplicación de inventario de periféricos: login, consulta y CRUD de productos, ingresos/salidas, historial y dólar. Kotlin, Compose, MVVM, Retrofit, Spring Boot y H2 persistente. Se conservan las pantallas originales; Room queda como código legado sin uso en el repositorio remoto.

## Integrantes y colaboración
Completar nombres reales, número de equipo, URL GitHub y evidencia real de Trello. No se incluyen commits ni evidencias ficticias.

## Ejecutar en Windows
1. Instalar JDK 17, Maven y Android Studio con SDK 35.
2. Abrir dos terminales desde esta carpeta. En la primera: `cd backend/ms-usuarios` y `mvn spring-boot:run`. En la segunda: `cd backend/ms-inventario` y `mvn spring-boot:run`.
3. Abrir esta carpeta en Android Studio, sincronizar Gradle y ejecutar en emulador Android. El emulador usa 10.0.2.2 para acceder al PC. Para teléfono físico cambiar las URL de RetrofitService a la IP LAN del PC y permitir los puertos en el firewall.
4. Login demo: encargado@tuperifericos.cl / encargado123 o ventas@tuperifericos.cl / ventas123.
5. En panel, Gestionar productos: crear un producto nuevo, editarlo y eliminarlo antes de registrar movimientos. Los productos con historial no se eliminan. Registrar ingreso/salida desde el flujo original. Consultar dólar desde panel (requiere internet).

## Endpoints
- Usuarios :8081 POST /login (usuario, clave).
- Inventario :8082 GET /productos, POST /productos, PUT /productos/{id}, DELETE /productos/{id}, GET /movimientos, POST /movimientos, POST /inicializar (carga demo una vez).
- API externa GET https://mindicador.cl/api (campo dolar.valor).
- H2 guarda archivos bajo data/ de cada servicio. Inventario y movimientos comparten servicio para mantener la actualización de stock en una transacción.

## Pruebas y APK
En terminal Windows: `gradlew.bat testDebugUnitTest` y `gradlew.bat assembleRelease`. APK esperado: app/build/outputs/apk/release/app-release.apk. Pruebas JUnit incluidas para reglas de cantidad; cobertura global del 80% aún no demostrada. La llave app/demo-release.jks es exclusivamente académica, con contraseña pública de demostración demo123456, alias demo. No usar para producción. Capturar el APK y resultado de pruebas reales después de compilar.

## Limitaciones
No se compiló ni ejecutó en emulador en el entorno de generación (sin SDK Android ni Maven). No se incluye APK binario. Autenticación de demostración sin tokens ni protección de endpoints, HTTP local; no apto para producción. El historial inicial remoto se reconstruye como stock inicial, no migra los movimientos de ejemplo de Room. Verificar la integración antes de entregar. No modificar el repositorio después del plazo de la pauta.
