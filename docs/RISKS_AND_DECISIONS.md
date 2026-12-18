# Riesgos y decisiones

## Observaciones originales de Codex --- estado actual

1.  Ajustes de saldo fuera de P0: **resuelto**; incluidos con dos
    modalidades, auditoría y exclusión de informes
    ordinarios/presupuestos.
2.  Pruebas de edición/anulación incompletas: **resuelto en la
    especificación**; las pruebas 7 y 8 cubren la actualización de
    categoría/presupuesto/informes y la exclusión de anulados de saldos,
    presupuestos e informes actuales.
3.  Fallo durante restauración: **parcialmente resuelto**; validación
    previa, copia previa obligatoria, bloquear si no se genera e
    intentar recuperación si falla; sin promesa de rollback atómico
    completo.
4.  Persona en movimientos/reportes: **resuelto**; clasificación local
    P0 y reportes por persona. No aprueba préstamos personales.
5.  Tipos de cuenta y operaciones: **resuelto**; la matriz aprobada
    aparece en la sección «Matriz aprobada de operaciones por tipo de
    cuenta».
6.  Política de saldos negativos: **resuelto**; configurable por cuenta
    no crediticia mediante `allowNegativeBalance`, activado por defecto
    para cuentas nuevas; las operaciones nuevas y ediciones que dejen
    saldo negativo se rechazan cuando la opción está desactivada. La
    anulación lógica siempre se permite aunque deje saldo negativo. No se
    puede desactivar la opción mientras el saldo actual sea negativo y no
    se admite saldo inicial negativo si se crea la cuenta con la opción
    desactivada. Las tarjetas siguen reglas propias de deuda.
7.  Cuenta predeterminada: **resuelto**; se configura por espacio.
8.  Categorías ingreso/gasto: **resuelto**; catálogo global compartido,
    con tipo de ingreso/gasto, vacío al inicio y sin seed. Tipos
    inmutables, subcategorías con tipo heredado, nombres no únicos y
    desactivación reversible con conservación del historial.
9.  Contrato de respaldo: **parcial**; versiones y validaciones
    definidas, falta formato técnico exacto y política técnica de
    entidades/campos desconocidos.

## Decisiones aprobadas posteriores

-   Pago de tarjeta: seleccionar cuenta de origen e importe; permitir
    pagos parciales, sin superar la deuda pendiente; actualización de
    cuenta y tarjeta atómica y sin gasto adicional.
-   Reparto de centavos: mayores restos, con desempate por identificador
    interno de persona ascendente.
-   Cuenta predeterminada por espacio; debe pertenecer al espacio y
    estar activa.
-   CSV/TXT/XLSX es requisito de salida de la primera distribución P0.
-   Tarjetas básicas y deuda inicial en P0; MSI, intereses, comisiones,
    corte/vencimiento fuera.
-   Reembolsos parciales/totales vinculados en P0.
-   Tickets divididos con suma exacta y atomicidad.
-   Gastos compartidos, deudas derivadas, liquidaciones y compensaciones
    en P0; préstamos personales fuera.
-   Importación/exportación con filtros, vista previa, revisión de
    posibles duplicados e informe por intento.
-   Respaldo cifrado opcional, contraseña no recuperable, copia previa
    obligatoria y recuperación de mejor esfuerzo.
-   Sin notificaciones ni bloqueo propio de app en P0.

## Matriz aprobada de operaciones por tipo de cuenta

| Operación | Efectivo | Banco | Otra cuenta no crediticia | Tarjeta de crédito |
|---|---|---|---|---|
| Saldo inicial | Sí | Sí | Sí | Sí, como deuda inicial |
| Ingreso ordinario | Sí | Sí | Sí | No |
| Gasto ordinario | Sí | Sí | Sí | Sí, como compra con tarjeta |
| Transferencia ordinaria | Sí | Sí | Sí | No |
| Cuenta de origen para pago de tarjeta | Sí | Sí | Sí, si permite salidas de dinero | No |
| Cuenta destino para pago de tarjeta | No | No | No | Sí |
| Ajuste de saldo | Sí | Sí | Sí | Sí, como ajuste de deuda diferenciado |

