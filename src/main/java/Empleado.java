import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String nombre;
    public boolean estaEnEmpresa;
    private List<Fichaje> historial;

    public Empleado(String nombre) {
        if(nombre == null || nombre.isEmpty()){
            this.nombre = "Sin nombre";
        }
        else{
            this.nombre = nombre;
        }
        estaEnEmpresa = false;
        historial = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isEstaEnEmpresa() {
        return estaEnEmpresa;
    }

    public List<Fichaje> getHistorial() {
        return historial;
    }

    public boolean ficharEntrada(){
        if (estaEnEmpresa) {
            return false;
        }
        estaEnEmpresa = true;
        Fichaje f = new Fichaje(Fichaje.Tipo.ENTRADA);
        historial.add(f);
        return true;
    }

    public boolean ficharSalida(){
        if (!estaEnEmpresa) {
            return false;
        }
        estaEnEmpresa = false;
        Fichaje f = new Fichaje(Fichaje.Tipo.SALIDA);
        historial.add(f);
        return true;
    }
}
