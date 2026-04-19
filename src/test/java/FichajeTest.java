import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class FichajeTest {

    Fichaje fichaje;

    @Test
    @DisplayName("Crear fichaje con tipo ENTRADA")
    public void crearFichajeTipoEntrada() {
        fichaje = new Fichaje(Fichaje.Tipo.ENTRADA);
        assertEquals(Fichaje.Tipo.ENTRADA, fichaje.getTipo());
        assertNotNull(fichaje.getFecha());
    }

    @Test
    @DisplayName("Modificar tipo de fichaje")
    public void modificarTipoFichaje() {
        fichaje = new Fichaje(Fichaje.Tipo.ENTRADA);
        fichaje.setTipo(Fichaje.Tipo.SALIDA);
        assertEquals(Fichaje.Tipo.SALIDA, fichaje.getTipo());
    }

    @Test
    @DisplayName("Modificar fecha de fichaje")
    public void modificarFechaFichaje() {
        fichaje = new Fichaje(Fichaje.Tipo.ENTRADA);
        LocalDateTime fechaPrueba = LocalDateTime.of(2025, 1, 10, 8, 30);
        fichaje.setFecha(fechaPrueba);
        assertEquals(fechaPrueba, fichaje.getFecha());
    }

    @Test
    @DisplayName("toString contiene tipo y fecha")
    public void toStringContieneDatos() {
        fichaje = new Fichaje(Fichaje.Tipo.ENTRADA);
        LocalDateTime fechaPrueba = LocalDateTime.of(2025, 1, 10, 8, 30);
        fichaje.setFecha(fechaPrueba);

        String resultado = fichaje.toString();

        assertTrue(resultado.contains("tipo=ENTRADA"));
        assertTrue(resultado.contains("fecha=2025-01-10T08:30"));
    }
}