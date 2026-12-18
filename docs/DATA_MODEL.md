# Modelo de datos físico (Room)

Dinero: `Long` en unidades menores. Fechas: `String` ISO `YYYY-MM-DD`.
IDs internos: `String` UUID. Todas las tablas tienen `id: String` como PK.

## LocalSpace

| Columna   | Tipo          | Notas        |
|-----------|---------------|--------------|
| id        | String (UUID) | PK           |
| name      | String        |              |
| isActive  | Boolean       | default true |
| createdAt | Long          | epoch millis |

## Account

| Columna              | Tipo          | Notas                                                |
|----------------------|---------------|------------------------------------------------------|
| id                   | String (UUID) | PK                                                   |
| spaceId              | String        | FK → LocalSpace.id, NO ACTION                        |
| name                 | String        |                                                      |
| type                 | String        | `CASH` / `BANK` / `OTHER_NON_CREDIT` / `CREDIT_CARD` |
| openingBalanceMinor  | Long          | saldo inicial (o deuda inicial para tarjeta)         |
| openingDate          | String        | `YYYY-MM-DD`, obligatorio                            |
| allowNegativeBalance | Boolean       | default true; solo aplica a no-tarjeta               |
| isActive             | Boolean       | default true                                         |
| isDefault            | Boolean       | default false; solo uno por espacio                  |
| createdAt            | Long          |                                                      |

Índices: `(spaceId)`, `(spaceId, isDefault)` único parcial (o validar en dominio).

## Category

| Columna  | Tipo          | Notas                           |
|----------|---------------|---------------------------------|
| id       | String (UUID) | PK                              |
| name     | String        | max 100, trim, no único         |
| type     | String        | `INCOME` / `EXPENSE`, inmutable |
| isActive | Boolean       | default true                    |

## Subcategory

| Columna    | Tipo          | Notas                       |
|------------|---------------|-----------------------------|
| id         | String (UUID) | PK                          |
| categoryId | String        | FK → Category.id, NO ACTION |
| name       | String        | max 100, trim, no único     |
| isActive   | Boolean       | default true                |

Índice: `(categoryId)`.

## Person

| Columna  | Tipo          | Notas        |
|----------|---------------|--------------|
| id       | String (UUID) | PK           |
| name     | String        |              |
| isActive | Boolean       | default true |

## Movement

| Columna       | Tipo          | Notas                                         |
|---------------|---------------|-----------------------------------------------|
| id            | String (UUID) | PK                                            |
| accountId     | String        | FK → Account.id, NO ACTION                    |
| type          | String        | `INCOME` / `EXPENSE`, inmutable post-creación |
| amountMinor   | Long          | > 0                                           |
| date          | String        | `YYYY-MM-DD`, >= account.openingDate          |
| categoryId    | String        | FK → Category.id, NO ACTION                   |
| subcategoryId | String?       | FK → Subcategory.id, NO ACTION, nullable      |
| personId      | String?       | FK → Person.id, NO ACTION, nullable           |
| isVoided      | Boolean       | default false                                 |
| voidedAt      | Long?         |                                               |
| note          | String?       |                                               |
| createdAt     | Long          |                                               |

Índices: `(accountId, date)`, `(categoryId)`, `(subcategoryId)`, `(personId)`, `(isVoided)`.

## Transfer

| Columna              | Tipo          | Notas                                            |
|----------------------|---------------|--------------------------------------------------|
| id                   | String (UUID) | PK                                               |
| sourceAccountId      | String        | FK → Account.id, NO ACTION                       |
| destinationAccountId | String        | FK → Account.id, NO ACTION                       |
| amountMinor          | Long          | > 0                                              |
| date                 | String        | `YYYY-MM-DD`                                     |
| isVoided             | Boolean       | default false (reservado para incremento futuro) |
| createdAt            | Long          |                                                  |

Índices: `(sourceAccountId)`, `(destinationAccountId)`, `(date)`.

