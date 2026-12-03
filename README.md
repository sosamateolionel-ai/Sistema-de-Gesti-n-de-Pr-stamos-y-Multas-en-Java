# Sistema de Gestión de Préstamos y Multas en Java

## Descripción

Este proyecto implementa un sistema de gestión de devoluciones de materiales bibliográficos que permite calcular multas por atrasos según el tipo de recurso prestado.

Utiliza una interfaz para establecer un comportamiento común entre libros físicos, revistas especializadas y tesis doctorales. Cada tipo de material aplica sus propias reglas de cálculo de multas.

El sistema también registra el historial de devoluciones y acumula el importe total de las multas generadas durante la sesión.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea un controlador de vencimientos.
2. Procesa la devolución de un libro físico con 4 días de atraso.
3. Procesa la devolución de una revista especializada con 10 días de atraso.
4. Procesa la devolución de una tesis doctoral con 7 días de atraso.
5. Procesa la devolución de otro libro sin días de atraso.
6. Registra cada devolución en el historial.
7. Acumula las multas correspondientes.
8. Muestra el total recaudado durante la sesión.

## Clases e interfaz principales

### `Prestable`

Interfaz que define el contrato común para todos los materiales que pueden prestarse.

Establece tres métodos:
- `calcularMultaDemora(int diasAtraso)`: calcula la multa según los días de atraso.
- `getTitulo()`: devuelve el título del material.
- `getTipoRecurso()`: identifica el tipo de recurso prestado.

### `LibroPrestamo`

Representa un libro físico.

Características:
- Tiene una multa diaria configurable.
- Otorga un día de gracia.
- No cobra multas cuando el atraso es de un día o menos.
- A partir del segundo día, aplica la multa diaria correspondiente.

### `RevistaPrestamo`

Representa una revista especializada.

Características:
- Tiene una multa diaria configurable.
- Establece un límite máximo de multa.
- Calcula el importe según los días de atraso.
- Nunca supera el tope máximo establecido.

### `TesisPrestamo`

Representa una tesis doctoral.

Características:
- Tiene una multa diaria base.
- Aplica la tarifa normal durante los primeros cinco días.
- A partir del sexto día, aplica un recargo multiplicador de 1.5 sobre la tarifa diaria.

### `ControlVencimientos`

Administra el procesamiento de devoluciones.

Sus responsabilidades incluyen:
- Calcular las multas mediante la interfaz `Prestable`.
- Normalizar los días de atraso negativos a cero.
- Acumular el importe total de las multas.
- Registrar cada devolución en un historial.
- Mostrar los datos de cada operación.
- Proporcionar una lista de historial no modificable externamente.

### `SistemaGestionPrestamos`

Contiene el método `main`, que crea los materiales, procesa las devoluciones y muestra el total acumulado.

## Resultados esperados

El programa procesa cuatro devoluciones:

| Material | Días de atraso | Cálculo | Multa |
|---|---:|---|---:|
| Libro: Arquitectura de Sistemas Distribuidos | 4 | 3 días facturables × $500 | $1.500 |
| Revista: IEEE Software - Vol. 42 | 10 | 10 × $250, limitado a $2.000 | $2.000 |
| Tesis: Modelado de Redes Neuronales en Edge Computing | 7 | (5 × $800) + (2 × $1.200) | $6.400 |
| Libro: Patrones de Diseño en Java | 0 | Sin atraso | $0 |

**Total de multas recaudadas: $9.900,00.**

## Conceptos de programación aplicados

- **Interfaces:** utilización de `Prestable` para definir un contrato común.
- **Polimorfismo:** diferentes materiales responden al mismo método de cálculo de multas con reglas propias.
- **Encapsulamiento:** atributos privados y métodos públicos para consultar información.
- **Sobrescritura:** implementación de los métodos de la interfaz mediante `@Override`.
- **Colecciones:** utilización de `ArrayList` y `List` para almacenar el historial.
- **Validaciones:** control de materiales nulos y normalización de días negativos.
- **Acumuladores:** cálculo del total de multas mediante una variable de instancia.
- **Restricción de modificaciones:** utilización de `Collections.unmodifiableList()` para proteger el historial.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Bibliotecas: `java.util.ArrayList`, `java.util.Collections` y `java.util.List`.

## Ejecución del proyecto

<img width="1024" height="185" alt="image" src="https://github.com/user-attachments/assets/b55d8543-0394-4b47-8c18-ab5c903b3e6f" />

## Estructura del proyecto

```text
SistemaGestionPrestamos/
└── src/
    └── SistemaGestionPrestamos.java
```

El archivo contiene la interfaz, las clases que representan los materiales, el controlador de vencimientos y la clase principal.

## Objetivo del ejercicio

Aplicar interfaces y polimorfismo en Java mediante un sistema de gestión de préstamos bibliotecarios que permita calcular multas con diferentes reglas según el tipo de material, registrar devoluciones y administrar los importes acumulados.
