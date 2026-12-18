# Reglas de negocio

## Dinero y periodos

Guardar importes como `Long` en unidades menores. La fecha económica
define el periodo. Periodos personalizados incluyen inicio y fin; inicio
no puede superar fin. No permitir movimientos anteriores a `openingDate` de la cuenta al
crear, editar o importar. La importación debe señalar cada registro
rechazado por esta regla en su informe, sin alterar registros existentes.
Ingresos y gastos individuales requieren un importe estrictamente mayor
que cero; se rechazan cero y valores negativos.

## Cuentas y espacios

Tipos P0: efectivo, cuenta bancaria, otra cuenta de saldo no crediticia
y tarjeta de crédito con reglas específicas. Cada cuenta no crediticia
tiene la opción `allowNegativeBalance` («Permitir saldo negativo»),
activada por defecto al crear cuentas nuevas. Si está activada, las
operaciones válidas pueden dejar el saldo por debajo de cero; si está
desactivada, se rechaza cualquier operación nueva o edición cuyo saldo
final resultante sea negativo. La validación se hace sobre el resultado
de la operación, considerando sus efectos relacionados, no solo sobre
el importe aislado. La anulación lógica es una corrección del historial y
siempre debe permitirse aunque el saldo recalculado quede negativo; debe
excluir el movimiento de los saldos vigentes y conservar el historial.
No se permite desactivar la opción mientras el saldo actual de la cuenta
sea negativo. Al crear una cuenta no crediticia con la opción desactivada,
se rechaza un saldo inicial negativo. Las tarjetas de crédito no usan esta
opción y se rigen por sus reglas específicas de deuda y pago. El saldo
inicial/deuda inicial es independiente y no genera ingreso/gasto.
Cada cuenta pertenece a un espacio. `Total` es una vista
de cuentas activas en espacios activos, no una cuenta. Espacios/cuentas
con historial se desactivan, no se borran. Reactivar espacio no reactiva
sus cuentas. Espacio inactivo no acepta operaciones y queda fuera de
Total, historial global, presupuestos e informes. Cada lado de una
transferencia conserva la relación con su cuenta y, por ella, con su
espacio. Una transferencia entre espacios es una operación vinculada
indivisible: ambos espacios deben estar activos al crearla. Si cualquiera
de los espacios o cuentas se desactiva después, la transferencia y su
historial se conservan; queda fuera de las vistas y cálculos que excluyen
el espacio/cuenta inactivos, sin borrar ni activar automáticamente el
otro lado. No se permite editar ni anular parcialmente la transferencia.

## Movimientos y transferencias

Movimientos se anulan lógicamente, sin reactivación ni anulación parcial
en P0. Anulados excluidos de saldos vigentes, presupuestos e informes
actuales. La anulación siempre se permite aunque el saldo recalculado de
una cuenta quede negativo, incluso cuando `allowNegativeBalance=false`;
esta excepción permite corregir el historial y no autoriza nuevas
operaciones con saldo negativo. Editar importe, cuenta, fecha, categoría,
subcategoría o tipo recalcula efectos atómicamente y sí respeta la política
de saldo negativo. No se editan movimientos anulados. Si una categoría o
subcategoría histórica está inactiva, se puede conservar al editar otros
campos sin cambiar esa asignación; cualquier nueva asignación requiere que
los elementos asignados estén activos. Transferencias tienen dos lados vinculados; creación/anulación
debe mantenerlos coherentes atómicamente y se excluyen de ingresos/gastos,
incluso entre espacios.

Una transferencia P0 requiere importe mayor que cero, cuentas de origen y
destino distintas, activas y no crediticias, dentro de espacios activos.
Puede cruzar espacios. Se persiste como una operación relacionada única y
atómica, con UUID, ambas cuentas, importe y fecha; no crea movimientos de
ingreso/gasto ni asignaciones de categoría. Su efecto se deriva en los
saldos: resta del origen y suma al destino. Si el origen no permite saldo
negativo, se rechaza un débito que lo deje por debajo de cero; con esa
política habilitada se permite. No se aplica esa política al destino. El
desbordamiento al calcular cualquiera de los saldos se rechaza. No se
imponen límites de fecha adicionales a las fechas válidas del calendario.
En este incremento no se implementan edición ni anulación de transferencias.

