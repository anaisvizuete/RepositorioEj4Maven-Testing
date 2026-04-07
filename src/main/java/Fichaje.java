import java.time.LocalDateTime;

public class Fichaje {
    private Tipo tipo;
    private LocalDateTime fecha;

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

    @Override
    public String toString() {
        return "Fichaje{" +
                "tipo=" + tipo +
                ", fecha=" + fecha +
                '}';
    }

    enum Tipo{ENTRADA, SALIDA}
}
