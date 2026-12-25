# Especificación del proyecto

## Objetivo

Aplicación Android nativa, offline-first, para registrar cuentas y
movimientos financieros con una experiencia simple, visual y confiable.
La Fase 1 debe permitir entender el saldo disponible en cuentas de dinero
y la deuda pendiente en tarjetas, sin confundir ambos conceptos.

## Stack y principios

- Kotlin, Jetpack Compose y Room.
- Capas de presentación, dominio y datos.
- Operación local sin autenticación remota ni conexión bancaria.
- Importe monetario como `Long` en centavos de MXN; cálculos exactos y con
  detección de desbordamiento.
- Historial financiero persistente; no borrar registros para ocultar
  correcciones.

## Fase 1: MVP financiero local

Incluye:

- Crear cuentas de efectivo, banco y tarjeta de crédito básica.
- Saldo inicial opcional para efectivo/banco, predeterminado a MXN $0.
  Permitir saldo negativo en efectivo y banco.
- Deuda inicial opcional para tarjeta, predeterminada a MXN $0 y nunca
  negativa.
- Registrar y consultar ingresos y gastos con importe, fecha, categoría y
  nota opcional. Los movimientos guardados no se editan ni anulan en esta
  fase.
- Categorías iniciales editables con icono; separar categorías de ingreso
  y gasto. La lista de gastos iniciales está definida en
  `BUSINESS_RULES.md`; no usarla para ingresos.
- Consultar cuentas, historial básico y saldos calculados.
- Transferir entre cuentas de efectivo/banco. También permitir una
  transferencia desde efectivo/banco hacia una tarjeta para registrar un
  pago de deuda.
- Registrar compras con tarjeta como gastos que aumentan la deuda. Un
  pago reduce la deuda y el saldo de origen sin volver a contar como gasto.
- UX amigable, colores vivos accesibles, acciones con iconos y datos
  reales, sin importes ficticios.

Fuera de la Fase 1: espacios, personas, edición/anulación de movimientos,
presupuestos, informes avanzados, tickets divididos, reembolsos, gastos
compartidos, cuotas/intereses/comisiones de tarjeta, importación/exportación,
respaldo restaurable, notificaciones, conexión bancaria, nube y web.

## Fase 2: organización y control

Propuesta para revisión posterior: edición y anulación lógica, gestión
completa de categorías/cuentas, presupuestos, informes por periodo y
exportación/importación manual CSV. Esta fase no empieza automáticamente
al completar la Fase 1; necesita alcance y aprobación propios.

## Fase 3: resiliencia y funciones financieras ampliadas

Propuesta para revisión posterior: respaldo/restauración, XLSX, tickets
divididos, reembolsos, gastos compartidos y herramientas adicionales para
tarjetas. Cada función requiere sus reglas, modelo y pruebas aprobados.

## Fase 4: capacidades futuras sujetas a decisión

Evaluar API/backend, sincronización entre dispositivos y web. Una función
de IA es una posibilidad de aprendizaje/futuro, no parte de las fases
aprobadas: no debe calcular saldos ni crear movimientos autónomamente y no
puede enviar datos financieros a servicios externos sin decisión explícita
de privacidad y producto.

La conexión automática con bancos y la descarga/sincronización de sus
movimientos quedan fuera de todas las fases definidas aquí y requieren una
aprobación independiente.

## Terminología

Se sustituyen las etiquetas P0/P1/P2 por **Fase 1/2/3/4**. P0/P1/P2 suelen
ser prioridades relativas y no expresan claramente una hoja de ruta. En
Cuentia, una fase es un alcance de entrega con criterios de salida; las
funciones de fases posteriores no quedan autorizadas por mencionar la fase.
