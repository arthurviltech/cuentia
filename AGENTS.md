# Instrucciones para agentes

-   No modificar archivos ni implementar hasta autorización explícita.
-   Leer todos los documentos de `docs/` antes de programar.
-   Kotlin, Jetpack Compose, Room, capas
    presentación/dominio/datos.
-   Dinero como `Long` en unidades menores; nunca `Float`/`Double`.
-   Usar transacciones para operaciones relacionadas; mantener IDs
    internos estables y migraciones probadas.
-   No borrar físicamente movimientos anulados ni historial financiero.
-   No duplicar gasto al pagar tarjetas.
-   No registrar datos financieros sensibles ni contraseñas en logs.
-   No incorporar funciones de fases futuras en una fase aprobada sin autorización explícita.
-   No implementar conexión automática con bancos ni sincronización de movimientos bancarios sin aprobación explícita de producto. La conciliación local futura se limita a movimientos creados/importados manualmente en la app.
-   Al terminar cada tarea, informar archivos modificados, pruebas,
    resultados y pendientes.