## BalanceAdjustment

| Columna               | Tipo          | Notas                                                  |
|-----------------------|---------------|--------------------------------------------------------|
| id                    | String (UUID) | PK                                                     |
| accountId             | String        | FK → Account.id, NO ACTION                             |
| mode                  | String        | `DIRECT` / `WITH_MOVEMENT`                             |
| reason                | String        | obligatorio                                            |
| previousBalanceMinor  | Long          | saldo antes del ajuste                                 |
| resultingBalanceMinor | Long          | saldo después del ajuste                               |
| differenceMinor       | Long          | resultado - anterior                                   |
| movementId            | String?       | FK → Movement.id, nullable; solo si mode=WITH_MOVEMENT |
| createdAt             | Long          |                                                        |

Índice: `(accountId)`.

**Auditoría independiente para ajuste directo**: cuando `mode=DIRECT`, `movementId` es null. La fila de `BalanceAdjustment` en sí misma es el registro de auditoría; no se necesita tabla separada (satisface "el ajuste directo requiere registro de auditoría independiente").

## Budget

| Columna       | Tipo          | Notas                         |
|---------------|---------------|-------------------------------|
| id            | String (UUID) | PK                            |
| categoryId    | String?       | FK → Category.id, nullable    |
| subcategoryId | String?       | FK → Subcategory.id, nullable |
| yearMonth     | String        | `YYYY-MM`                     |
| limitMinor    | Long          | >= 0; 0 = "No aplica"         |

Restricción: al menos uno de `categoryId` o `subcategoryId` no es null. Índice: `(yearMonth)`.

## Ticket

| Columna    | Tipo          | Notas                                      |
|------------|---------------|--------------------------------------------|
| id         | String (UUID) | PK                                         |
| accountId  | String        | FK → Account.id, NO ACTION                 |
| totalMinor | Long          | > 0; debe igualar suma de partidas         |
| date       | String        | `YYYY-MM-DD`                               |
| personId   | String?       | FK → Person.id, nullable; persona heredada |
| isVoided   | Boolean       | default false                              |
| createdAt  | Long          |                                            |

Índice: `(accountId, date)`.

## TicketPart

| Columna         | Tipo          | Notas                                  |
|-----------------|---------------|----------------------------------------|
| id              | String (UUID) | PK                                     |
| ticketId        | String        | FK → Ticket.id, NO ACTION              |
| categoryId      | String?       | FK → Category.id, nullable             |
| subcategoryId   | String?       | FK → Subcategory.id, nullable          |
| amountMinor     | Long          | > 0                                    |
| quantity        | Int?          | nullable; si se usa cantidad×precio    |
| unitPriceMinor  | Long?         | nullable; si se usa cantidad×precio    |
| personId        | String?       | FK → Person.id, nullable               |
| personInherited | Boolean       | default true; true = hereda del ticket |
| note            | String?       |                                        |

Índice: `(ticketId)`.

**Nota sobre herencia de persona**: cuando `personInherited=true`, el `personId` efectivo es el `Ticket.personId`. Cambiar la persona del ticket solo actualiza las partidas con `personInherited=true`. Las partidas con `personInherited=false` conservan su `personId` explícito.

## CardPayment

| Columna         | Tipo          | Notas                                |
|-----------------|---------------|--------------------------------------|
| id              | String (UUID) | PK                                   |
| cardAccountId   | String        | FK → Account.id (tarjeta), NO ACTION |
| sourceAccountId | String        | FK → Account.id (origen), NO ACTION  |
| amountMinor     | Long          | > 0; <= deuda pendiente              |
| date            | String        | `YYYY-MM-DD`                         |
| createdAt       | Long          |                                      |

Índices: `(cardAccountId)`, `(sourceAccountId)`.

## Refund