## Ajustes de saldo P0

Usuario elige ajuste directo sin movimiento o ajuste mediante
movimiento. Introduce saldo final deseado y la app calcula diferencia.
Auditar motivo, saldo anterior, resultante y diferencia. El saldo y la
auditoría se guardan en una única transacción: si falla cualquiera de
las escrituras, no debe quedar aplicado el ajuste sin auditoría ni
registrada una auditoría de un ajuste no aplicado. Ambos modos cambian
saldo. Si genera movimiento, aparece en historial pero se excluye de
ingresos, gastos, neto del informe General y presupuestos. Ajustes correctivos crean
nuevos registros; no editar/borrar auditoría original. El ajuste directo
debe conservar auditoría independiente.

## Categorías y presupuestos

El catálogo de categorías y subcategorías es global y compartido entre
espacios; las categorías no tienen `spaceId`. Empieza vacío, sin seed ni
registros predefinidos. Una categoría tiene UUID, nombre, tipo `INCOME` o
`EXPENSE` y estado activo/inactivo. Su tipo no cambia después de crearla.
Una subcategoría tiene UUID, `categoryId`, nombre y estado activo/inactivo;
hereda el tipo de su categoría y no almacena un tipo duplicado.

Los nombres se recortan con `trim`, deben contener al menos un carácter y
no pueden exceder 100 caracteres después del recorte. Se permiten nombres
repetidos, incluso al ignorar diferencias de mayúsculas/minúsculas; el
nombre no es una clave.

Las categorías y subcategorías se desactivan de forma reversible, tengan
historial o no. No se borran físicamente ni se modifican sus referencias
históricas al renombrar o desactivar. Desactivar una subcategoría no
afecta al padre ni a otras subcategorías. Desactivar o reactivar una
categoría solo cambia el estado del padre y conserva el estado individual
de cada subcategoría. La categoría debe estar activa para renombrarla; la
subcategoría y su padre deben estar activos para renombrar la
subcategoría.

Cada ingreso o gasto individual debe asignarse a una categoría activa
cuyo tipo corresponda al movimiento; la subcategoría es opcional. Solo
categorías activas pueden recibir nuevas asignaciones. Una nueva
asignación a subcategoría requiere que estén activos tanto ella como su
padre y que el tipo de categoría corresponda al movimiento. La
desactivación de cualquier elemento del catálogo no elimina ni excluye
movimientos históricos: siguen contando en informes y presupuestos
históricos. Esta regla no activa movimientos anulados.

Presupuestos mensuales solo para gasto. Gasto válido cuenta; anulaciones,
transferencias, pagos de tarjeta y ajustes no cuentan. Si hay presupuesto
de categoría y subcategoría, se actualizan ambos consumos
independientemente; límites no se suman. Límite cero permitido: porcentaje
"No aplica"; mostrar consumo y exceso. Cambiar límite recalcula al
instante.

## Informes

Periodos: mes actual, mes anterior, año actual y personalizado. Filtros:
espacio, cuenta activa, categoría/subcategoría y persona. Mantener
filtros al cambiar pestaña. Neto = ingresos elegibles menos gastos
elegibles. No snapshots P0 ni comparación de periodos. Saldos de cuentas
no son patrimonio neto. Movimientos anulados quedan fuera de los cálculos
actuales. La inactividad de una cuenta o espacio se aplica según sus
reglas de alcance; la inactividad de una categoría o subcategoría no
excluye sus movimientos históricos de informes ni presupuestos históricos.
Reembolsos vinculados reducen gasto neto y no son ingresos ordinarios;
ingresos independientes sí cuentan como ingreso.

## Personas y gastos compartidos

Persona opcional por movimiento. Ticket hereda persona a partidas salvo
asignación explícita; cambiar persona del ticket actualiza solo las
heredadas. Reportes por persona no duplican gasto consolidado. Gastos
compartidos distinguen pagador y deudores. Reparto por importes, partes
iguales o porcentajes; importes suman exactamente y porcentajes 100%.
Para repartos que requieran redondeo se usa el método de mayores restos:
se asignan primero los centavos enteros inferiores y los centavos
restantes se distribuyen según las fracciones decimales mayores. Los
empates se resuelven de forma determinista por identificador interno de
persona en orden ascendente. Se
admiten pagos parciales, liquidación y compensación de deudas cruzadas;
conservan historial y no son ingresos/gastos. No pagar más que la deuda
pendiente sin operación explícita de excedente. Préstamos personales
fuera de P0.

