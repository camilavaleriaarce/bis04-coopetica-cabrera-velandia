package coopetica.modelo;

import java.util.Objects;

/**
 * Representa una sucursal de la cooperativa CoopeTica R.L.
 * Cada sucursal se identifica por un código único que no cambia.
 *
 * @author Camila
 */
public class Sucursal {

    /** Código único de la sucursal. No cambia después de crearla. */
    private final String codigo;

    /** Nombre de la sucursal. */
    private String nombre;

    /**
     * Crea una sucursal nueva.
     *
     * @param codigo código único de la sucursal, sin comas
     * @param nombre nombre de la sucursal, sin comas
     * @throws IllegalArgumentException si el código o el nombre están vacíos o tienen comas
     */
    public Sucursal(String codigo, String nombre) {
        if (codigo == null || codigo.isBlank() || codigo.contains(",")
                || nombre == null || nombre.isBlank() || nombre.contains(",")) {
            throw new IllegalArgumentException("El código y el nombre son obligatorios y no pueden llevar comas.");
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
    }

    /**
     * Devuelve el código de la sucursal.
     *
     * @return el código de la sucursal
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Devuelve el nombre de la sucursal.
     *
     * @return el nombre de la sucursal
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la sucursal.
     *
     * @param nombre el nuevo nombre, sin comas
     * @throws IllegalArgumentException si el nombre está vacío o tiene comas
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank() || nombre.contains(",")) {
            throw new IllegalArgumentException("Nombre inválido.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Devuelve la sucursal como texto, con el formato "codigo - nombre".
     *
     * @return el texto que representa a la sucursal
     */
    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }

    /**
     * Compara esta sucursal con otro objeto. Dos sucursales son iguales
     * si tienen el mismo código.
     *
     * @param otro el objeto con el que se compara
     * @return true si el otro objeto es una sucursal con el mismo código
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Sucursal)) {
            return false;
        }
        Sucursal otra = (Sucursal) otro;
        return codigo.equals(otra.codigo);
    }

    /**
     * Calcula el código hash a partir del código de la sucursal,
     * para que sea coherente con equals.
     *
     * @return el código hash de la sucursal
     */
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