| Columna            | Tipo          | Notas                                                    |
|--------------------|---------------|----------------------------------------------------------|
| id                 | String (UUID) | PK                                                       |
| originalMovementId | String?       | FK → Movement.id, nullable; null = ingreso independiente |
| accountId          | String        | FK → Account.id, NO ACTION                               |
| amountMinor        | Long          | > 0                                                      |
| date               | String        | `YYYY-MM-DD`                                             |
| categoryId         | String?       | FK → Category.id, nullable; para reembolso vinculado     |
| subcategoryId      | String?       | FK → Subcategory.id, nullable                            |
| isCardRefund       | Boolean       | default false; true = reduce deuda de tarjeta            |
| createdAt          | Long          |                                                          |

Índice: `(originalMovementId)`, `(accountId)`.

**Nota**: reembolso a tarjeta = `Refund` con `isCardRefund=true` y `accountId` apuntando a la cuenta de tarjeta. Reduce la deuda, no crea `CardPayment` ni `Movement`.

## SharedExpense

| Columna       | Tipo          | Notas                     |
|---------------|---------------|---------------------------|
| id            | String (UUID) | PK                        |
| payerPersonId | String        | FK → Person.id, NO ACTION |
| totalMinor    | Long          | > 0                       |
| date          | String        | `YYYY-MM-DD`              |
| note          | String?       |                           |
| createdAt     | Long          |                           |

## SharedExpenseAllocation

| Columna         | Tipo          | Notas                                             |
|-----------------|---------------|---------------------------------------------------|
| id              | String (UUID) | PK                                                |
| sharedExpenseId | String        | FK → SharedExpense.id, NO ACTION                  |
| debtorPersonId  | String        | FK → Person.id, NO ACTION                         |
| assignedMinor   | Long          | > 0; suma de asignaciones = totalMinor            |
| paidMinor       | Long          | default 0; pagos parciales acumulados             |
| pendingMinor    | Long          | calculado o derivado; no persistir si se prefiere |

Índice: `(sharedExpenseId)`, `(debtorPersonId)`.

## DebtSettlement

| Columna      | Tipo          | Notas                                      |
|--------------|---------------|--------------------------------------------|
| id           | String (UUID) | PK                                         |
| allocationId | String        | FK → SharedExpenseAllocation.id, NO ACTION |
| amountMinor  | Long          | > 0; no supera pendingMinor                |
| date         | String        | `YYYY-MM-DD`                               |
| note         | String?       |                                            |
| createdAt    | Long          |                                            |

Índice: `(allocationId)`.

## ImportReport

| Columna             | Tipo          | Notas                                          |
|---------------------|---------------|------------------------------------------------|
| id                  | String (UUID) | PK                                             |
| createdAt           | Long          |                                                |
| sourceFileName      | String        |                                                |
| totalRows           | Int           |                                                |
| validRows           | Int           |                                                |
| invalidRows         | Int           |                                                |
| duplicateCandidates | Int           |                                                |
| importedRows        | Int           |                                                |
| reportJson          | String        | contenido completo del informe (para descarga) |
| filePath            | String?       | ruta del archivo descargable si se guardó      |

## BackupMetadata (no es tabla Room, es archivo)

El respaldo es un archivo contenedor (ZIP/JSON/binario), no una tabla. Su estructura se define en `API_CONTRACT.md` cuando se decida el formato.

---

## Migraciones

| Versión | Cambio                                                 |
|---------|--------------------------------------------------------|
| 1       | LocalSpace, Account, Category, Subcategory             |
| 2       | Movement                                               |
| 3       | Transfer                                               |
| 4       | BalanceAdjustment, Budget, Person                      |
| 5       | Ticket, TicketPart                                     |
| 6       | CardPayment, Refund                                    |
| 7       | SharedExpense, SharedExpenseAllocation, DebtSettlement |
| 8       | ImportReport                                           |

Cada migración debe probarse con datos existentes según `TEST_PLAN.md` (pruebas 68, 74, 84).