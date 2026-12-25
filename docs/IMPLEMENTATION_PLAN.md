# Plan de implementación

No iniciar una fase sin autorización explícita. La terminología vigente es
Fase 1, Fase 2, etc.; no usar P0/P1/P2 como sinónimos en nuevos documentos.

## Etapa 0: definición

Consolidar alcance y criterios de aceptación de la Fase 1. Las decisiones
de tipos de cuenta, saldos negativos, categorías iniciales, tarjetas y
transferencias quedan en `PROJECT_SPEC.md`, `BUSINESS_RULES.md` y
`RISKS_AND_DECISIONS.md`. Esta documentación no autoriza por sí sola
cambios de código.

## Fase 1: MVP local

1. Base Room sin espacios: cuentas de efectivo, banco y tarjeta, categorías
   con iconos y movimientos.
2. Flujos de alta y consulta de cuenta; saldo inicial/deuda inicial.
3. Registro de ingresos/gastos y cálculo derivado de saldos.
4. Transferencias entre cuentas de dinero y pagos de tarjeta modelados como
   transferencia hacia tarjeta.
5. Pantallas Compose con UX y paleta definidas en `UI_UX_SPEC.md`.
6. Pruebas de reglas monetarias, atomicidad, persistencia y escenarios de
   tarjeta/transferencia antes de dar la fase por completa.

La migración desde el prototipo que contiene espacios debe conservar
cuentas y datos locales existentes. No se permite borrar la base ni usar
una migración destructiva como atajo.

## Fase 2: gestión e información

Propuesta, requiere alcance aprobado: edición y anulación lógica, gestión
extendida de cuentas/categorías, presupuestos, informes y CSV.

## Fase 3: resiliencia y operaciones ampliadas

Propuesta, requiere alcance aprobado: respaldo/restauración, XLSX, tickets,
reembolsos, gastos compartidos y ampliaciones de tarjeta.

## Fase 4: conectividad/IA evaluada

Solo tras decisión de producto y privacidad: backend, sincronización,
aplicación web o funciones de IA. No incluye integración bancaria
automática. La conciliación local, si se aprueba, compara registros ya
guardados/importados localmente.

Cada fase futura debe incluir reglas, migraciones, pruebas de fallos,
criterios UX y una revisión de privacidad antes de implementarse.
