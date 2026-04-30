import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TestEjercicios {

    private Ejercicios utils;

    @BeforeEach
    void setUp() {
        utils = new Ejercicios();
    }

    // TEST EJERCICIO 1
    @Test
    void testMultiplicar() {
        assertEquals(20, utils.multiplicar(4, 5));
        assertEquals(-15, utils.multiplicar(-3, 5));
        assertEquals(6, utils.multiplicar(-2, -3));
        assertEquals(0, utils.multiplicar(0, 10));
    }

    // TEST EJERCICIO 2
    @Test
    void testEsPositivo() {
        assertTrue(utils.esPositivo(10), "10 debería ser positivo");
        assertFalse(utils.esPositivo(-5), "-5 no es positivo");
        assertFalse(utils.esPositivo(0), "0 no se considera positivo estrictamente");
    }

    // TEST EJERCICIO 3
    @Test
    void testMediaArray() {
        int[] normalArray = {2, 4, 6, 8};

        assertEquals(5.0, utils.mediaArray(normalArray));

        int[] emptyArray = {};

        assertThrows(IllegalArgumentException.class, () -> {
            utils.mediaArray(emptyArray);
        });
    }

    // TEST EJERCICIO 4
    @Test
    void testBuscarEnLista() {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

        assertTrue(utils.buscarEnLista(numeros, 3));
        assertFalse(utils.buscarEnLista(numeros, 99));
        assertFalse(utils.buscarEnLista(null, 1));
    }

    // TEST EJERCICIO 5
    @Test
    void testInvertirCadena() {
        assertEquals("aloh", utils.invertirCadena("hola"));
        assertEquals("", utils.invertirCadena(""));
        assertEquals("A", utils.invertirCadena("A"));
        assertNull(utils.invertirCadena(null));
    }

}