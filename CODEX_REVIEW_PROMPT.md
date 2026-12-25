# Revisión documental de Cuentia

Revisa `README.md`, `AGENTS.md` y todos los documentos de `docs/` como
definición de producto y técnica. No implementes ni modifiques archivos a
menos que el usuario lo autorice expresamente.

## Alcance vigente

- La terminología del roadmap es Fase 1/2/3/4; P0/P1/P2 ya no es la
  nomenclatura de producto.
- La Fase 1 es un MVP Android offline para cuentas de efectivo/banco,
  tarjetas básicas, ingresos, gastos, categorías con iconos y
  transferencias/pagos de tarjeta.
- Sin espacios, personas, edición/anulación de movimientos, presupuestos,
  informes avanzados ni importación/exportación en Fase 1.
- Una compra con tarjeta aumenta deuda y cuenta como gasto una vez. Pago
  como transferencia a tarjeta reduce deuda y saldo de origen, sin segundo
  gasto.
- Efectivo/banco permiten saldo negativo. Deuda de tarjeta no puede ser
  negativa. Moneda MXN.
- No asumir autorizadas funciones de fases posteriores.
- No autorizar conexión bancaria, sincronización bancaria ni envío de
  información financiera a IA.

## Revisión requerida

Identifica contradicciones entre alcance, reglas, UX, modelo, arquitectura,
plan y pruebas. Cita archivo y encabezado. Separa omisiones, decisiones de
producto pendientes y detalles técnicos. Verifica atomicidad de
transferencias, ausencia de doble conteo, preservación de datos al migrar
fuera de espacios y consistencia visual/accesible. Devuelve un informe
conciso con hallazgos priorizados y confirma si no modificaste archivos.
