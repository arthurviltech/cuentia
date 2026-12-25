# Reglas de negocio de la Fase 1

## Dinero y fechas

- La moneda del MVP es MXN. Almacenar dinero en centavos mediante `Long`;
  no utilizar `Float` ni `Double`.
- Ingresos, gastos y transferencias tienen importe positivo. Rechazar cero,
  negativos, valores inválidos y operaciones que desborden `Long`.
- Cada movimiento tiene fecha económica válida. La fecha no puede ser
  anterior a la fecha de apertura de la cuenta; la UI propone hoy.
- El saldo inicial de efectivo/banco es opcional y vale MXN $0 por defecto.
  La deuda inicial de tarjeta es opcional, vale $0 por defecto y no puede
  ser negativa.

## Tipos de cuenta

El tipo expresa qué representa el saldo y qué operaciones son válidas:

| Tipo | Significado y comportamiento en la Fase 1 |
|---|---|
| `CASH` | Efectivo que el usuario mantiene; ingresos aumentan y gastos/transferencias de salida disminuyen el saldo. |
| `BANK` | Dinero en una cuenta bancaria; misma aritmética que efectivo, con etiqueta, icono y clasificación propios. |
| `CREDIT_CARD` | Deuda pendiente, no dinero disponible. Compra registrada como gasto aumenta deuda; pago recibido por transferencia la disminuye. No admite ingreso ordinario ni saldo/deuda negativos. |

Efectivo y banco permiten saldo negativo. No se bloquea un gasto,
transferencia saliente o pago de tarjeta por falta de saldo. El tipo sigue
siendo útil para distinguir deuda de dinero, validar operaciones, mostrar
saldos con semántica correcta y facilitar filtros/iconos. Efectivo y banco
no tienen reglas aritméticas distintas entre sí en esta fase.

## Ingresos y gastos

- Un movimiento pertenece a una cuenta de efectivo/banco o a una tarjeta
  cuando es un gasto; no se permite registrar ingresos ordinarios en
  tarjetas.
- Ingresos y gastos requieren categoría activa del tipo correspondiente y
  un importe mayor que cero.
- En efectivo/banco, ingreso suma al saldo y gasto resta del saldo.
- En tarjeta, gasto aumenta la deuda pendiente. No hay ingreso ordinario,
  crédito disponible, límite, intereses, comisiones, MSI, fechas de corte
  ni vencimiento en la Fase 1.
- Una vez guardado, el movimiento no se puede editar ni anular en la Fase
  1. La UI debe advertirlo antes de confirmar. Las correcciones mediante
  registros compensatorios se dejan para una decisión de fase futura; no
  inventar una operación de reversa en esta fase.

## Transferencias y pagos de tarjeta

- Una transferencia entre efectivo/banco requiere cuentas distintas y
  activas; debita la cuenta de origen y acredita el destino por el mismo
  importe. Puede cruzar entre tipos `CASH` y `BANK`.
- Una transferencia desde efectivo/banco hacia una tarjeta es un pago:
  debita la cuenta de origen y reduce la deuda de la tarjeta por el mismo
  importe. No crea gasto ni ingreso.
- No se permiten transferencias con origen tarjeta ni entre tarjetas.
- No se permite pagar más que la deuda pendiente; si la deuda ya es cero,
  no se puede registrar el pago.
- Transferencias y pagos se guardan como una sola operación relacionada y
  de forma atómica. No deben persistirse como un gasto adicional.
- Las transferencias no son ingresos ni gastos y no aparecen en sus
  totales. El efecto financiero solo se refleja en los saldos de las dos
  cuentas.

## Saldos derivados

- Efectivo/banco: saldo inicial + ingresos - gastos + transferencias
  recibidas - transferencias enviadas/pagos.
- Tarjeta: deuda inicial + gastos con tarjeta - pagos recibidos.
- No persistir un saldo actual duplicado. Calcularlo de forma consistente
  desde saldo inicial y operaciones guardadas.
- El total de dinero mostrado suma saldos de cuentas `CASH` y `BANK`; no
  incluye deuda de tarjeta ni se denomina patrimonio neto. Mostrar deuda
  de tarjeta separadamente.

## Categorías iniciales

La instalación inicial incluye las siguientes categorías de ingreso y
gasto. Los nombres se basan en las imágenes de referencia; `Other` se
localiza como `Otros`. Los iconos son recomendaciones de Material Symbols
por nombre semántico (no recursos gráficos copiados).

### Ingresos

| Categoría | Icono recomendado (`iconKey`) |
|---|---|
| Bonos | `redeem` |
| Devoluciones | `keyboard_return` |
| Préstamos | `handshake` |
| Rentas | `home_work` |
| Sueldo | `payments` |
| Otros | `help_outline` |
| Reembolso | `assignment_return` |
| Ahorro | `savings` |
| Intereses | `show_chart` |

### Gastos

| Categoría de gasto | Icono recomendado (`iconKey`) |
|---|---|
| Alimentos | `restaurant` |
| Despensa | `shopping_basket` |
| Entretenimiento | `movie` |
| Finanzas | `account_balance_wallet` |
| Ropa y Calzado | `checkroom` |
| Salud y Belleza | `health_and_safety` |
| Servicios | `receipt_long` |
| Transporte | `directions_car` |
| Varios | `shopping_cart` |
| Vivienda | `home` |
| Viajes | `luggage` |
| Otros | `help_outline` |
| Apuestas | `casino` |

Estas categorías son valores iniciales editables, no categorías
obligatorias ni una lista cerrada. En Fase 1 el usuario puede crear
categorías y cambiar nombre e icono; el tipo ingreso/gasto no se puede
cambiar. Los IDs son estables: cambiar nombre o icono no cambia la
identidad de movimientos existentes. No borrar físicamente una categoría
referenciada; puede desactivarse para nuevas asignaciones conservando su
historial.

Sembrar estos valores una sola vez al crear una instalación nueva y una
sola vez en la migración de la base existente a la versión que agrega
`iconKey`. El sembrado es idempotente: no volver a sembrarlos al iniciar la
app o en migraciones posteriores, ni duplicar o reactivar categorías que
el usuario haya editado/desactivado. “Devoluciones” y “Reembolso”
pueden parecer duplicadas, pero se conservan como categorías distintas
porque así aparecen en la referencia. “Préstamos” y “Ahorro” se tratan
como categorías ordinarias de ingreso en esta fase; no llevan
contabilización especial de pasivo ni transferencia. Si se agregan
informes más adelante, revisar esas clasificaciones para no presentar
préstamos como ingreso ganado ni transferencias a ahorro como ingreso.

No se crean espacios ni categorías asociadas a espacios.
