# Modelo de datos conceptual

Entidades: `LocalSpace`, `Account`, `Movement`, `Transfer`,
`BalanceAdjustment`, `Category`, `Subcategory`, `Budget`, `Person`,
`Ticket`, `TicketPart`, `SharedExpenseAllocation`, `DebtSettlement`,
detalles de tarjeta, `CardPayment`, `Refund`, metadatos de
respaldo/manifiesto e informe de importación.

## Relaciones y restricciones

-   Cuenta pertenece a exactamente un espacio.
-   `Movement` representa un ingreso o gasto individual mediante UUID,
    cuenta, tipo estable `INCOME`/`EXPENSE`, importe positivo en unidades
    menores (`Long`), fecha económica, categoría obligatoria y
    subcategoría opcional. El saldo vigente se deriva del saldo inicial y
    de movimientos no anulados; no se persiste un saldo actual duplicado.
    Las referencias a cuenta, categoría y subcategoría no se eliminan en
    cascada. La anulación conserva el registro histórico.
-   Cada cuenta no crediticia tiene `allowNegativeBalance: Boolean`,
    equivalente a «Permitir saldo negativo», activado por defecto para
    cuentas nuevas. Si está activado, el saldo resultante puede ser
    negativo; si está desactivado, las operaciones nuevas y ediciones que
    lo dejarían negativo se rechazan. La anulación lógica se permite
    siempre aunque el saldo recalculado quede negativo. Al crear una
    cuenta con la opción desactivada, un saldo inicial negativo se rechaza.
    No se puede desactivar la opción mientras el saldo actual sea negativo.
    Las tarjetas de crédito no usan este atributo y siguen las reglas
    específicas de deuda.
-   `Transfer` es una fila lógica con UUID, `sourceAccountId`,
    `destinationAccountId`, `amountMinor: Long`, fecha y estado de
    anulación futura. Origen y destino tienen FK independiente a
    `Account`, con `NO ACTION`; no se persiste un saldo actual ni dos
    movimientos ordinarios. Ambos efectos son indivisibles, incluidas
    transferencias entre espacios. Solo cuentas no crediticias y activas
    de espacios activos participan al crearla. Una desactivación posterior
    conserva la transferencia y sus relaciones.
-   La cuenta predeterminada se configura por espacio y debe apuntar a
    una cuenta activa perteneciente a ese espacio.
-   Categoría tiene tipo ingreso/gasto; asignación incompatible
    prohibida.
-   El catálogo de categorías es global y compartido entre espacios; no
    existe `spaceId` en `Category`. Empieza vacío, sin seed. `Category`
    contiene UUID, nombre, tipo estable `INCOME`/`EXPENSE` y estado
    activo/inactivo. El tipo es inmutable. `Subcategory` contiene UUID,
    FK obligatoria `categoryId`, nombre y estado activo/inactivo; hereda
    el tipo del padre. La FK no permite borrado en cascada. No hay
    unicidad por nombre, contadores de uso ni totales derivados.
-   Nombres de categoría y subcategoría se recortan con `trim`, no pueden
    quedar vacíos y tienen máximo 100 caracteres tras recortar. Se
    permiten duplicados, incluso sin distinguir mayúsculas/minúsculas.
-   Ticket tiene partidas cuya suma exacta coincide con total.
-   Partida puede usar categoría o subcategoría válida y persona
    heredada/explicita.
-   Ajuste conserva motivo, saldo previo, saldo resultante, diferencia y
    modalidad; el ajuste directo requiere registro de auditoría
    independiente.
-   Reembolso puede apuntar a compra original; acumulado no supera
    importe reembolsable restante.
-   Gastos compartidos distinguen pagador, deudor, importe asignado y
    saldo pendiente.
-   Pago de tarjeta vincula cuenta de origen y tarjeta, almacena el
    importe y se persiste en una única transacción que actualiza ambos
    saldos. El importe no puede superar la deuda pendiente.
-   Repartos compartidos usan mayores restos para redondeos; los empates
    se resuelven por identificador interno de persona en orden ascendente.
-   Ajuste directo y auditoría se persisten atómicamente; un fallo no
    puede dejar solo uno de ambos registros.
-   Importes como enteros de unidades menores; operaciones relacionadas
    en transacciones Room.

## Estados

Movimientos válidos/anulados; cuentas, espacios, categorías y
subcategorías activos/inactivos. No eliminar movimientos anulados ni
elementos del catálogo físicamente. Desactivar categorías/subcategorías
es reversible y conserva sus estados y referencias. Los elementos
inactivos no admiten nuevas asignaciones, pero los movimientos históricos
que los referencian siguen contando en informes y presupuestos históricos.
Informes/consumos excluyen movimientos anulados según sus reglas. La
configuración `allowNegativeBalance`
forma parte de la cuenta y debe incluirse en respaldo/restauración y en
exportaciones/importaciones de cuentas. La restauración debe recuperar
exactamente el valor guardado por cada cuenta, sin sustituirlo por el
valor predeterminado actual de la aplicación. La prueba de ida y vuelta
debe verificar explícitamente `allowNegativeBalance` para las cuentas
incluidas. Los archivos importados deben validar las operaciones que
provoquen cambios de saldo antes de aplicar registros. Para cualquier
migración desde un esquema que no tenga este atributo, conservar el
comportamiento previo asignando `true` a las cuentas no crediticias
existentes.

## Pendientes técnicos

Formato exacto de respaldo y detalles de cifrado/integridad; política
técnica para entidades/campos desconocidos; estructura técnica final de
auditoría y mecanismo de dependencias en exportaciones filtradas. La
matriz de operaciones por tipo de cuenta, la cuenta predeterminada por
espacio, el pago de tarjeta y el algoritmo de reparto de centavos están
aprobados y no son decisiones pendientes. La matriz aprobada se mantiene
en `RISKS_AND_DECISIONS.md` como referencia normativa.
