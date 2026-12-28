# Sistema de Gestión Hotelera y Facturación (Java POO)

Aplicación en **Java** desarrollada bajo el paradigma de **Programación Orientada a Objetos** (ESPOL — Grupo #2, Paralelo 5, PAO II 2025–2026) para administrar clientes, habitaciones, reservas con validación de fechas y emisión de facturas.

## Funcionalidades principales

- Gestión de clientes y habitaciones (`Estandar` y `Suite`).
- Registro y control de estados de habitaciones y reservas (disponible, mantenimiento, confirmada, pendiente, cancelada, finalizada).
- Validación de reglas de negocio mediante excepciones personalizadas:
  - Fecha de entrada menor que fecha de salida.
  - Detección de solapamiento entre reservas de una misma habitación.
  - Validación de datos del cliente.
- Consulta de habitaciones disponibles entre fechas.
- Ordenamiento de las reservas de un cliente por fecha de entrada.
- Emisión de facturas con montos formateados a 2 decimales y manejo de errores con `try/catch` en el flujo principal.

## Conceptos de POO aplicados

- Encapsulamiento y modularización en paquetes.
- Herencia (`Habitacion` → `HabitacionEstandar`, `HabitacionSuite`).
- Enumeraciones para tipos y estados (`TipoHabitacion`, `EstadoHabitacion`, `EstadoReserva`).
- Excepciones personalizadas verificadas para validaciones de dominio.

## Estructura del proyecto

```text
PROYECTO_POO_G2/
├── build.xml
├── manifest.mf
├── nbproject/
└── src/
    ├── clases/
    │   ├── Cliente.java
    │   ├── EstadoHabitacion.java
    │   ├── EstadoReserva.java
    │   ├── Factura.java
    │   ├── Habitacion.java
    │   ├── HabitacionEstandar.java
    │   ├── HabitacionSuite.java
    │   ├── Hotel.java
    │   ├── Reserva.java
    │   └── TipoHabitacion.java
    ├── excepciones/
    │   ├── ClienteNoValidoException.java
    │   ├── FechasInvalidasException.java
    │   └── HabitacionNoDisponibleException.java
    └── proyecto_poo_g2/
        └── PROYECTO_POO_G2.java
```

## Cómo ejecutarlo

### Opción 1: NetBeans / Apache Ant

1. Abre la carpeta `PROYECTO_POO_G2/` como proyecto existente en NetBeans.
2. Ejecuta **Clean and Build** y luego **Run** (clase principal: `proyecto_poo_g2.PROYECTO_POO_G2`).

### Opción 2: Línea de comandos (`javac` / `java`)

```bash
cd PROYECTO_POO_G2
mkdir -p build/classes
javac -d build/classes src/excepciones/*.java src/clases/*.java src/proyecto_poo_g2/*.java
java -cp build/classes proyecto_poo_g2.PROYECTO_POO_G2
```

## Autores

Proyecto académico desarrollado por el Grupo #2 (Paralelo 5, ESPOL) — liderado por José Santiago Checa Coello.