## Tickets divididos

Ticket padre y partidas: saldo de cuenta cambia una sola vez por el
total. Modo rápido por categoría y detalle opcional por
producto/concepto. Cada partida usa cantidad × precio unitario o importe
final directo. Suma exacta obligatoria; no guardar con diferencia ni
ajustar automáticamente. Editar/anular padre y partidas atómicamente; no
anular partidas individuales en P0. Subcategorías alimentan su consumo y
el de categoría padre cuando aplique sin doble conteo consolidado.

## Tarjetas P0

Deuda inicial independiente, sin gasto. Compra aumenta deuda y cuenta
como gasto una vez. Pago: el usuario selecciona tarjeta, cuenta de origen e importe; se
permiten pagos parciales y el importe no puede superar la deuda pendiente
de la tarjeta. El pago reduce la cuenta de origen y la deuda en una única
transacción, sin gasto adicional. La cuenta de origen debe cumplir su
configuración `allowNegativeBalance`: si está desactivada, el pago se
rechaza cuando deja saldo negativo; si está activada, puede dejar saldo
negativo. El importe nunca puede superar la deuda pendiente de la tarjeta.
Si falla cualquiera de los cambios, ninguno queda aplicado. Mostrar solo
deuda pendiente, no límite ni crédito disponible. MSI, intereses, comisiones, corte/vencimiento, recordatorios
y conciliación automática fuera de P0. El flujo de pago aprobado requiere seleccionar la cuenta de origen y
el importe, permite pagos parciales y no permite superar la deuda
pendiente.

## Reembolsos P0

Parciales/totales vinculados a compra e ingresos independientes sin
compra. Reembolso vinculado reduce gasto neto y presupuesto de categoría
original; aumenta cuenta receptora o reduce deuda si se devuelve a
tarjeta. Acumulado no puede superar lo reembolsable. Compra y reembolsos
conservan registros separados. Editar/anular compra valida reembolsos
asociados.

## Importación/exportación

CSV/TXT: un archivo por entidad dentro de ZIP con `manifest.txt`; UTF-8,
`;`, encabezados, fechas `YYYY-MM-DD`, importes con punto decimal sin
símbolo. XLSX: un libro, hoja por entidad. Exportar entidad completa o
filtrar por fecha, espacio, cuenta, tipo, categoría y persona según
aplique. Incluir relaciones necesarias para transferencias, tickets,
tarjetas, gastos compartidos y reembolsos. Importación con vista previa,
validación de dependencias, válidos/inválidos/posibles duplicados.
Importar válidos o cancelar todo; candidatos a duplicado se pueden
omitir o importar como nuevos. No usar IDs de origen como detector
obligatorio; coincidencia de campos solo señala candidato. No
sobrescribir registros existentes. Transferencias como par indivisible.
Informe descargable por intento, incluso con cero importaciones. Si
falla su generación o guardado, comunicar claramente el fallo, no
presentar el informe como disponible y permitir reintentar generarlo
cuando el resultado del intento siga disponible. La aplicación debe
conservar el resultado del intento mientras sea necesario para ese
reintento; si no puede hacerlo, explicar que no es posible recuperar el
informe y no afirmar que se descargó.

## Respaldo/restauración

Respaldo completo distinto de exportación tabular. Puede ser sin cifrar
o cifrado con contraseña; contraseña olvidada no recuperable y nunca en
logs. Incluir versión de formato/esquema. Validar estructura, integridad
y compatibilidad antes de escribir. Crear copia previa automática y
bloquear restauración si no puede generarse. Rechazar archivo corrupto,
contraseña incorrecta o versión futura incompatible sin alterar datos
actuales. Si falla a mitad, informar e intentar recuperar desde copia
previa; no prometer rollback atómico completo. No ignorar
entidades/campos desconocidos silenciosamente.
