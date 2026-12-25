# Riesgos y decisiones

## Decisiones aprobadas para Fase 1

- Solo moneda MXN.
- Sin espacios ni personas.
- Tipos de cuenta: efectivo, banco y tarjeta de crédito básica.
- Saldo inicial efectivo/banco opcional, $0 predeterminado; se permiten
  saldos negativos.
- Deuda inicial de tarjeta opcional, $0 predeterminado; nunca negativa.
- Categorías de ingreso iniciales: Bonos, Devoluciones, Préstamos, Rentas,
  Sueldo, Otros, Reembolso, Ahorro e Intereses; editables y con iconos
  Material Symbols recomendados.
- Categorías de gasto iniciales: Alimentos, Despensa, Entretenimiento,
  Finanzas, Ropa y Calzado, Salud y Belleza, Servicios, Transporte,
  Varios, Vivienda, Viajes, Otros y Apuestas; editables y con iconos
  Material Symbols recomendados.
- Registrar gasto con tarjeta aumenta la deuda y cuenta como gasto una
  vez.
- Pagar tarjeta mediante transferencia desde efectivo/banco: reduce el
  saldo de origen y la deuda, no registra gasto adicional; pagos parciales
  permitidos, no pagar más que la deuda.
- Transferencias entre efectivo/banco no son ingresos ni gastos.
- Los movimientos y transferencias no se editan ni anulan en Fase 1.
- Colores vivos de marca, iconografía mayoritaria y contraste accesible.
- Roadmap con nombres Fase 1, Fase 2, Fase 3 y Fase 4 en vez de P0/P1/P2.

## Por qué existe el tipo de cuenta

El tipo diferencia dinero disponible de deuda, determina qué operación
puede registrarse y cómo se interpreta el saldo. `CASH` y `BANK` tienen la
misma aritmética en la Fase 1, pero etiquetas e iconos distintos. `CREDIT_CARD`
representa deuda: los gastos la incrementan, los pagos la reducen; no
admite ingresos ni saldo de deuda negativo. El tipo también evita incluir
deuda en el total de dinero y permite validar transferencias/pagos.

## Riesgos principales

- **Doble conteo de pagos de tarjeta:** un pago es transferencia, nunca
  segundo gasto. Cubrirlo con pruebas de extremo a extremo.
- **Modelo actual con espacios:** quitar `LocalSpace` requiere migración
  Room explícita y conservación de los datos existentes; no borrar la
  base como solución.
- **Confusión entre saldo y deuda:** presentar deuda por separado y no
  llamarla crédito disponible ni patrimonio neto.
- **Movimientos inmutables en Fase 1:** advertir antes de guardar. Evaluar
  edición/anulación lógica en Fase 2, manteniendo historial.
- **Datos financieros privados:** mantener todo local; no enviar registros
  a IA o servicios externos sin aprobación explícita.

## Pendientes de definición visual/técnica

1. “Préstamos” y “Ahorro” están en las categorías de ingreso solicitadas;
   revisar su tratamiento si se agregan informes, para distinguir ingreso
   ganado, pasivo y transferencias internas.
2. “Devoluciones” y “Reembolso” pueden solaparse; se conservan como
   categorías separadas porque así aparecen en la referencia.
3. Selección final de componentes/recursos Compose para iconos, contraste
   y pruebas de accesibilidad.
4. Versiones y orden de migración Room desde el esquema de prototipo.
5. Fase 2 y posteriores requieren definición y aprobación independiente;
   su lista actual en `PROJECT_SPEC.md` es propuesta, no compromiso.

No hay aprobación para conexión automática con bancos, descarga o
sincronización de movimientos bancarios, ni transmisión de datos
financieros a sistemas de IA.
