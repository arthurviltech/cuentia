# Modelo de datos físico (Room), Fase 1

Dinero: `Long` en centavos de MXN. Fechas económicas: `String` ISO
`YYYY-MM-DD`. IDs: `String` UUID. No persistir saldos actuales derivados.

## Account

| Campo | Tipo | Notas |
|---|---|---|
| `id` | String | PK UUID estable |
| `name` | String | Requerido, normalizado |
| `type` | String | `CASH`, `BANK` o `CREDIT_CARD` |
| `openingBalanceMinor` | Long | Efectivo/banco: puede ser negativo. Tarjeta: deuda inicial >= 0. |
| `openingDate` | String | Fecha ISO desde la que aplican movimientos |
| `createdAt` | Long | Epoch millis |

Índices: nombre/tipo según consultas del listado. No hay `spaceId`,
`allowNegativeBalance`, persona ni cuenta predeterminada en Fase 1.

## Category

| Campo | Tipo | Notas |
|---|---|---|
| `id` | String | PK UUID estable |
| `name` | String | No vacío; editable |
| `type` | String | `INCOME` / `EXPENSE`; inmutable |
| `iconKey` | String | Nombre semántico estable de Material Symbol/app (p. ej. `restaurant`); default vacío para conservar categorías preexistentes |
| `isActive` | Boolean | Permite retirar de nuevas selecciones conservando historial |

El catálogo inicial de ingresos y gastos se enumera en
`BUSINESS_RULES.md`. Sembrar solo durante la instalación inicial y en la
migración desde el esquema previo, con IDs estables. El sembrado es
idempotente y no debe duplicar ni reactivar categorías editadas/
desactivadas al reabrir o actualizar. No imponer unicidad por nombre. No
borrar categorías que ya estén referenciadas.

## Movement

| Campo | Tipo | Notas |
|---|---|---|
| `id` | String | PK UUID estable |
| `accountId` | String | FK → `Account.id`, `NO ACTION` |
| `type` | String | `INCOME` / `EXPENSE` |
| `amountMinor` | Long | > 0 |
| `date` | String | ISO; >= `Account.openingDate` |
| `categoryId` | String | FK → `Category.id`, `NO ACTION` |
| `note` | String? | Opcional |
| `createdAt` | Long | Epoch millis |

Índices: `(accountId, date)`, `(categoryId)`. Validar en dominio que la
categoría esté activa y tenga tipo compatible. `INCOME` solo se admite en
cuentas `CASH`/`BANK`; `EXPENSE` también puede estar en `CREDIT_CARD`.
La Fase 1 no edita ni anula movimientos.

## Transfer

| Campo | Tipo | Notas |
|---|---|---|
| `id` | String | PK UUID estable |
| `sourceAccountId` | String | FK → `Account.id`, `NO ACTION`; solo `CASH`/`BANK` |
| `destinationAccountId` | String | FK → `Account.id`, `NO ACTION`; `CASH`, `BANK` o `CREDIT_CARD` |
| `amountMinor` | Long | > 0 |
| `date` | String | ISO; respeta fechas de apertura de ambos extremos |
| `createdAt` | Long | Epoch millis |

Índices: `(sourceAccountId, date)`, `(destinationAccountId, date)`.
Origen y destino son distintos. Destino tarjeta identifica un pago; el
importe no puede superar la deuda pendiente. Un solo registro representa
ambos efectos.

## Restricciones y persistencia

Room no expresa todas las reglas condicionales entre tipo de cuenta y
operación; validarlas en casos de uso/dominio dentro de la transacción
que lee saldos y escribe el movimiento o transferencia. Rechazar
desbordamientos. En Fase 1, movimientos y transferencias guardados no se
editan ni borran.

El prototipo previo tiene tablas de espacios/cuentas/categorías en Room.
La implementación debe definir y probar migraciones que eliminen la
dependencia de espacios y preserven cuentas/categorías/datos existentes;
no usar `fallbackToDestructiveMigration`.
