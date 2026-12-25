# Arquitectura

## Capas

- **Presentación:** Jetpack Compose, navegación, formularios, estado visual
  y accesibilidad.
- **Dominio:** reglas puras para tipos de cuenta, importes, saldos,
  categorías y transferencias.
- **Datos:** Room, DAOs, repositorios y migraciones.

Room es la fuente de verdad local. La aplicación no necesita red ni
servicios remotos en Fase 1.

## Cálculo financiero

Un componente de dominio común deriva saldos desde apertura, movimientos y
transferencias:

- Efectivo/banco suma ingresos y transferencias recibidas, y resta gastos
  y transferencias enviadas.
- Tarjeta suma compras a deuda y resta pagos recibidos.
- El total principal suma solo cuentas `CASH` y `BANK`; deuda se presenta
  aparte.

Usar aritmética exacta con `Long`; detectar desbordamiento y mostrar error
explícito. No duplicar saldos calculados como estado persistido.

## Atomicidad

Para registrar transferencia o pago, validar cuentas, fecha, importe y
deuda dentro de la misma transacción Room que inserta la fila única.
Para registrar movimiento, validar tipo de cuenta y categoría antes de
insertar. Si una escritura falla, no dejar efectos parciales.

## Historial, seguridad y migraciones

Movimientos y transferencias guardados no se editan ni eliminan en Fase 1.
IDs estables; conservar historial. No registrar notas, nombres de
categorías ni importes financieros en logs. Probar migraciones Room desde
el esquema existente y preservar cuentas y registros locales.

La Fase 1 depende de la seguridad del dispositivo. No incluye login
remoto ni sincronización. La IA no procesa datos financieros en esta fase.