Reglas transversales aprobadas:
- Una cuenta de tipo «Otra cuenta no crediticia» puede ser origen de un pago de tarjeta si está activa, pertenece a un espacio activo y permite operaciones de salida de dinero. La elegibilidad se determina por el estado de la cuenta/espacio y su capacidad de registrar salidas; no depende de una categoría especial de cuenta.
- La cuenta de origen debe estar activa, pertenecer a un espacio activo y permitir salidas. Si su `allowNegativeBalance` está desactivado, un pago que deje su saldo negativo se rechaza; si está activado, puede aceptarse siempre que el pago no supere la deuda pendiente de la tarjeta.
- Para cuentas no crediticias, `allowNegativeBalance` se activa por defecto en cuentas nuevas. No se puede desactivar mientras el saldo actual sea negativo. Si la opción está desactivada al crear una cuenta, su saldo inicial no puede ser negativo. La anulación lógica siempre se permite aunque deje el saldo recalculado en negativo; esta excepción no se aplica a nuevas operaciones ni ediciones. Las tarjetas no usan esta opción.
- El respaldo/restauración debe conservar exactamente `allowNegativeBalance` de cada cuenta; la prueba 48 comprueba los valores `true` y `false` después de la ida y vuelta.
- Una compra con tarjeta registra el gasto una sola vez; el pago de la
  tarjeta reduce la cuenta de origen y la deuda, sin crear otro gasto.
- Las transferencias entre espacios tienen lados vinculados y se aplican
  atómicamente; no cuentan como ingresos ni gastos.
- Los ajustes se excluyen de ingresos/gastos ordinarios y presupuestos.
  En tarjetas, el ajuste modifica la deuda y se distingue de un ingreso o
  gasto ordinario.
- Toda operación que actualice dos cuentas/saldos relacionados debe ser
  atómica.

Las transferencias P0 se limitan a cuentas no crediticias. Se persisten
como una relación única entre origen y destino, no como dos movimientos
ordinarios; el saldo derivado aplica ambos efectos y solo valida la
política `allowNegativeBalance` en el origen.

## Pendientes técnicos

1.  Formato/contenedor técnico exacto de respaldo y detalles de
    cifrado/integridad.
2.  Política técnica para entidades/campos desconocidos, sin descartarlos
    silenciosamente.
3.  Estructura técnica final de auditoría de ajuste directo, respetando
    la atomicidad aprobada y conservando motivo, saldo previo, resultante,
    diferencia y modalidad.
4.  Mecanismo para incluir/declarar dependencias cuando los filtros de
    exportación separan entidades relacionadas.

## Cobertura de pruebas pendiente de mantener

Las pruebas deben cubrir expresamente la configuración de saldo negativo
por cuenta, su valor predeterminado activado en cuentas no crediticias
nuevas, el rechazo de resultados negativos cuando está desactivada, la
excepción de anulación lógica aunque deje saldo negativo, el rechazo de
saldo inicial negativo si la opción está desactivada, la conservación de
`allowNegativeBalance` en respaldo/restauración y la imposibilidad de
desactivarla mientras el saldo actual sea negativo;
fechas anteriores a `openingDate` al crear, editar e importar; exclusión
de ajustes del neto General;
atomicidad de saldo/auditoría; transferencias entre espacios y
desactivaciones; edición de categoría con presupuesto e informes;
filtros por espacio/persona y persistencia al cambiar de pestaña; y
fallo de generación/guardado del informe de importación.

## Riesgos principales

-   Restauración fallida a mitad: copia previa, validación, pruebas y
    recuperación de mejor esfuerzo; sin prometer atomicidad completa.
-   Doble conteo: compras/pagos de tarjeta, reembolsos, gastos
    compartidos y liquidaciones.
-   Integridad: transferencias, tickets, reembolsos y deudas requieren
    transacciones.
-   Privacidad: respaldos sin cifrar contienen datos financieros
    sensibles.
-   Migraciones: probar cada cambio de esquema.
-   No convertir propuestas pendientes en decisiones aprobadas.
