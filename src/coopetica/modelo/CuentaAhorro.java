
package coopetica.modelo;
/**
*
* Cuenta de ahorro: no permite saldo negativo y gana una tasa de interés.
* @author Fabiola
*/

public class CuentaAhorro extends Cuenta {
private final double tasaInteres;
/**
* @param numero número de la cuenta
* @param cedulaAsociado cédula del dueño
* @param saldo saldo inicial (0 o más)
* @param tasaInteres tasa anual, por ejemplo 0.05 para 5 %
*/
public CuentaAhorro(String numero, String cedulaAsociado, double saldo, double tasaInteres) {
super(numero, cedulaAsociado, saldo);
if (saldo < 0 || tasaInteres < 0) {
throw new IllegalArgumentException("Saldo o tasa inválidos.");
}
this.tasaInteres = tasaInteres;
}
/** @return la tasa de interés anual */
public double getTasaInteres() { return tasaInteres; }
/**
* En ahorro no se puede retirar más de lo que hay.
*
* @param monto monto a retirar
* @return true si alcanzó el saldo
*/
@Override
public boolean retirar(double monto) {
if (monto <= 0 || monto > getSaldo()) {
return false;
}
setSaldo(getSaldo() - monto);
return true;
}
/** @return "Ahorro" */
@Override
public String getTipo() { return "Ahorro"; }
}
