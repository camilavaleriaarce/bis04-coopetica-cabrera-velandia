package coopetica.modelo;
/**
*
* Cuenta corriente: permite sobregiro hasta un límite.
* @author Fabiola
*/
public class CuentaCorriente extends Cuenta {
private final double limiteSobregiro;
/**
* @param numero número de la cuenta
* @param cedulaAsociado cédula del dueño
* @param saldo saldo inicial
* @param limiteSobregiro cuánto puede quedar en negativo, 0 o más
*/
public CuentaCorriente(String numero, String cedulaAsociado, double saldo, double
limiteSobregiro) {
super(numero, cedulaAsociado, saldo);
if (limiteSobregiro < 0 || saldo < -limiteSobregiro) {
throw new IllegalArgumentException("Saldo o límite inválidos.");
}
this.limiteSobregiro = limiteSobregiro;
}
/** @return límite de sobregiro */
public double getLimiteSobregiro() { return limiteSobregiro; }
/**
* Permite quedar en negativo hasta el límite de sobregiro.
*
* @param monto monto a retirar
* @return true si no se pasa del límite
*/
@Override
public boolean retirar(double monto) {
if (monto <= 0 || getSaldo() - monto < -limiteSobregiro) {
return false;
}
setSaldo(getSaldo() - monto);
return true;
}
/** @return "Corriente" */
@Override
public String getTipo() { return "Corriente"; }
}

