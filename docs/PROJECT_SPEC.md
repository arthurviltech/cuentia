# Especificación del proyecto

## Objetivo

Aplicación Android local/offline-first para cuentas, movimientos,
presupuestos, informes, tickets divididos, tarjetas básicas, reembolsos, importación/exportación y
respaldo restaurable. Money Manager es referencia funcional general; no
copiar recursos propietarios.

## Stack

Kotlin, Jetpack Compose, Room; capas presentación, dominio y datos.
Backend futuro sin decisión entre Java/Spring Boot y C#/ASP.NET Core.

## P0

-   Cuentas; saldo inicial independiente y configuración por
    cuenta para permitir saldos negativos en cuentas no crediticias,
    activada por defecto en cuentas nuevas.
-   Ingresos, gastos, edición y anulación lógica.
-   Transferencias atómicas entre cuentas no crediticias; ajustes de saldo auditable.
-   Catálogo global compartido de categorías/subcategorías, tipado por
    ingreso o gasto, y presupuestos mensuales. El catálogo comienza vacío;
    no se cargan registros iniciales.
-   Dashboard, historial con importes exactos.
-   Tarjetas de crédito básicas: deuda inicial, compras, pagos y deuda
    pendiente.
-   Reembolsos parciales/totales vinculados e ingresos independientes.
-   Importación/exportación CSV.

## P1

-   Importación/exportación XLSX
-   Informes
-   Tickets divididos con partidas exactas.

## P2

Ampliaciones financieras locales: MSI y pagos mensuales, intereses y
comisiones, fechas de corte/vencimiento, recordatorios y conciliación
automática de movimientos locales. Esta conciliación no requiere conexión
con una institución financiera.

## P3

Evaluar y definir API/backend, autenticación remota, sincronización entre
dispositivos y web. Estas capacidades requieren definición y aprobación
propias antes de implementarse.

## Fuera del alcance aprobado de P0 y P1

La conexión automática con bancos o instituciones financieras y la
sincronización/importación automática de sus movimientos quedan diferidas
a una decisión explícita de producto. No se consideran incluidas por la
mención de conciliación local ni por el alcance general de sincronización
previsto para P3.

También quedan fuera de P0: préstamos personales independientes,
notificaciones, PIN/biometría propios, cifrado específico de base de datos,
nube y web.

## Principios financieros

Transferencias no son ingresos/gastos consolidados. Compra con tarjeta
cuenta una vez; pago de tarjeta no es gasto nuevo. Ajustes y
liquidaciones no son ingresos/gastos ordinarios. Reembolso vinculado
reduce el gasto neto original. Movimientos anulados quedan fuera de
saldos, presupuestos e informes actuales, pero permanecen en historial.
