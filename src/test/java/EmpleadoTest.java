import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {

    Empleado empleado;

    @Test
    @DisplayName("Crear un empleado con un nombre válido")
    public void ingreso_nombreValido(){
        empleado = new Empleado("Anaïs");
        assertEquals("Anaïs", empleado.getNombre());
    }

    @Test
    @DisplayName("Crear un empleado con un nombre vacío")
    public void ingreso_nombreVacio(){
        empleado = new Empleado("");
        assertEquals("Sin nombre", empleado.getNombre());
    }

    @Test
    @DisplayName("Crear un empleado con un nombre null")
    public void ingreso_nombreNull(){
        empleado = new Empleado(null);
        assertEquals("Sin nombre", empleado.getNombre());
    }

    @Test
    @DisplayName("Fichaje de entrada correcto cuando el empleado viene de fuera")
    public void fichaje_entradaCorrecto(){
        empleado = new Empleado("Anaïs");
        boolean resultado = empleado.ficharEntrada();
        assertTrue(resultado);
        assertTrue(empleado.isEstaEnEmpresa());
        assertEquals(1, empleado.getHistorial().size());
    }

    @Test @DisplayName("No permitir fichaje entrada dos veces seguidas")
    public void noFichajeEntradaDoble(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        assertFalse(empleado.ficharEntrada());
    }

    @Test @DisplayName("Fichaje de salida correcto cuando el empleado está en la empresa ")
    public void fichaje_salidaCorrecto(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        boolean resultado = empleado.ficharSalida();
        assertTrue(resultado);
    }

    @Test @DisplayName("No permitir el fichaje de salida dos veces seguidas")
    public void noFichajeSalidaDoble(){
        empleado = new Empleado("Anaïs");
        empleado.ficharEntrada();
        empleado.ficharSalida();
        assertFalse(empleado.ficharSalida());
    }

    @Test @DisplayName("Comprobar que el boolean que indica si el empleado está dentro o fuera de la empresa cambia correctamente")
    public void booleanEstadoCorrecto(){
        empleado = new Empleado("Anaïs");
        assertFalse(empleado.isEstaEnEmpresa());
        empleado.ficharEntrada();
        assertTrue(empleado.isEstaEnEmpresa());
        empleado.ficharSalida();
        assertFalse(empleado.isEstaEnEmpresa());
    }


}
