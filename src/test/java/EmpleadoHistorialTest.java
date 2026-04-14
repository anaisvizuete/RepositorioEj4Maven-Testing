import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmpleadoHistorialTest {
    Empleado empleado;

    @Test
    @DisplayName("1. Historial vacío al crear")
    public void testHistorialVacio(){
        empleado = new Empleado("Anaïs");
        assertEquals(0, empleado.getHistorial().size());
    }

    @Test
    @DisplayName("2. Un fichaje tras entrada")
    public void testUnFichajeEntrada(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        assertEquals(1, empleado.getHistorial().size());
    }

    @Test
    @DisplayName("3. Dos fichajes entrada+salida")
    public void testDosFichajes(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        empleado.ficharSalida();
        assertEquals(2, empleado.getHistorial().size());
    }

    @Test
    @DisplayName("4. Primer fichaje es ENTRADA")
    public void testTipoEntrada(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        assertEquals(Fichaje.Tipo.ENTRADA, empleado.getHistorial().get(0).getTipo());
    }

    @Test
    @DisplayName("5. Segundo fichaje es SALIDA")
    public void testTipoSalida(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        empleado.ficharSalida();
        assertEquals(Fichaje.Tipo.SALIDA, empleado.getHistorial().get(1).getTipo());
    }

    @Test
    @DisplayName("6. Fichaje incorrecto no añade")
    public void testFichajeIncorrecto(){
        empleado = new Empleado("Ana");
        int inicial = empleado.getHistorial().size();
        empleado.ficharSalida();  // Incorrecto
        assertEquals(inicial, empleado.getHistorial().size());
    }
}