package coopetica.logica;
/**
*
* Interés de promoción: un recargo fijo del 5 % sin importar el plazo.
* @author Fabiola
*/
public class InteresPromocion implements PoliticaInteres {
    /**
    * @param monto monto prestado
    * @param plazoMeses plazo en meses (no afecta el resultado)
    * @return monto más 5 %
    */
    @Override
    public double calcularTotal(double monto, int plazoMeses) {
        return monto * 1.05;
}
    /** @return "PROMOCION" */
    @Override
    public String getNombre() { return "PROMOCION"; }
}
