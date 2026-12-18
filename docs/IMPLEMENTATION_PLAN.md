# Plan de implementación

No iniciar sin autorización explícita.

## Etapa 0: cerrar especificación

La matriz de operaciones permitidas por tipo de cuenta ya está
aprobada y documentada en `RISKS_AND_DECISIONS.md`, junto con la cuenta
predeterminada por espacio, el flujo de pago de tarjeta y el redondeo de
repartos. No quedan decisiones de producto pendientes para cerrar esta
etapa; los detalles técnicos de respaldo/importación se resuelven durante
diseño sin cambiar las reglas aprobadas. Esta actualización documental
no autoriza por sí misma la generación o modificación de código fuente.

## Etapa 1: base local

Proyecto Android Kotlin/Compose, Room, capas, navegación, migraciones y
pruebas. Espacios, cuentas, saldo inicial y catálogo global de categorías
y subcategorías, inicialmente vacío y sin seed. El catálogo no incorpora
movimientos, partidas, presupuestos ni informes en esta etapa.

## Etapa 2: operaciones principales

Ingresos/gastos, edición/anulación, transferencias entre cuentas no
crediticias, ajustes auditables,
presupuestos, historial, dashboard, informes, personas y tickets
divididos.

## Etapa 3: funciones financieras y resiliencia

Tarjetas básicas, pagos sin doble conteo, reembolsos, gastos
compartidos/deudas, respaldo y restauración con pruebas de fallos.

## Etapa 4: intercambio tabular

CSV/TXT/XLSX, filtros, manifiesto, vista previa, validación, duplicados
candidatos e informe de importación. Es requisito obligatorio de la
primera distribución P0; esta etapa solo establece orden de trabajo y no
autoriza publicar la primera versión sin intercambio tabular.

## Etapa 5: P1

MSI, intereses/comisiones, fechas de corte/vencimiento, recordatorios y
conciliación automática de movimientos locales. La conciliación local no
incluye conexión a bancos ni descarga automática de movimientos.

## Etapa 6: P2

Definir y, tras aprobación, implementar backend/API, autenticación remota,
sincronización entre dispositivos y web. La conexión automática con bancos
y la sincronización de movimientos bancarios requieren una decisión de
producto explícita independiente; no quedan autorizadas por esta etapa.

Cada etapa requiere pruebas automatizadas de reglas afectadas,
migraciones probadas y resumen de cambios.
