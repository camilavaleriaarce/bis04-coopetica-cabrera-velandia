
package coopetica.modelo;
import java.util.Objects;
/**
*
* Cuenta genérica de un asociado. Es abstracta: no existe una "cuenta" a secas,
* solo cuentas de ahorro o corrientes.
* @author Fabiola
*/
public abstract class Cuenta {
private final String numero;
private final String cedulaAsociado;
private double saldo;
/**
* Constructor que usan las clases hijas mediante super(...).
*
* @param numero número de la cuenta
* @param cedulaAsociado cédula del dueño
* @param saldo saldo inicial
*/
protected Cuenta(String numero, String cedulaAsociado, double saldo) {
    if (numero == null || numero.isBlank() || numero.contains(",")
|| cedulaAsociado == null || cedulaAsociado.isBlank()) {
    throw new IllegalArgumentException("Datos de cuenta inválidos.");
}
this.numero = numero.trim();
this.cedulaAsociado = cedulaAsociado.trim();
this.saldo = saldo;
}
/** @return número de la cuenta */
public String getNumero() { return numero; }
/** @return cédula del dueño */
public String getCedulaAsociado() { return cedulaAsociado; }
/** @return saldo actual */
public double getSaldo() { return saldo; }
    /**
     * Solo las hijas pueden cambiar el saldo directamente.
     *
     * @param saldo saldo nuevo
     */
    protected void setSaldo(double saldo) { this.saldo = saldo; }

    /**
     * Deposita dinero en la cuenta.
     *
     * @param monto monto mayor que cero
     * @throws IllegalArgumentException si el monto es cero o negativo
     */
    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
        saldo = saldo + monto;
    }
    
/**
*
* Retira dinero. Cada tipo de cuenta tiene su propia regla (polimorfismo).
* @param monto monto a retirar
* @return true si se pudo retirar
*/
public abstract boolean retirar(double monto);
    /**
     * @return "Ahorro" o "Corriente", según la clase hija
     */
    public abstract String getTipo();

    /** @return tipo, número, dueño y saldo */
    @Override
    public String toString() {
        return getTipo() + " " + numero + " - asociado " + cedulaAsociado + " - saldo " + saldo;
    }
    

/**
*
* Dos cuentas son la misma si tienen el mismo número.
* @param otro objeto a comparar
* @return true si tienen el mismo número
*/
@Override
public boolean equals(Object otro) {
    if (this == otro) {
        return true;
}
    if (!(otro instanceof Cuenta)) {
        return false;
}
        return numero.equals(((Cuenta) otro).numero);
}
/** @return hash a partir del número */
@Override
public int hashCode() {
        return Objects.hash(numero);
}
}

