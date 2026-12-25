# Intercambio de datos y API

## Fase 1

No hay API HTTP, backend, autenticación remota ni sincronización. Los datos
se guardan localmente en Room. CSV, XLSX, respaldo y restauración no forman
parte de la Fase 1.

## Fases futuras

La importación/exportación manual y los respaldos pueden evaluarse en
fases posteriores. Antes de implementarlos se definirán esquemas
versionados, formato, validación, relaciones, duplicados y recuperación.
Los IDs internos serán propios; las coincidencias de campos solo podrán
señalar posibles duplicados, no sobrescribir datos silenciosamente.

La futura API/backend y sincronización entre dispositivos requieren
decisión de producto y privacidad propias. No se incluyen conexiones a
bancos, descarga automática de transacciones ni sincronización bancaria.
