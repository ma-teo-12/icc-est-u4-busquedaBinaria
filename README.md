# Búsqueda Binaria de Personas por Edad

Este es un proyecto en Java desarrollado como parte de la asignatura de Estructura de Datos. El programa permite al usuario registrar un listado de personas con su respectivo nombre y edad, para posteriormente ordenarlas y realizar una búsqueda binaria interactiva mostrando cada uno de los pasos en consola.

**Estudiante:** Mateo Gallegos.
**INGENIERIA EN CIENCIAS DE LA COMPUTACION**

## Características Principales

**Registro de Personas:** Permite ingresar una cantidad dinámica de personas. El programa valida que la edad ingresada no sea un valor negativo.
**Ordenamiento:** Implementa el algoritmo de **Ordenamiento Burbuja (Bubble Sort)** para organizar el arreglo de personas de menor a mayor según su edad, un requisito indispensable antes de poder realizar una búsqueda binaria.
**Búsqueda Binaria Paso a Paso:** Al buscar la edad de una persona, el programa imprime en consola un "rastreo" (trace) del estado del subarreglo actual, mostrando los índices `bajo`, `alto`, el punto `centro`, y la decisión que toma el algoritmo (ir a la `DERECHA`, ir a la `IZQUIERDA` o si ha sido `ENCONTRADO`).

## Estructura del Código

El proyecto está compuesto por tres clases principales dentro de la carpeta `src`:

- `Persona.java`: Es el modelo de datos. Contiene los atributos privados `nombre` y `edad`, su constructor, y los métodos *getters* para acceder a la información.
- `Busqueda.java`: Es la clase que centraliza la lógica de los algoritmos.
  - `ordenarPorEdad(Persona[] personas)`: Ordena el arreglo de personas.
  - `ejecutarBinaria(Persona[] arreglo, int objetivo)`: Ejecuta la búsqueda binaria, imprimiendo el rastreo iteración por iteración.
  - `imprimirSubarreglo(...)`: Método auxiliar para visualizar los elementos de la partición actual durante la búsqueda.
- `App.java`: Es la clase principal (punto de entrada) que maneja la interacción con el usuario a través de la consola mediante la clase `Scanner`.

## Cómo utilizar el programa

1. Compila los archivos `.java` ubicados en la carpeta `src`.
2. Ejecuta la clase principal `App`.
3. El programa te pedirá que ingreses la cantidad de personas que deseas registrar.
4. A continuación, ingresa el **Nombre** y la **Edad** para cada una de las personas.
5. Una vez registrados todos los datos, el programa te preguntará qué **Edad** deseas buscar.
6. Observa la consola para ver el proceso de cómo el algoritmo divide el arreglo a la mitad iterativamente hasta dar con el resultado.

### Ejemplo de Salida (Consola)

```text
Ingrese cantidad de Personas del listado: 3
Ingrese Persona:
    Nombre: Ana
    Edad: 25
... (Ingreso de las demás personas)

Edad de la persona a buscar: 25

20 | 25 | 30
bajo=0      alto=2      centro=1      valorCentro=25--> ENCONTRADO

La persona con la edad 25 es Ana
```

## Notas Adicionales
* En caso de que existan múltiples personas con la misma edad, el algoritmo de búsqueda binaria devolverá a una de ellas.