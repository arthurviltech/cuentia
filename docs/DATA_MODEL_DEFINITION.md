# Modelo de datos conceptual de la Fase 1

## Entidades

- `Account`: una cuenta de efectivo, banco o tarjeta de crédito.
- `Category`: categoría de ingreso o gasto con icono.
- `Movement`: ingreso o gasto asignado a una cuenta y categoría.
- `Transfer`: transferencia entre dos cuentas o pago de una cuenta de dinero
  hacia una tarjeta.

Todos los IDs internos son UUID estables. Dinero se guarda como `Long` en
centavos de MXN. Fechas económicas usan ISO `YYYY-MM-DD`.

## Account

Una cuenta tiene nombre, tipo, saldo inicial/deuda inicial, fecha de
apertura y fecha de creación. El saldo inicial de efectivo/banco y la deuda
inicial de tarjeta usan centavos. La apertura de una cuenta `CASH` o `BANK`
puede ser negativa; la apertura de `CREDIT_CARD` no puede serlo. No existe
`spaceId`, persona, cuenta predeterminada ni `allowNegativeBalance` en la
Fase 1: la política de saldo negativo es fija por tipo.

## Category

Categoría con ID, nombre, tipo inmutable (`INCOME` o `EXPENSE`) e
identificador semántico de icono Material/app. El usuario puede crear
categorías y cambiar nombre/icono. Las referencias de movimientos deben
sobrevivir a cambios de nombre/icono; no borrar físicamente una categoría
utilizada. Las categorías iniciales de ingreso y gasto se listan en
`BUSINESS_RULES.md`.

## Movement

Movimiento con ID, `accountId`, tipo, importe positivo, fecha, `categoryId`,
nota opcional y fecha de creación. Categoría debe corresponder al tipo de
movimiento. Un gasto puede pertenecer a una cuenta de efectivo, banco o
tarjeta; un ingreso solo a efectivo o banco. Los movimientos son
inmutables en Fase 1. No hay `isVoided`, persona ni subcategoría.

## Transfer

Una fila indivisible con ID, `sourceAccountId`, `destinationAccountId`,
importe positivo, fecha y fecha de creación. Se permiten destinos
`CASH`, `BANK` o `CREDIT_CARD`, pero el origen solo puede ser `CASH` o
`BANK`. El destino debe ser distinto del origen.

Si el destino es tarjeta, la fila representa un pago y reduce su deuda; no
es un movimiento de gasto. El pago no puede superar deuda pendiente. Si
ambos extremos son efectivo/banco, es una transferencia ordinaria.

## Reglas derivadas

- Saldo de efectivo/banco = apertura + ingresos - gastos + transferencias
  recibidas - transferencias enviadas.
- Deuda de tarjeta = deuda inicial + gastos con tarjeta - transferencias
  de pago recibidas.
- Las consultas no persisten un saldo actual duplicado. Detectan
  desbordamiento aritmético y no devuelven éxito con un resultado
  incorrecto.

## Entidades fuera de esta versión

No forman parte del modelo de Fase 1: `LocalSpace`, `Person`, presupuestos,
informes materializados, ajustes, tickets, gastos compartidos, pagos de
tarjeta como entidad separada, reembolsos, préstamos, importes en monedas
distintas de MXN y metadatos de respaldo/importación.
