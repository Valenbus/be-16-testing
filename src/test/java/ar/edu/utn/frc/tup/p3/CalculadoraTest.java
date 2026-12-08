package ar.edu.utn.frc.tup.p3;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeAll
    static void beforeAll() {
        System.out.println("======================================================");
        System.out.println("INICIO GENERAL DE LA CLASE DE TEST");
        System.out.println("======================================================");
        System.out.println("BeforeAll:");
        System.out.println("- Este bloque se ejecuta UNA sola vez.");
        System.out.println("- Ocurre antes de que empiece cualquier test.");
        System.out.println("- Se usa para preparar algo general para toda la clase.");
        System.out.println("======================================================\n");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("------------------------------------------------------");
        System.out.println("ANTES DE UN TEST");
        System.out.println("------------------------------------------------------");
        System.out.println("BeforeEach:");
        System.out.println("- Este bloque se ejecuta antes de cada test.");
        System.out.println("- Su objetivo es dejar el entorno listo.");
        System.out.println("- En este caso, creamos una nueva Calculadora.");
        calculadora = new Calculadora();
        System.out.println("- Objeto creado: " + calculadora);
        System.out.println();
    }

    @Test
    @DisplayName("Probar suma de 5 + 3")
    void deberiaSumarDosNumerosCorrectamente() {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("INICIO DEL TEST: deberiaSumarDosNumerosCorrectamente");
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println();

        System.out.println("PASO 1 - ARRANGE (PREPARAR)");
        System.out.println("En esta etapa se preparan los datos que vamos a usar.");
        int a = 5;
        int b = 3;
        int esperado = 8;

        System.out.println("- Valor a enviar como primer parámetro: " + a);
        System.out.println("- Valor a enviar como segundo parámetro: " + b);
        System.out.println("- Resultado que esperamos obtener: " + esperado);
        System.out.println();

        System.out.println("PASO 2 - ACT (EJECUTAR)");
        System.out.println("Ahora llamamos al método real que queremos probar.");
        int obtenido = calculadora.sumar(a, b);

        System.out.println("- Se ejecutó: calculadora.sumar(" + a + ", " + b + ")");
        System.out.println("- Resultado obtenido por el método: " + obtenido);
        System.out.println();

        System.out.println("PASO 3 - ASSERT (VERIFICAR)");
        System.out.println("Ahora comparamos lo esperado contra lo obtenido.");
        System.out.println("- Esperado: " + esperado);
        System.out.println("- Obtenido: " + obtenido);
        System.out.println("- JUnit va a verificar si ambos valores son iguales.");
        System.out.println("- Si coinciden, el test pasa.");
        System.out.println("- Si no coinciden, el test falla.");
        System.out.println();

        assertEquals(esperado, obtenido,
                "Error: la suma no devolvió el valor esperado.");

        System.out.println("RESULTADO DEL ASSERT:");
        System.out.println("- El assertEquals no lanzó error.");
        System.out.println("- Eso significa que la validación fue correcta.");
        System.out.println("- El test pasó exitosamente.");
        System.out.println();

        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
        System.out.println("FIN DEL TEST: deberiaSumarDosNumerosCorrectamente");
        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
        System.out.println();
    }

    @AfterEach
    void afterEach() {
        System.out.println("AfterEach:");
        System.out.println("- Este bloque se ejecuta después de cada test.");
        System.out.println("- Se usa para limpiar el entorno.");
        System.out.println("- En este ejemplo, anulamos la referencia del objeto.");
        calculadora = null;
        System.out.println("- Calculadora luego de limpiar: " + calculadora);
        System.out.println("------------------------------------------------------\n");
    }

    @Test
    @DisplayName("Probar resta de 10 - 4")
    void deberiaRestarDosNumerosCorrectamente() {
        System.out.println("INICIO DEL TEST: deberiaRestarDosNumerosCorrectamente");

        System.out.println("PASO 1 - ARRANGE");
        int a = 10;
        int b = 4;
        int esperado = 6;

        System.out.println("PASO 2 - ACT");
        int obtenido = calculadora.restar(a, b);  // ← cambia el método

        System.out.println("PASO 3 - ASSERT");
        assertEquals(esperado, obtenido,
                "Error: la resta no devolvió el valor esperado.");
    }

    @Test
    @DisplayName("Probar multiplicación de 3 * 5")
    void deberiaMultiplicarDosNumerosCorrectamente() {
        System.out.println("INICIO DEL TEST: deberiaMultiplicarDosNumerosCorrectamente");

        System.out.println("PASO 1 - ARRANGE");
        int a = 3;
        int b = 5;
        int esperado = 15;

        System.out.println("PASO 2 - ACT");
        int obtenido = calculadora.multiplicar(a, b);  // ← cambia el método

        System.out.println("PASO 3 - ASSERT");
        assertEquals(esperado, obtenido,
                "Error: la multiplicación no devolvió el valor esperado.");
    }

    @Test
    @DisplayName("Probar resta con cero: 5 - 0")
    void deberiaRestarConCero() {

        int a = 5;
        int b = 0;
        int esperado = 5;

        int obtenido = calculadora.restar(a, b);

        assertEquals(esperado, obtenido,
                "Error: la resta con cero no devolvió el valor esperado.");

    }
    @Test
    @DisplayName("Probar multiplicación por cero: 9 * 0")
    void deberiaMultiplicarPorCero() {

        int a = 9;
        int b = 0;
        int esperado = 0;

        int obtenido = calculadora.multiplicar(a, b);

        assertEquals(esperado, obtenido,
                "Error: la multiplicación por cero no devolvió el valor esperado.");

    }

    @Test
    @DisplayName("Probar multiplicación con negativos: -4 * 3")
    void deberiaMultiplicarConNegativos() {

        int a = -4;
        int b = 3;
        int esperado = -12;

        int obtenido = calculadora.multiplicar(a, b);

        assertEquals(esperado, obtenido,
                "Error: la multiplicación con negativos no devolvió el valor esperado.");
      
    }
    @AfterAll
    static void afterAll() {
        System.out.println("======================================================");
        System.out.println("FIN GENERAL DE LA CLASE DE TEST");
        System.out.println("======================================================");
        System.out.println("AfterAll:");
        System.out.println("- Este bloque se ejecuta UNA sola vez al final.");
        System.out.println("- Sirve para cerrar recursos generales.");
        System.out.println("======================================================");
    }
}
