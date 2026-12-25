# Instrucciones para agentes

-   No modificar archivos ni implementar hasta autorización explícita.
-   Leer todos los documentos antes de programar estan en la carpeta /docs.
-   Kotlin, Jetpack Compose, Room, capas
    presentación/dominio/datos.
-   Dinero como `Long` en unidades menores; nunca `Float`/`Double`.
-   Usar transacciones para operaciones relacionadas; mantener IDs
    internos estables y migraciones probadas.
-   No borrar físicamente movimientos anulados ni historial financiero.
-   No duplicar gasto al pagar tarjetas.
-   No registrar datos financieros sensibles ni contraseñas en logs.
-   No incorporar P1/P2/P3 en P0 sin aprobación.
-   No implementar conexión automática con bancos ni sincronización de movimientos bancarios sin aprobación explícita de producto; la conciliación P1 se limita a movimientos locales.
-   Al terminar cada tarea, informar archivos modificados, pruebas,
    resultados y pendientes.
