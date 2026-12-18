# Plan de pruebas

## Cuentas/espacios

1. Cuenta pertenece a un espacio; Total solo agrega cuentas activas de espacios activos.
2. Cuenta con historial se desactiva, conserva datos y no admite operaciones nuevas.
3. Reactivar cuenta no crea movimientos; reactivar espacio no reactiva cuentas automáticamente.
4. Espacio solo se desactiva sin cuentas activas y no admite operaciones cuando está inactivo.
5. Cuenta predeterminada se conserva por espacio; debe pertenecer a ese espacio y estar activa. Si se desactiva, se solicita otra o se elige una cuenta activa válida sin apuntar a otro espacio.

## Movimientos/transferencias/ajustes

6. Crear y editar movimientos rechaza fechas anteriores a `openingDate`; al importar, cada registro con fecha anterior se rechaza y aparece en el informe sin alterar registros existentes.
7. Editar importe, cuenta, fecha, categoría o tipo recalcula saldo, presupuesto e informes. Cambiar categoría comprueba el saldo inalterado cuando corresponde, el presupuesto anterior y nuevo, y los informes por categoría.
8. Anular conserva historial y excluye explícitamente de saldos vigentes, presupuestos e informes actuales.
9. Transferencia actualiza ambos lados atómicamente y no cuenta como ingreso/gasto; aplica también entre espacios. Cada lado se relaciona con su cuenta y espacio; los filtros respetan el espacio de cada lado. Si uno de los espacios/cuentas está inactivo, no se crean nuevas transferencias; las existentes se conservan y no dejan efectos parciales. Al desactivar un espacio, el saldo consolidado excluye las cuentas de ese espacio y conserva únicamente los efectos aplicables a espacios/cuentas activos; verificar que no haya saldo parcial o doble conteo en el espacio activo receptor/emisor.
10. Anular transferencia nunca deja un lado activo.
11. Ajuste directo calcula diferencia y audita motivo, saldo anterior/resultante y modalidad.
12. Ajuste con movimiento cambia saldo, aparece en historial y queda fuera de ingresos, gastos, neto General y presupuestos.
13. Corrección crea ajuste nuevo y conserva auditoría previa.
14. Fallo en edición conserva versión anterior.
15. Fallo al persistir ajuste directo o su auditoría revierte la transacción completa: no queda saldo cambiado sin auditoría ni auditoría sin ajuste aplicado.

## Categorías/presupuestos/informes

Las pruebas 16–21 requieren movimientos, presupuestos o informes y
pertenecen a las etapas que implementen esos consumidores. El catálogo
Room se verifica ahora con las pruebas 59–68, sin crear tablas simuladas.

16. Categoría de ingreso no se asigna a gasto ni viceversa.
17. Consumo de categoría/subcategoría se actualiza en ambos trackers sin sumar límites.
18. Cambio de límite recalcula uso; límite cero muestra "No aplica".
19. Transferencias, ajustes, pagos de tarjeta y anulaciones no consumen presupuesto.
20. Periodos y neto son correctos. Verificar filtros por espacio y persona y que periodo y filtros se conserven al cambiar de pestaña.
21. Cuentas/espacios inactivos y movimientos anulados se excluyen de informes actuales; los ajustes no alteran el neto del informe General.

## Personas/tickets/deudas

22. Persona opcional y reporte por persona no duplican gasto consolidado.
23. Cambiar persona de ticket actualiza asignaciones heredadas, no explícitas.
24. Suma de partidas debe igualar ticket; fallo de edición deja versión anterior.
25. Anular ticket anula padre y partidas atómicamente.
26. Repartos validan suma/porcentaje; para partes iguales o porcentajes que requieran redondeo, mayores restos asigna los centavos sobrantes de forma determinista; empates se resuelven por ID interno ascendente.
27. Pagos parciales/liquidaciones/compensaciones actualizan deuda sin ser ingreso/gasto; no pagar exceso sin operación explícita.

## Tarjetas/reembolsos

28. Deuda inicial de tarjeta no es gasto.
29. Compra cuenta una vez; pago parcial reduce cuenta origen y deuda en una transacción, sin segundo gasto. Rechazar importe mayor que la deuda pendiente; fallo de persistencia no deja un solo lado aplicado. Verificar que el origen sea una cuenta activa de un espacio activo y que permita salidas de dinero; una cuenta «Otra cuenta no crediticia» elegible se acepta y una sin capacidad de salida se rechaza.
30. Validar la política configurable de saldo de la cuenta origen: si `allowNegativeBalance` está desactivado, rechazar un pago que deje la cuenta en negativo; si está activado, permitirlo siempre que el pago no supere la deuda pendiente de la tarjeta. No omitir la validación de la deuda de la tarjeta ni la atomicidad.
31. Reembolso parcial/total reduce gasto neto y presupuesto original; no supera restante reembolsable.
32. Reembolso a tarjeta reduce deuda; a cuenta incrementa saldo.
33. Ingreso independiente sí cuenta como ingreso.
34. Editar/anular compra valida reembolsos relacionados.

