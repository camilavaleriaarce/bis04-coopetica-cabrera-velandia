package coopetica.logica;
import coopetica.datos.GestorArchivos;
import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.io.IOException;
import java.util.ArrayList;
/**
 * Reglas de negocio de sucursales, asociados y aportes.
 * Las ventanas llaman a esta clase; esta clase llama al GestorArchivos.
 *
 * @author Camila
 */
public class AsociadoServicio {
    /** Sucursales registradas en el sistema. */
    private ArrayList<Sucursal> sucursales = new ArrayList<>();
    /** Asociados registrados en el sistema. */
    private ArrayList<Asociado> asociados = new ArrayList<>();

    /** Crea el servicio con las listas vacías. Para traer los datos guardados se llama a cargar(). */
    public AsociadoServicio() {
    }
    /**
     * Carga sucursales y asociados desde los archivos.
     *
     * @throws IOException si algún archivo está dañado
     */
    public void cargar() throws IOException {
        GestorArchivos g = GestorArchivos.getInstancia();
        g.prepararArchivos();
        sucursales = g.cargarSucursales();
        asociados = g.cargarAsociados(sucursales);
    }
    /**
     * Guarda sucursales y asociados en sus archivos.
     *
     * @throws IOException si falla la escritura
     */
    public void guardar() throws IOException {
        GestorArchivos g = GestorArchivos.getInstancia();
        g.guardarSucursales(sucursales);
        g.guardarAsociados(asociados);
    }
    /**
     * Registra una sucursal nueva.
     *
     * @param codigo código de la sucursal
     * @param nombre nombre de la sucursal
     * @return "OK" o un mensaje de error para mostrar en la ventana
     */
    public String registrarSucursal(String codigo, String nombre) {
        try {
            Sucursal nueva = new Sucursal(codigo, nombre);
            if (sucursales.contains(nueva)) {   // contains usa equals (mismo código)
                return "Ya existe una sucursal con ese código.";
            }
            sucursales.add(nueva);
            return "OK";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }
    /**
     * Registra un asociado validando que la cédula no se repita.
     *
     * @param cedula cédula
     * @param numero número de asociado
     * @param nombre nombre
     * @param sucursal sucursal elegida en el combo
     * @param saldoTexto saldo inicial escrito por la persona usuaria
     * @return "OK" o el mensaje de error
     */
    public String registrarAsociado(String cedula, String numero, String nombre,
                                    Sucursal sucursal, String saldoTexto) {
        double saldo;
        try {
            saldo = Double.parseDouble(saldoTexto.trim());
        } catch (NumberFormatException e) {
            return "El saldo debe ser un número.";
        }
        if (Double.isNaN(saldo) || Double.isInfinite(saldo)) {
            return "El saldo debe ser un número.";
        }
        try {
            Asociado nuevo = new Asociado(cedula, numero, nombre, sucursal, saldo);
            if (asociados.contains(nuevo)) {    // equals compara por cédula
                return "Ya existe un asociado con esa cédula.";
            }
            asociados.add(nuevo);
            return "OK";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }
    /**
     * Busca un asociado por su cédula.
     *
     * @param cedula cédula a buscar
     * @return el asociado, o null si no existe
     */
    public Asociado buscarPorCedula(String cedula) {
        for (Asociado a : asociados) {
            if (a.getCedula().equals(cedula.trim())) {
                return a;
            }
   }
        return null;
    }
    /**
     * Deposita o retira aportes.
     *
     * @param cedula cédula del asociado
     * @param montoTexto monto escrito en la ventana
     * @param esDeposito true para depositar, false para retirar
     * @return "OK" o el mensaje de error
     */
    public String moverAporte(String cedula, String montoTexto, boolean esDeposito) {
        Asociado a = buscarPorCedula(cedula);
        if (a == null) {
            return "No existe un asociado con esa cédula.";
        }
        double monto;
        try {
            monto = Double.parseDouble(montoTexto.trim());
        } catch (NumberFormatException e) {
            return "El monto debe ser un número.";
        }
        if (Double.isNaN(monto) || Double.isInfinite(monto)) {
            return "El monto debe ser un número.";
        }
        try {
            if (esDeposito) {
                a.depositarAporte(monto);
            } else if (!a.retirarAporte(monto)) {
                return "El retiro dejaría el saldo en negativo.";
            }
            return "OK";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }
    /**
     * Devuelve las sucursales registradas.
     *
     * @return copia de la lista de sucursales
     */
    public ArrayList<Sucursal> getSucursales() { return new ArrayList<>(sucursales); }
    /**
     * Devuelve los asociados registrados.
     *
     * @return la lista de asociados (la usan los otros servicios)
     */
    public ArrayList<Asociado> getAsociados() { return asociados; }
}
