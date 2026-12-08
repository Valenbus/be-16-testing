# Proyecto: Introducción a Testing Unitario en Java

> Ejercicio de **Programación III** · Tecnicatura Universitaria en Programación, UTN FRC (2026).

## Objetivo

Este proyecto tiene como objetivo introducir los conceptos básicos de
testing unitario utilizando Java y JUnit.

Se trabaja con una clase muy simple (Calculadora) para enfocarnos en
cómo testear, no en la complejidad del código.

------------------------------------------------------------------------

## Estructura del proyecto

src/ ├── main/java/ar/edu/utn/frc/tup/p3/ │ └── Calculadora.java └──
test/java/ar/edu/utn/frc/tup/p3/ └── CalculadoraTest.java

------------------------------------------------------------------------

## Clase principal: Calculadora

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

}

### ¿Qué hace esta clase?

Esta clase representa una calculadora básica con tres operaciones:

-   sumar(a, b): suma dos números
-   restar(a, b): resta dos números
-   multiplicar(a, b): multiplica dos números

------------------------------------------------------------------------

## Clase de test: CalculadoraTest

Un test unitario sigue siempre esta estructura:

1.  Arrange (Preparar)
2.  Act (Ejecutar)
3.  Assert (Verificar)

------------------------------------------------------------------------

## Ejemplo: Test de la suma

@Test void deberiaSumarCorrectamente() {

    // ARRANGE
    int a = 5;
    int b = 3;
    int esperado = 8;

    // ACT
    int obtenido = calculadora.sumar(a, b);

    // ASSERT
    assertEquals(esperado, obtenido);

}

------------------------------------------------------------------------

## Explicación

ARRANGE: Se preparan los datos de entrada y el resultado esperado.

ACT: Se ejecuta el método a testear.

ASSERT: Se compara el resultado esperado con el obtenido.

------------------------------------------------------------------------

## Desafío

A partir del ejemplo de suma, realizar:

1.  Test para restar
2.  Test para multiplicar

------------------------------------------------------------------------

## Casos sugeridos

Restar: 10 - 4 = 6

Multiplicar: 3 \* 5 = 15

------------------------------------------------------------------------

## Reglas

-   Usar assertEquals
-   Mantener estructura Arrange / Act / Assert
-   Cada método debe tener su propio test

------------------------------------------------------------------------

## Bonus

-   Probar con cero
-   Probar con negativos
-   Crear más de un test por método

------------------------------------------------------------------------

## Conclusión

Los tests permiten validar automáticamente que el código funciona
correctamente sin necesidad de revisar resultados manualmente.