## Importación/exportación

35. CSV/TXT cumplen UTF-8, `;`, encabezados, fechas e importes normalizados; ZIP contiene manifest.
36. XLSX tiene una hoja por entidad.
37. Exportación admite conjunto completo o filtros.
38. Vista previa identifica inválidos, candidatos duplicados y dependencias.
39. Candidatos duplicados se pueden omitir/importar como nuevos; existentes no se sobrescriben.
40. Transferencias se importan como par indivisible.
41. Versión futura incompatible se rechaza antes de escribir.
42. Informe descargable se genera incluso con cero importaciones. Simular fallo al generar/guardar el informe: comunicar el fallo, no mostrar descarga exitosa y permitir reintento si el resultado sigue disponible; si no puede recuperarse, explicarlo al usuario.

## Respaldo/restauración

43. Respaldo normal y cifrado se crean correctamente; contraseña nunca se registra.
44. Archivo corrupto, contraseña incorrecta o versión incompatible bloquean restauración.
45. Si no se puede crear copia previa, restauración no inicia.
46. Fallo a mitad se informa y se intenta recuperar copia previa; verificar y reportar resultado real, sin falso éxito.
47. Campos/entidades desconocidos no se descartan silenciosamente.
48. Prueba de ida y vuelta de respaldo/restauración: crear datos relacionados de cuentas/espacios, incluyendo al menos una cuenta no crediticia con `allowNegativeBalance=true` y otra con `false`, transferencia con ambos lados, ticket y partidas, compra/pago de tarjeta y reembolso; crear respaldo, restaurarlo en una base de prueba limpia y verificar que se conservan los registros, importes, estados, el valor exacto de `allowNegativeBalance` de cada cuenta y todas las relaciones entre ellos.

## Política de saldos negativos por cuenta

49. Al crear una cuenta no crediticia nueva, `allowNegativeBalance` queda activado por defecto y el valor se conserva al cerrar/abrir la aplicación.
50. Con `allowNegativeBalance` activado, una operación válida puede dejar la cuenta no crediticia en negativo y el saldo final calculado es exacto.
51. Con `allowNegativeBalance` desactivado, rechazar cualquier operación nueva o edición cuyo saldo final resultante sea negativo y conservar saldos, movimientos e informes sin cambios parciales; esta regla no bloquea anulaciones lógicas.
52. No permitir desactivar `allowNegativeBalance` mientras el saldo actual de la cuenta sea negativo; informar el motivo y conservar la configuración anterior. Permitir el cambio cuando el saldo sea cero o positivo.
53. Una transferencia que dejaría negativa una cuenta de origen con la opción desactivada se rechaza completa; si la opción está activada, se aplica atómicamente y ambos lados quedan registrados.
54. Edición y operaciones vinculadas recalculan los saldos resultantes y respetan la configuración de cada cuenta; si una edición deja un saldo negativo prohibido, se rechaza sin perder la versión anterior ni aplicar efectos parciales. La anulación lógica, en cambio, siempre se permite aunque el saldo recalculado quede negativo; el movimiento se excluye de saldos vigentes y conserva su historial, sin efectos parciales.
55. Importación valida la política de saldo de las cuentas afectadas antes de aplicar registros; un registro o conjunto rechazado se informa en el reporte y no deja efectos parciales ni sobrescribe datos existentes.
56. Ajustes de saldo respetan la política: no se puede fijar un saldo final negativo cuando `allowNegativeBalance` está desactivado; el ajuste y su auditoría permanecen atómicos.
57. Pago de tarjeta respeta la configuración de la cuenta no crediticia de origen y nunca supera la deuda pendiente de la tarjeta; verificar ambas restricciones de forma independiente.
58. Al crear una cuenta no crediticia con `allowNegativeBalance=false`, rechazar un saldo inicial menor que cero antes de persistir la cuenta; con la opción activada, permitir el saldo inicial negativo. En caso de rechazo, no crear la cuenta ni alterar otras cuentas, saldos o informes.

## Catálogo global de categorías y subcategorías

