# Solicitud para Codex: segunda revisión de la especificación

## Instrucción principal
Revisa los documentos Markdown de este proyecto como una especificación de producto y técnica. **No implementes la aplicación, no generes código y no modifiques ningún archivo.** Solo analiza y devuelve un informe.

## Archivos que debes leer
- `README.md`
- `AGENTS.md`
- Todos los archivos de `docs/`

## Contexto
Esta es una aplicación Android nativa de finanzas personales, Kotlin + Jetpack Compose + Room, offline-first. Los documentos consolidan decisiones posteriores a una primera revisión de Codex. La prioridad es detectar contradicciones internas, requisitos sin cubrir y ambigüedades que puedan causar implementaciones incompatibles.

## Reglas de revisión
1. Trata las reglas expresamente aprobadas como requisitos, no como sugerencias.
2. No cambies decisiones de producto ni conviertas propuestas pendientes en requisitos aprobados.
3. Distingue con claridad:
   - contradicción entre documentos;
   - requisito aprobado que falta en uno o más documentos;
   - ambigüedad que bloquea implementación;
   - riesgo técnico que puede resolverse durante diseño;
   - decisión de producto todavía pendiente.
4. Revisa consistencia entre alcance P0/P1/P2, reglas de negocio, modelo de datos, UX, arquitectura, plan y pruebas.
5. Verifica que la conciliación automática P1 se refiera solo a movimientos locales. La conexión automática con bancos y la sincronización de movimientos bancarios están fuera del alcance aprobado y requieren una decisión explícita de producto; no las interpretes como autorizadas por P2.
6. Presta atención especial a transferencias, ajustes, edición/anulación, saldos iniciales, cuentas/espacios inactivos, presupuestos, informes, personas, tickets divididos, gastos compartidos, tarjetas, pagos, reembolsos, importación/exportación y respaldo/restauración.
7. Comprueba que las pruebas cubran explícitamente los requisitos críticos y los casos de fallo.
8. Verifica que importación/exportación tabular se mantenga en el alcance P0 acordado, aunque aparezca en una etapa posterior del orden sugerido.
9. No propongas usar IDs de origen como detector obligatorio de duplicados: la decisión vigente es comparar campos y mostrar posibles duplicados para revisión.
10. La restauración debe validar antes de escribir, exigir una copia previa y bloquearse si no puede generarse. Si falla durante el reemplazo, la especificación exige informar e intentar recuperación, pero **no promete rollback atómico completo**.
11. Trata como decisiones aprobadas: pago de tarjeta mediante selección de cuenta de origen e importe, pagos parciales sin superar la deuda pendiente; reparto de centavos por mayores restos con desempate por identificador interno de persona ascendente; cuenta predeterminada por espacio; e intercambio CSV/TXT/XLSX obligatorio para la primera distribución P0. La matriz de operaciones por tipo de cuenta está aprobada y documentada en `docs/RISKS_AND_DECISIONS.md`; la elegibilidad de «Otra cuenta no crediticia» como origen de pago exige cuenta y espacio activos y capacidad de registrar salidas de dinero; las pruebas de tarjeta cubren elegibilidad y política de saldo, y la prueba 48 verifica la conservación de relaciones en respaldo/restauración; solo siguen pendientes los detalles técnicos de respaldo/importación expresamente indicados en la documentación.

## Formato de respuesta requerido

### A. Veredicto
Indica si la documentación está lista para iniciar implementación, lista con reservas o todavía no lista. Justifica brevemente.

### B. Hallazgos
Tabla con columnas:
- ID
- Prioridad (Bloqueante / Alta / Media / Baja)
- Tipo (contradicción / omisión / ambigüedad / riesgo / pendiente)
- Hallazgo específico
- Archivos y secciones afectados
- Consecuencia probable
- Recomendación concreta

No reportes generalidades; cada hallazgo debe citar nombres de archivos y encabezados o texto reconocible.

### C. Cobertura de pruebas
Lista los requisitos críticos que carezcan de prueba o las pruebas que no correspondan a las reglas aprobadas.

### D. Decisiones pendientes
Enumera solo decisiones realmente pendientes, separándolas de los detalles que puede resolver la implementación sin cambiar el producto.

### E. Cambios mínimos antes de implementar
Propón una lista ordenada de cambios documentales. No realices esos cambios.

### F. Confirmación de no ejecución
Confirma que no modificaste archivos ni implementaste código.

## Importante
No ejecutes tareas de implementación, no edites archivos, no crees clases ni pruebas de código. Devuelve únicamente el informe de revisión.
