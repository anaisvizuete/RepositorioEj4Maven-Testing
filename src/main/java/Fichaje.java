import java.time.LocalDateTime;

/**
 * Representa un fichaje de entrada o salida realizado por un empleado.
 */
public class Fichaje {
    private Tipo tipo;
    private LocalDateTime fecha;

    /**
     * Crea un fichaje del tipo indicado y le asigna la fecha actual.
     * @param tipo Tipo de fichaje realizado
     */
    public Fichaje(Tipo tipo) {
        this.tipo = tipo;
        this.fecha = LocalDateTime.now();
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    /**
     * Devuelve una representación en texto del fichaje.
     * @return Cadena con el tipo y la fecha del fichaje
     */
    @Override
    public String toString() {
        return "Fichaje{" +
                "tipo=" + tipo +
                ", fecha=" + fecha +
                '}';
    }

    enum Tipo{ENTRADA, SALIDA}
}