59. La base inicial no contiene categorías ni subcategorías. Crear y consultar categorías `INCOME` y `EXPENSE`; permitir nombres repetidos sin distinguir mayúsculas/minúsculas.
60. Nombres recortan espacios exteriores; vacío y solo espacios se rechazan; aceptar 100 caracteres y rechazar más de 100 después del recorte.
61. Renombrar mantiene UUID y tipo; el contrato de edición no permite cambiar el tipo.
62. Una subcategoría requiere un padre existente, conserva UUID y hereda su tipo; la consulta por categoría devuelve solo sus subcategorías.
63. El tipo se persiste como texto estable; UUID y estados sobreviven al cierre y reapertura de Room.
64. Categoría y subcategoría activas admiten renombrado; categoría inactiva, subcategoría inactiva o padre inactivo lo rechazan sin cambiar el nombre.
65. Desactivar/reactivar un padre solo cambia el estado del padre. Las subcategorías se activan/desactivan independientemente y conservan sus estados en ambos cambios.
66. Reglas de dominio rechazan nuevas asignaciones a categoría inactiva, a subcategoría inactiva o cuyo padre esté inactivo, y rechazan tipo incompatible. Las escrituras reales de asignación se probarán con los consumidores futuros.
67. La FK de subcategoría rechaza padres inexistentes y no permite borrar en cascada; no hay operación de borrado físico en el repositorio.
68. Migrar esquema Room 1→2 crea las tablas del catálogo vacío y conserva exactamente espacios, cuentas, relaciones y valores existentes. Referencias históricas desde movimientos/informes se probarán cuando esas entidades existan.
69. Crear ingresos y gastos individuales conserva UUID, tipo, importe positivo, fecha y relaciones con cuenta/categoría/subcategoría; las categorías de tipo incompatible y las subcategorías inactivas o de otro padre se rechazan.
70. Rechazar importes cero y negativos; aceptar valores positivos hasta el límite representable y rechazar desbordamientos sin escrituras parciales.
71. Rechazar movimientos para cuentas inexistentes/inactivas, espacios inactivos, tarjetas de crédito no soportadas en este incremento y fechas anteriores a `openingDate`.
72. Aplicar `allowNegativeBalance` al saldo derivado: con la opción desactivada, rechazar gastos que dejarían saldo negativo; con ella activada, aceptar el resultado negativo.
73. El saldo derivado suma ingresos y resta gastos no anulados al saldo inicial, sin persistir una columna de saldo actual; una operación fallida no modifica el historial ni el saldo.
74. La migración Room 2→3 agrega movimientos sin alterar espacios, cuentas, categorías ni subcategorías existentes; valida claves foráneas, índices y catálogo sin filas iniciales.
75. La creación no acepta movimientos marcados como anulados; edición y anulación lógica se probarán en la etapa que implemente esas operaciones.
76. Transferencias exigen importe positivo y cuentas distintas; se rechazan cero, negativos y origen igual a destino con errores tipados y sin registros parciales.
77. Se rechazan cuentas inexistentes, inactivas o de crédito en cualquiera de los extremos y espacios inactivos; no se cambian estados de cuentas o espacios como efecto secundario.
78. Solo se aplica `allowNegativeBalance` al origen: se rechaza el débito negativo cuando está desactivado y se permite cuando está activado; un destino con saldo negativo no se rechaza por su política.
79. Una transferencia entre cuentas de distintos espacios activos conserva ambos vínculos, fecha ISO e importe exacto, y produce débito/crédito iguales.
80. El saldo derivado combina saldo inicial, movimientos válidos y transferencias sin desbordamiento intermedio; desbordamiento del saldo resultante en cualquiera de los extremos rechaza la transferencia.
81. Las transferencias no aparecen en consultas de movimientos individuales ni se clasifican como ingresos/gastos o categorías; cada lado del saldo se contabiliza una sola vez.
82. Un fallo al insertar la operación lógica no deja transferencia ni cambia los saldos derivados de ninguna cuenta.
83. Las FKs mantienen origen y destino; no permiten transferencias huérfanas ni borrado físico en cascada de cuentas relacionadas.
84. Migrar Room 3→4 conserva espacios, cuentas, categorías, subcategorías y movimientos, y crea el catálogo de transferencias vacío con sus FKs e índices.
85. Las consultas de transferencia por ID, listado completo y listado por cuenta devuelven la relación única vinculada al origen y al destino. La edición y anulación de transferencias siguen pendientes para su propio incremento.
86. Rechazar el cambio de `allowNegativeBalance` a desactivado cuando movimientos o transferencias dejen el saldo derivado negativo; permitirlo con saldo cero o positivo y conservar el rechazo cuando el saldo inicial sea negativo.
87. La persistencia rechaza importes de transferencia no positivos y origen igual a destino en bases nuevas y migradas; la migración conserva transferencias existentes y mantiene FKs `NO ACTION`.
88. Editar importe, cuenta, fecha, categoría, subcategoría y tipo valida el movimiento resultante, recalcula saldos de cuentas afectadas y conserva UUID/relaciones; categoría histórica inactiva se conserva solo si no se reasigna.
89. Ediciones inválidas por importe, fecha, estado de cuenta/espacio, categoría/subcategoría o saldo negativo no cambian el registro ni los saldos.
90. Anular ingreso/gasto conserva el movimiento en historial, lo excluye del saldo derivado y permite saldo negativo como corrección incluso con `allowNegativeBalance=false`; una segunda anulación y editar un anulado se rechazan.
91. Una falla de persistencia durante edición no aplica cambios parciales; transferencias existentes siguen incluidas sin doble conteo en los saldos.
