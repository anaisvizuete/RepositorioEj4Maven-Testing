import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un empleado de la empresa y su historial de fichajes.
 */
public class Empleado {
    private String nombre;
    public boolean estaEnEmpresa;
    private List<Fichaje> historial;

    /**
     * Crea un empleado con el nombre indicado.
     * Si el nombre es null o vacío, se pone "Sin nombre".
     * @param nombre Nombre del empleado
     */
    public Empleado(String nombre) {
        if(nombre == null || nombre == ""){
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

    /**
     * Registra un fichaje de entrada del empleado.
     * Si el empleado ya estaba dentro de la empresa, no se añade y se retorna false.
     * @return true si la entrada se registra correctamente, false en caso contrario
     */
    public boolean ficharEntrada(){
        if(estaEnEmpresa) return false;
        estaEnEmpresa = true;
        Fichaje f = new Fichaje(Fichaje.Tipo.ENTRADA);
        historial.add(f);
        return true;
    }

    /**
     * Registra un fichaje de salida del empleado.
     * Si el empleado no estaba dentro de la empresa, no se añade y se retorna false.
     * @return true si la salida se registra correctamente, false en caso contrario
     */
    public boolean ficharSalida(){
        if(!estaEnEmpresa) return false;
        estaEnEmpresa = false;
        Fichaje f = new Fichaje(Fichaje.Tipo.SALIDA);
        historial.add(f);
        return true;
    }
}
