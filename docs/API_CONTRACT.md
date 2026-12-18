# Contrato de intercambio y respaldo

No hay API HTTP en P0; API remota es P2.

## CSV/TXT

Un archivo por entidad seleccionada dentro de ZIP; incluir
`manifest.txt` con versión de formato, versión de esquema, fecha/hora,
entidades, filtros y archivos. UTF-8, separador `;`, encabezados
obligatorios, fecha `YYYY-MM-DD`, importe decimal con punto y sin
símbolo monetario/separador de miles. TXT es delimitado con formato
documentado.

## XLSX

Un libro por exportación, una hoja por entidad; no requiere manifest
según decisión actual.

## Entidades

Cuentas/espacios necesarios, movimientos y estados, transferencias
relacionadas, categorías/subcategorías, presupuestos,
personas/asignaciones, tickets/partidas, gastos
compartidos/deudas/liquidaciones, detalles de tarjetas/pagos y
reembolsos. La exportación filtrada debe declarar o incluir dependencias
necesarias para no romper relaciones.

## Importación

Validar estructura/versiones/dependencias antes de escribir. Mostrar
válidos, inválidos, candidatos duplicados y referencias sin resolver.
Usuario puede importar válidos o cancelar todo; cada candidato duplicado
puede omitirse o importarse como nuevo. No sobrescribir existentes. IDs
internos son propios; no depender de IDs de origen para deduplicación.
Transferencias indivisibles. Rechazar versiones futuras incompatibles
antes de modificar datos. Crear informe descargable por intento con
archivos, contadores, dependencias, errores y resultado, incluso si no
se importa nada. Si falla la generación/guardado, informar claramente,
no indicar que la descarga tuvo éxito y permitir reintentar mientras el
resultado siga disponible; si no puede recuperarse, explicarlo sin
inventar un resultado.

## Respaldo completo

Distinto de exportación tabular. Incluye versión de formato/esquema.
Permitir sin cifrar o cifrado con contraseña. Validar
estructura/integridad/compatibilidad antes de escribir. Contraseña
incorrecta, corrupción, versión futura o falta de copia previa bloquean
restauración. Crear respaldo previo obligatorio. Si falla a mitad,
informar e intentar recuperación; no garantizar rollback atómico total.
No descartar entidades/campos desconocidos silenciosamente. La restauración
debe conservar los registros y relaciones entre cuentas/espacios,
transferencias, tickets/partidas, compras/pagos de tarjeta y reembolsos;
verificarlo mediante una prueba de ida y vuelta del respaldo. Contraseña
olvidada no se recupera.
