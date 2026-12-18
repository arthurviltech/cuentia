# Especificación UI/UX

## Principios

Importes exactos, listas/tablas primero y gráficos complementarios.
Formularios rápidos por defecto. Estados vacíos y errores claros. No
afirmar éxito si una operación falla.

## Inicio

Permitir crear cuenta "Efectivo" con MXN \$0 o iniciar sin cuentas.
El catálogo global de categorías empieza vacío; no ofrece seed ni
categorías predefinidas. Las categorías y subcategorías inactivas se
conservan para las referencias históricas y estas siguen contando en
informes y presupuestos históricos. Personas manuales. No solicitar
permiso de notificaciones en P0.

## Dashboard, cuentas y espacios

Mostrar `Total` como agregado de cuentas activas en espacios activos;
opción para ocultar importes. Distinguir saldo inicial de saldo actual.
Cuentas/espacios con historial se desactivan. En creación y edición de
cuentas no crediticias, mostrar «Permitir saldo negativo», activado por
defecto en cuentas nuevas. Si la opción se desactiva durante la creación,
rechazar un saldo inicial negativo. Explicar que, si está desactivada, se
rechazan operaciones nuevas y ediciones que dejarían saldo negativo; la
anulación lógica siempre se permite para corregir el historial, aunque el
saldo recalculado quede negativo. No permitir desactivar la opción mientras
el saldo actual sea negativo y explicar el motivo. La opción no se muestra
para tarjetas de crédito. La cuenta predeterminada
se configura por espacio y siempre debe ser una cuenta activa de ese
espacio. Si deja de ser válida, solicitar otra o elegir una cuenta activa
válida del mismo espacio.

## Movimientos y tickets

Gasto con categoría predeterminada; división de ticket en opciones
adicionales. Edición recalcula efectos. Anulación conserva historial y
excluye de cálculos actuales. Persona opcional. Ticket admite división
rápida por categoría y detalle por concepto; cada partida permite
cantidad/precio o importe final. Mostrar diferencia y bloquear guardado
si suma no coincide. Distinguir asignación heredada de persona y
explícita.

## Ajustes

Elegir ajuste directo o mediante movimiento. Introducir saldo final;
mostrar diferencia, motivo, saldo anterior y resultante. Explicar
exclusión de informes ordinarios y presupuestos.

## Tarjetas y gastos compartidos

Mostrar deuda pendiente, no límite/crédito disponible. Pago de tarjeta: seleccionar tarjeta, cuenta de origen e importe;
permitir pagos parciales y bloquear importes superiores a la deuda
pendiente. Comunicar que el pago reduce deuda y no genera gasto
adicional. MSI y recordatorios fuera
de P0. En gastos compartidos mostrar pagador, asignaciones y saldos de
deuda; liquidaciones no aparecen como ingresos/gastos.

## Informes

Pestañas General/Gastos/Ingresos. Periodos mes actual, mes anterior, año
actual y personalizado. Filtros por espacio, cuenta,
categoría/subcategoría y persona. Mantener periodo al cambiar pestaña.
Sin datos: cero y estado vacío. No llamar patrimonio neto a los saldos
de cuentas.

## Historial, importación y respaldo

Historial agrupado por fecha, búsqueda/filtros y anulados distinguibles.
Vista global excluye cuentas/espacios inactivos. Importación muestra
previsualización y decisiones sobre candidatos duplicados. Generar
reporte descargable por intento, incluso con cero registros importados.
Si falla su generación/guardado, mostrar un error claro y permitir
reintentar cuando el resultado siga disponible; nunca mostrar una
descarga exitosa si no ocurrió. Restauración requiere confirmación, validación y
copia previa exitosa; diferenciar respaldo cifrado y sin cifrar.
