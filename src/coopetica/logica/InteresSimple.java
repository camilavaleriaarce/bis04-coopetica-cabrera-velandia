package coopetica.logica;
/**
*
* Interés simple: 1 % mensual sobre el monto. total = monto * (1 + 0.01 * meses).
* @author Fabiola
*/
public class InteresSimple implements PoliticaInteres {
    private static final double TASA_MENSUAL = 0.01;
    
/**
* @param monto monto prestado
* @param plazoMeses plazo en meses
* @return monto más 1 % por cada mes
*/
    @Override
    public double calcularTotal(double monto, int plazoMeses) {
        return monto * (1 + TASA_MENSUAL * plazoMeses);

}
/** @return "SIMPLE" */
@Override
public String getNombre() { return "SIMPLE"; }
}