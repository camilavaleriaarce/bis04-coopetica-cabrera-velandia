package coopetica.modelo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

/**
*
* Préstamo de un asociado. Al crearlo genera sus cuotas automáticamente.
* Las cuotas viven dentro del préstamo (composición).
* @author Fabiola
*/

public class Prestamo {
/** Estado de un préstamo activo.
*/
    public static final String ACTIVO =
        "ACTIVO";
/** Estado de un préstamo totalmente pagado.
*/
    public static final String PAGADO =
        "PAGADO";
/** Estado de un préstamo anulado.
*/
    public static final String ANULADO =
        "ANULADO";
    private final String id;
    private final Asociado asociado;
    private final double monto;
    private final int plazoMeses;
    private final LocalDate fechaSolicitud;
    private String estado;
    private final ArrayList<Cuota> cuotas = new ArrayList<>();
    
/**
* Crea un préstamo nuevo y genera una cuota por mes.
*
* @param id identificador del préstamo
* @param asociado dueño del préstamo
* @param monto monto prestado, mayor que cero
* @param plazoMeses cantidad de meses, mayor que cero
* @param fechaSolicitud fecha en que se pidió
* @param totalAPagar monto más intereses, ya calculado por la política de interés
*/
    
    public Prestamo(String id, Asociado asociado, double monto, int plazoMeses, LocalDate fechaSolicitud, double totalAPagar) {
        this(id, asociado, monto, plazoMeses, fechaSolicitud, ACTIVO);
        double montoCuota = totalAPagar / plazoMeses;
        for (int i = 1; i <= plazoMeses; i++) {
            cuotas.add(new Cuota(i, montoCuota, fechaSolicitud.plusMonths(i), false));
    }
}
    
/**
* Constructor para reconstruir un préstamo leído del archivo (sin generar cuotas).
*
* @param id identificador
* @param asociado dueño
* @param monto monto prestado
* @param plazoMeses plazo
* @param fechaSolicitud fecha de solicitud
* @param estado ACTIVO, PAGADO o ANULADO
*/
    
    public Prestamo(String id, Asociado asociado, double monto, int plazoMeses, LocalDate fechaSolicitud, String estado) {
    if (monto <= 0 || plazoMeses <= 0 || asociado == null) {
        throw new IllegalArgumentException("Monto y plazo deben ser mayores que cero.");
}
    
    this.id = id;
    this.asociado = asociado;
    this.monto = monto;
    this.plazoMeses = plazoMeses;
    this.fechaSolicitud = fechaSolicitud;
    this.estado = estado;
    } 

/**
*
* Agrega una cuota leída del archivo. Solo la usa el gestor de archivos.
* @param cuota cuota a agregar
*/
    
    public void agregarCuotaLeida(Cuota cuota) { cuotas.add(cuota); }
    /** @return identificador */
    public String getId() { return id; }
    /** @return dueño del préstamo */
    public Asociado getAsociado() { return asociado; }
    /** @return monto prestado */
    public double getMonto() { return monto; }
    /** @return plazo en meses */
    public int getPlazoMeses() { return plazoMeses; }
    /** @return fecha de solicitud */
    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    /** @return estado actual */
    public String getEstado() { return estado; }
    /** @return true si el estado es ACTIVO */
    public boolean estaActivo() { return ACTIVO.equals(estado); }
    /** @return copia de la lista de cuotas */
    public ArrayList<Cuota> getCuotas() { return new ArrayList<>(cuotas); }

/**
* Marca como pagada la cuota con ese número. Recorre la lista con un Iterator.
* Si ya no quedan cuotas pendientes, el préstamo pasa a PAGADO.
*
* @param numeroCuota número de la cuota
* @return true si encontró una cuota pendiente con ese número
*/

    public boolean pagarCuota(int numeroCuota) {
        boolean encontrada = false;
        Iterator<Cuota> it = cuotas.iterator();
        while (it.hasNext()) {
            Cuota c = it.next();
            if (c.getNumero() == numeroCuota && !c.isPagada()) {
            c.marcarPagada();
            encontrada = true;
        }
    }
    if (encontrada && cuotasPendientes() == 0) {
        estado = PAGADO;
    }
    return encontrada;
}
    
/**
*
* Cuenta las cuotas que faltan por pagar (recorrido for-each).
* @return cantidad de cuotas pendientes
*/
    
    public int cuotasPendientes() {
        int pendientes = 0;
        for (Cuota c : cuotas) {
            if (!c.isPagada()) {
                pendientes++;
            }
        }
        return pendientes;
}
    
/**
* Anula el préstamo. Por composición, sus cuotas se eliminan con él.
*/
    
    public void anular() {
        estado = ANULADO;
        cuotas.clear();
}
    
/** @return id, dueño, monto, plazo y estado */
    
    @Override
    public String toString() {
        return "Préstamo " + id + "-" + asociado.getNombre() + " - " + monto + " a " + plazoMeses + " meses - " + estado;
}
}
