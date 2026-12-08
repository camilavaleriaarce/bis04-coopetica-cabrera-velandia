package coopetica.modelo;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Representa a un asociado de la cooperativa CoopeTica R.L.
 * Cada asociado pertenece a una sucursal y tiene un saldo de aportes.
 * Se identifica por su cédula.
 *
 * @author Camila
 */
public class Asociado {

    /** Cédula del asociado. Lo identifica y no cambia. */
    private final String cedula;

    /** Número de asociado asignado por la cooperativa. */
    private final String numeroAsociado;

    /** Nombre completo del asociado. */
    private String nombre;

    /** Sucursal a la que pertenece el asociado. */
    private final Sucursal sucursal;

    /** Dinero que el asociado ha aportado a la cooperativa. */
    private double saldoAportes;
    private final ArrayList<Cuenta> cuentas = new ArrayList<>();
    

    /**
     * Crea un asociado nuevo.
     *
     * @param cedula cédula del asociado, sin comas
     * @param numeroAsociado número de asociado, sin comas
     * @param nombre nombre completo, sin comas
     * @param sucursal sucursal a la que pertenece; no puede ser null
     * @param saldoAportes saldo inicial de aportes; no puede ser negativo
     * @throws IllegalArgumentException si algún dato es inválido
     */
    public Asociado(String cedula, String numeroAsociado, String nombre,
                     Sucursal sucursal, double saldoAportes) {
        if (textoInvalido(cedula) || textoInvalido(numeroAsociado) || textoInvalido(nombre)) {
            throw new IllegalArgumentException("Cédula, número y nombre son obligatorios y sin comas.");
        }
        if (sucursal == null) {
            throw new IllegalArgumentException("El asociado debe pertenecer a una sucursal.");
        }
        if (saldoAportes < 0) {
            throw new IllegalArgumentException("El saldo de aportes no puede ser negativo.");
        }
        this.cedula = cedula.trim();
        this.numeroAsociado = numeroAsociado.trim();
        this.nombre = nombre.trim();
        this.sucursal = sucursal;
        this.saldoAportes = saldoAportes;
    }

    /**
     * Revisa si un texto está vacío o tiene comas.
     *
     * @param texto el texto que se revisa
     * @return true si el texto es null, está en blanco o tiene comas
     */
    private static boolean textoInvalido(String texto) {
        return texto == null || texto.isBlank() || texto.contains(",");
    }

    /**
     * Devuelve la cédula del asociado.
     *
     * @return la cédula
     */
    public String getCedula() {
        return cedula;
    }

    /**
     * Devuelve el número de asociado.
     *
     * @return el número de asociado
     */
    public String getNumeroAsociado() {
        return numeroAsociado;
    }

    /**
     * Devuelve el nombre del asociado.
     *
     * @return el nombre completo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la sucursal a la que pertenece el asociado.
     *
     * @return la sucursal del asociado
     */
    public Sucursal getSucursal() {
        return sucursal;
    }

    /**
     * Devuelve el saldo de aportes del asociado.
     *
     * @return el saldo de aportes
     */
    public double getSaldoAportes() {
        return saldoAportes;
    }

    /**
     * Devuelve una copia de la lista de cuentas, para que nadie la modifique desde afuera.
     *
     * @return copia de las cuentas del asociado
     */
    public ArrayList<Cuenta> getCuentas() {
        return new ArrayList<>(cuentas);
    }

    /**
     * Agrega una cuenta al asociado (agregación: la cuenta existe aparte).
     *
     * @param cuenta cuenta que se le abre al asociado
     */
    public void agregarCuenta(Cuenta cuenta) {
        if (cuenta != null && !cuentas.contains(cuenta)) {
            cuentas.add(cuenta);
        }
    }

    /**
     * Cambia el nombre del asociado.
     *
     * @param nombre el nuevo nombre, sin comas
     * @throws IllegalArgumentException si el nombre está vacío o tiene comas
     */
    public void setNombre(String nombre) {
        if (textoInvalido(nombre)) {
            throw new IllegalArgumentException("Nombre inválido.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Suma un aporte al saldo del asociado.
     *
     * @param monto el monto que se deposita; debe ser mayor que cero
     * @throws IllegalArgumentException si el monto es cero o negativo
     */
    public void depositarAporte(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
        saldoAportes = saldoAportes + monto;
    }

    /**
     * Resta un monto del saldo de aportes, solo si alcanza el saldo.
     *
     * @param monto el monto que se retira; debe ser mayor que cero
     * @return true si se pudo retirar, false si el saldo no alcanza
     * @throws IllegalArgumentException si el monto es cero o negativo
     */
    public boolean retirarAporte(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
        if (monto > saldoAportes) {
            return false;
        }
        saldoAportes = saldoAportes - monto;
        return true;
    }

    /**
     * Devuelve el asociado como texto, con su cédula, nombre, número,
     * sucursal y saldo de aportes.
     *
     * @return el texto que representa al asociado
     */
    @Override
    public String toString() {
        return cedula + " - " + nombre + " (" + numeroAsociado + ") - "
                + sucursal.getNombre() + " - Aportes: " + saldoAportes;
    }

    /**
     * Compara este asociado con otro objeto. Dos asociados son iguales
     * si tienen la misma cédula.
     *
     * @param otro el objeto con el que se compara
     * @return true si el otro objeto es un asociado con la misma cédula
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Asociado)) {
            return false;
        }
        Asociado otroAsociado = (Asociado) otro;
        return cedula.equals(otroAsociado.cedula);
    }

    /**
     * Calcula el código hash a partir de la cédula,
     * para que sea coherente con equals.
     *
     * @return el código hash del asociado
     */
    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }
}
