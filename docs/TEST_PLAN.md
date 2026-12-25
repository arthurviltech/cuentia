# Plan de pruebas de la Fase 1

## Cuentas y tipos

1. Crear `CASH`, `BANK` y `CREDIT_CARD`; conservar ID, nombre, tipo y
   apertura al cerrar/reabrir la base.
2. Saldo inicial de efectivo/banco ausente se interpreta como MXN $0;
   aceptar saldo inicial negativo.
3. Deuda inicial de tarjeta ausente se interpreta como $0; aceptar cero y
   rechazar importes negativos.
4. La UI y los cálculos separan deuda de tarjeta del total de dinero.

## Ingresos y gastos

5. En una base nueva, sembrar una sola vez cada categoría inicial de
   ingreso y gasto de `BUSINESS_RULES.md`, con tipo e icono esperados;
   reiniciar, actualizar o migrar no duplica ni reactiva categorías
   editadas/desactivadas.
6. Ingreso positivo suma al saldo de efectivo/banco; rechazo de ingreso en
   tarjeta.
7. Gasto positivo resta del saldo de efectivo/banco; permitir que el
   resultado sea negativo.
8. Gasto en tarjeta aumenta deuda pendiente y aparece una sola vez como
   gasto.
9. Rechazar importes cero, negativos, formato inválido y desbordamiento sin
   escrituras parciales.
10. Rechazar categoría inactiva o de tipo incompatible; preservar su
   referencia al actualizar nombre/icono.
11. Rechazar fecha previa a apertura o fecha inválida.
12. Verificar que Fase 1 no expone edición ni anulación de movimientos
    guardados.

## Transferencias y pagos de tarjeta

13. Transferencia efectivo→banco y banco→efectivo debita origen y acredita
    destino exactamente una vez, sin ser ingreso/gasto.
14. Transferencia de efectivo/banco a tarjeta reduce origen y deuda de
    tarjeta; no crea un segundo gasto.
15. Rechazar tarjeta como origen, transferencia entre tarjetas y origen
    igual a destino.
16. Rechazar pago superior a deuda pendiente y pago cuando la deuda es
    cero; permitir pagos parciales.
17. Verificar atomicidad: si inserción/validación falla, los saldos
    derivados de ambos extremos permanecen sin cambio.
18. Transferencia saliente puede dejar saldo de efectivo/banco negativo.
19. Verificar apertura inicial + todos los movimientos y transferencias
    con resultados exactos y desbordamiento intermedio detectado.

## Migraciones y UX

20. Migrar desde la base existente con espacios: preservar cuentas,
    categorías y datos relacionados; no depender de `spaceId` en el nuevo
    modelo.
21. Validar estados vacíos, acciones/iconos accesibles, contraste de
    paleta, total sin deuda y presentación de deuda separada; confirmar que
    no se muestran importes ficticios.
