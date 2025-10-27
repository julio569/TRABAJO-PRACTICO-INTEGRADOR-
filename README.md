# RMA - Recordatorios de Medicación Accesibles

Aplicación de escritorio desarrollada en Java Swing para mejorar la adherencia terapéutica de personas con discapacidad visual leve-moderada, adultos mayores y personas con dificultades atencionales leves. El sistema permite crear, editar, eliminar y recordar tomas de medicación mediante recordatorios sonoros y visuales de alto contraste.

## Objetivo y alcance

- **Problema:** los olvidos, barreras cognitivas y dificultades para leer aplicaciones estándar afectan la continuidad de los tratamientos.
- **Contexto de uso:** PC hogareña en la que la persona usuaria gestiona horarios, nombre del medicamento, dosis y notas de referencia.
- **Usuarios destinatarios:** personas con discapacidad visual leve-moderada, adultos mayores y usuarios con dificultades cognitivas leves.

## Arquitectura

El proyecto adopta una arquitectura en capas basada en MVC y se apoya en varios patrones de diseño.

- **Modelo:** entidades y lógica de negocio (`Reminder`, `ReminderTableModel`).
- **Vista:** interfaz Java Swing de alto contraste (`ReminderView`).
- **Controlador:** coordinación entre vista, modelo y persistencia (`ReminderController`).
- **Persistencia:** acceso a datos encapsulado mediante DAO (`ReminderDAO`, `SQLiteReminderDAO`).
- **Configuración:** `DatabaseManager` implementa Singleton para reutilizar la conexión JDBC/SQLite.
- **Patrones adicionales:**
  - **Observer:** `ReminderTableModel` notifica automáticamente a la `JTable` ante cambios.
  - **Strategy:** estrategias de alerta (`AlertStrategy`) y validación horaria (`TimeValidationStrategy`).
  - **Singleton:** `DatabaseManager` asegura una única conexión reutilizable.

## Requisitos

### Funcionales

- Alta, baja, modificación y listado de recordatorios.
- Programación de horario (HH:mm), medicamento, dosis y notas.
- Alertas locales con sonido del sistema y diálogo accesible.
- Búsqueda/filtrado por nombre del medicamento.

### No funcionales

- Interfaz de alto contraste, navegación por teclado y mensajes claros.
- Persistencia local en SQLite mediante JDBC.
- Código modular, legible y extensible.

## Ejecución

1. **Compilación:**
   ```bash
   mvn clean package
   ```
2. **Ejecución:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.rma.Main"
   ```
   La base de datos SQLite (`rma.db`) se crea automáticamente en el directorio raíz del proyecto.

## Estructura principal del código

```
src/main/java/com/rma/
├── Main.java
├── alert/
├── config/
├── controller/
├── dao/
├── model/
├── scheduler/
├── validation/
└── view/
```

## Accesibilidad y experiencia de usuario

- Paleta de alto contraste (fondos negros y texto blanco) para favorecer la lectura.
- Fuentes ampliadas y consistentes (SansSerif 16pt/18pt).
- Atajos de teclado (`Ctrl+N` para limpiar, `Ctrl+F` para buscar) y mnemónicos en botones.
- Mensajes de confirmación al eliminar y avisos informativos para evitar errores.
- Alertas sonoras combinadas con diálogos descriptivos para distintos perfiles sensoriales.

## Próximos pasos sugeridos

- Incorporar internacionalización.
- Añadir autenticación opcional para proteger datos sensibles.
- Integrar exportación/importación de recordatorios.
- Permitir estrategias de alerta personalizadas (por ejemplo, voz sintetizada).
