package coopetica.logica;
/**
*
* Estrategia para calcular el total a pagar de un préstamo.
* Cada clase que la implementa es una política distinta (patrón Estrategia).
* @author Fabiola
*/

public interface PoliticaInteres {
    /**
    * Calcula el total que se debe pagar (monto + intereses).
    *
    * @param monto monto prestado
    * @param plazoMeses plazo en meses
    * @return total a pagar
    */
    double calcularTotal(double monto, int plazoMeses);
    /**
    * @return nombre corto de la política, para guardarla en el archivo
    */
    String getNombre();
}
