package coopetica.modelo;
import java.time.LocalDate;
/**
*
* Cuota mensual de un préstamo. Solo existe dentro de su préstamo (composición).
* @author Fabiola
*/

public class Cuota {
    private final int numero;
    private final double monto;
    private final LocalDate fechaVencimiento;
    private boolean pagada;
/**
* @param numero número de cuota (1, 2, 3...)
* @param monto monto de la cuota
* @param fechaVencimiento fecha en que vence
* @param pagada si ya está pagada
*/
    
    public Cuota(int numero, double monto, LocalDate fechaVencimiento, boolean pagada) {
        this.numero = numero;
        this.monto = monto;
        this.fechaVencimiento = fechaVencimiento;
        this.pagada = pagada;
    }
/** @return número de la cuota */
    public int getNumero() { return numero; }
/** @return monto de la cuota */
    public double getMonto() { return monto; }
/** @return fecha de vencimiento */
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
/** @return true si ya se pagó */
    public boolean isPagada() { return pagada; }
/** Marca la cuota como pagada.
*/
    public void marcarPagada() { this.pagada = true; }
/** @return número, monto, vencimiento y estado */
    
    @Override
    public String toString() {
        return "Cuota " + numero + " - " + String.format("%.2f",monto) + "- vence" + fechaVencimiento + (pagada ? " - PAGADA" : " - pendiente");

}
}