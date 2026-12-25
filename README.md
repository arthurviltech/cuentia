# Cuentia

Cuentia es una aplicación Android nativa y local para registrar finanzas
personales. El MVP se enfoca en cuentas de efectivo y banco, ingresos,
gastos, categorías, transferencias y tarjetas de crédito básicas.

## Alcance y fases

La documentación usa **Fase 1, Fase 2, ...** en lugar de P0/P1/P2. Las
fases expresan orden y alcance de entrega, no autorizan automáticamente
funciones: cada fase futura requiere revisión y aprobación.

- `docs/PROJECT_SPEC.md`: alcance del producto y fases.
- `docs/BUSINESS_RULES.md`: reglas de saldos, movimientos y transferencias.
- `docs/DATA_MODEL_DEFINITION.md` y `docs/DATA_MODEL.md`: modelos conceptual y Room.
- `docs/ARCHITECTURE.md`: límites entre presentación, dominio y datos.
- `docs/UI_UX_SPEC.md`: flujos y dirección visual.
- `docs/IMPLEMENTATION_PLAN.md`: secuencia de trabajo.
- `docs/TEST_PLAN.md`: criterios de aceptación.
- `docs/RISKS_AND_DECISIONS.md`: decisiones, riesgos y pendientes.
- `docs/API_CONTRACT.md`: intercambio futuro; no hay API remota en Fase 1.

## Stack

Kotlin, Jetpack Compose y Room, con capas de presentación, dominio y datos.
La Fase 1 funciona offline y no requiere cuenta remota.

## Reglas financieras esenciales

El dinero se almacena como `Long` en centavos de MXN. Ingresos y gastos
actualizan el saldo según el tipo de cuenta. Una compra con tarjeta aumenta
la deuda una sola vez; el pago se registra como transferencia hacia la
tarjeta y reduce deuda, sin generar otro gasto.

No se conecta a bancos ni se descargan automáticamente movimientos.
