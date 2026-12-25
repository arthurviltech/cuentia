# Especificación UI/UX

## Principios

- Registro rápido, con etiquetas claras, pocas decisiones y mensajes de
  error accionables.
- Mostrar importes exactos de datos reales; nunca inventar importes de
  ejemplo en Inicio.
- Iconos en la mayoría de acciones y categorías, acompañados de texto
  cuando la acción pueda afectar dinero.
- Accesibilidad: contraste suficiente, targets táctiles cómodos, soporte
  de escalado de texto y no depender únicamente del color para comunicar
  ingreso, gasto o deuda.

## Dirección visual

Usar la paleta de marca:

- Verde `#00A878`
- Azul eléctrico `#3867F5`
- Coral `#F04465`
- Violeta `#963EEA`
- Amarillo `#F5B800`
- Turquesa `#00B8C8`

Aplicar colores saturados a iconos, acciones y elementos destacados, con
fondos claros, tarjetas limpias y texto oscuro. Amarillo solo en iconos y
acentos sobre fondos claros; evitarlo como texto pequeño si el contraste
no es suficiente. Validar contraste de todos los estados y combinaciones.

## Inicio

Mantener el monto total y selector entre gastos e ingresos que ya existan
en la pantalla. Eliminar exclusivamente la gráfica circular por categorías.
Mantener lista de gastos por categoría, con icono, nombre y monto; sin
porcentajes, barras de proporción ni gráficas de distribución. Los
porcentajes e indicadores de límites pertenecen a Presupuestos, función
posterior. Mostrar estados vacíos cuando no existan operaciones.

El total principal suma únicamente saldos de efectivo y banco. Mostrar la
deuda de tarjetas por separado; no presentar el total como patrimonio
neto. Permitir ocultar importes si la pantalla ya lo soporta.

## Cuentas y movimientos

- Alta sencilla de cuentas de efectivo, banco o tarjeta.
- Categorías iniciales de ingreso: Bonos, Devoluciones, Préstamos, Rentas,
  Sueldo, Otros, Reembolso, Ahorro e Intereses; usar los iconos Material
  recomendados en `BUSINESS_RULES.md`.
- Categorías iniciales de gasto: Alimentos, Despensa, Entretenimiento,
  Finanzas, Ropa y Calzado, Salud y Belleza, Servicios, Transporte,
  Varios, Vivienda, Viajes, Otros y Apuestas; usar los iconos Material
  recomendados en `BUSINESS_RULES.md`. Permitir agregar categorías y
  cambiar nombre/icono. Mantener ingreso y gasto como tipos separados.
- Efectivo/banco: saldo inicial opcional con MXN $0 predeterminado;
  permitir registrar saldo negativo.
- Tarjeta: deuda inicial opcional con $0 predeterminado; mostrarla como
  deuda pendiente, no como saldo disponible.
- En el alta de ingreso/gasto solicitar cuenta, tipo de movimiento,
  importe, fecha y categoría; nota opcional.
- Mostrar un resumen de confirmación para la acción de guardar.
- La Fase 1 no permite editar ni anular movimientos guardados; avisarlo
  antes del guardado y en el historial.
- Lista/historial básico ordenado por fecha y con ingreso/gasto
  distinguibles mediante texto, icono y color.

## Transferencias y tarjeta

Permitir elegir origen, destino e importe. Efectivo/banco pueden transferir
entre sí; pueden también enviar una transferencia a tarjeta para pagarla.
Antes de confirmar, etiquetar el destino tarjeta como **Pago de tarjeta** y
explicar que reduce deuda y no crea un gasto nuevo. Bloquear pagos mayores
que la deuda pendiente. Mostrar el saldo/deuda resultante antes de guardar
si el flujo existente lo facilita, y nunca reportar éxito si falla la
persistencia.

## Fuera de la Fase 1

No presentar pantallas o controles de espacios, personas, presupuestos,
informes avanzados, edición/anulación, importación/exportación, respaldo,
cuotas, límite/crédito disponible, MSI, corte/vencimiento o funciones
bancarias automáticas.
