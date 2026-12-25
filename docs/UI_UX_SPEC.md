# Especificación UI/UX

## Principios

Importes exactos, listas/tablas primero y gráficos complementarios.
Formularios rápidos por defecto. Estados vacíos y errores claros. No
afirmar éxito si una operación falla.

## Inicio

En Inicio, mostrar el monto total y el selector de gastos e ingresos,
conservando su comportamiento actual. Eliminar exclusivamente la gráfica
circular por categorías. Mantener la visualización de gastos por categoría:
cada fila muestra icono, nombre y monto gastado. No mostrar porcentajes,
barras de proporción ni gráficas de distribución en Inicio. Los porcentajes
de consumo y los indicadores de límites pertenecen a Presupuestos. Usar
datos reales de la aplicación, sin importes ficticios.

Usar la paleta de marca: verde `#00A878`, azul eléctrico `#3867F5`, coral
`#F04465`, violeta `#963EEA`, amarillo `#F5B800` y turquesa `#00B8C8`.
Aplicar colores saturados a iconos, acciones y elementos destacados, con
fondos claros, tarjetas limpias y texto oscuro. El amarillo puede aparecer
en iconos y acentos sobre fondos claros; evitarlo como texto pequeño si el
contraste no es suficiente.

Permitir crear cuenta "Efectivo" con MXN \$0. Las categorías y subcategorías inactivas se
conservan para las referencias históricas y estas siguen contando en
informes y presupuestos históricos.

## Dashboard, cuentas

Mostrar `Total` como agregado de cuentas activas en espacios activos;
opción para ocultar importes. Distinguir saldo inicial de saldo actual.
Cuentas con historial se desactivan. Explicar que, si está desactivada, se
rechazan operaciones nuevas y ediciones que dejarían saldo negativo; la
anulación lógica siempre se permite para corregir el historial, aunque el
saldo recalculado quede negativo. No permitir desactivar la opción mientras
el saldo actual sea negativo y explicar el motivo. La cuenta predeterminada siempre debe ser una cuenta activa. Si deja de ser válida, solicitar otra o elegir una cuenta activa
válida.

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

La pantalla P0 mínima de tarjetas permite consultar tarjetas y deuda
pendiente, abrir detalle, crear una tarjeta con deuda inicial no negativa,
crear el espacio/cuenta de origen que requiere la instalación inicial y
registrar un pago con fecha, tarjeta, cuenta de origen e importe. Los
pagos pueden usar una cuenta de otro espacio cuando ambas cuentas y ambos
espacios estén activos. La UI delega validación y persistencia a los casos
de uso; no incluye límites de crédito, crédito disponible, MSI, corte ni
vencimiento.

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
