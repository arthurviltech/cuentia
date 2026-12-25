# Arquitectura

## Stack y capas

Android nativo, Kotlin, Jetpack Compose, Room. Capas: - Presentación:
pantallas, navegación, estado y validación visual. - Dominio: casos de
uso y reglas financieras puras. - Datos: Room, DAOs, repositorios,
migraciones, archivos de intercambio y respaldo.

Room es la fuente de verdad local; informes y presupuestos se calculan
desde el estado válido actual.

Las consultas de saldo que combinan movimientos y transferencias usan una
transacción de lectura Room para observar una sola instantánea. Las
operaciones que validan saldo y luego escriben mantienen sus lecturas dentro
de la misma transacción de escritura.

## Atomicidad requerida

Transacciones para operaciones relacionadas. La transferencia se guarda
como una fila con dos referencias de cuenta, y un cálculo común deriva su
efecto junto al historial de movimientos sin duplicarla en informes de
ingresos/gastos. Mantener atomicidad para la creación y reservar futuras
ediciones/anulaciones relacionadas para sus respectivos incrementos.
Aplicar también transacciones para edición/anulación de tickets y partidas,
pago de tarjeta y actualización de ambos saldos,
ajuste directo y su auditoría en la misma operación,
edición de movimientos, reembolsos con validación de compra,
liquidaciones/compensaciones y cambios relacionados de deuda.

Restauración: validar antes, copia previa obligatoria y recuperación de
mejor esfuerzo si falla el reemplazo. No prometer rollback completo.

## Integridad

IDs internos estables, migraciones Room explícitas y probadas,
formato/esquema de respaldo versionado. Dinero como `Long` en unidades
menores. Cálculos centrales compartidos por saldos, presupuestos e
informes. El catálogo global de categorías se valida en dominio; las
validaciones que leen el estado de una categoría y su subcategoría se
ejecutan dentro de una transacción de repositorio. Los consumidores
futuros validan estado y tipo junto con la escritura de sus referencias.
No logs con información financiera sensible.

## Seguridad

P0 depende principalmente de la seguridad del dispositivo; no incluye
PIN/biometría propios ni cifrado específico de la base local. El
respaldo cifrado con contraseña es independiente. Advertir sobre
respaldo sin cifrar.

## Futuro

Backend y API en P3; desacoplar dominio de Java/Spring Boot o C#/ASP.NET
Core, aún no decidido.
