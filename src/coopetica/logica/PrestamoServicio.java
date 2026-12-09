package coopetica.logica;
import coopetica.modelo.Asociado;
import coopetica.modelo.Prestamo;
import java.time.LocalDate;
import java.util.ArrayList;
import coopetica.datos.GestorArchivos;
import java.io.IOException;

/**
*
* Reglas de negocio de préstamos y cuotas.
* @author Fabiola
*/

public class PrestamoServicio {
    private final AsociadoServicio asociadoServicio;
    private ArrayList<Prestamo> prestamos = new ArrayList<>();
    private PoliticaInteres politica = new InteresSimple();
    
/**
* @param asociadoServicio servicio de asociados, para buscar al dueño del préstamo
*/

    public PrestamoServicio(AsociadoServicio asociadoServicio) {
        this.asociadoServicio = asociadoServicio;
    }
    
/**
*
* Cambia la política de interés (aquí se ve el patrón Estrategia).
* @param politica nueva política, por ejemplo new InteresPromocion()
*/

    public void setPolitica(PoliticaInteres politica) {
        this.politica = politica;
}

/**
*
* Carga los préstamos desde los archivos (llamar después de cargar asociados).
* @throws IOException si un archivo está dañado
*/

    public void cargar() throws IOException {
        prestamos = GestorArchivos.getInstancia().cargarPrestamos(asociadoServicio.getAsociados());
    }
/**
*
* Guarda préstamos y cuotas.
* @throws IOException si falla la escritura
*/

    public void guardar() throws IOException {
        GestorArchivos.getInstancia().guardarPrestamos(prestamos);
    }   
/**
*
* Indica si el asociado ya tiene un préstamo activo (multiplicidad 0..1 activo).
* @param a asociado
* @return true si tiene uno activo
*/
    public boolean tienePrestamoActivo(Asociado a) {
        for (Prestamo p : prestamos) {
            if (p.getAsociado().equals(a) && p.estaActivo()) {
                return true;
            }
        }
        return false;
}
    
/**
* Solicita un préstamo nuevo y genera sus cuotas.
*
* @param cedula cédula del asociado
* @param montoTexto monto escrito por la persona usuaria
* @param plazoTexto plazo en meses escrito por la persona usuaria
* @return "OK" o el mensaje de error
*/
    
    public String solicitar(String cedula, String montoTexto, String plazoTexto) {
        Asociado a = asociadoServicio.buscarPorCedula(cedula);
        if (a == null) {
            return "No existe un asociado con esa cédula.";
        }
        
        if (tienePrestamoActivo(a)) {
            return "El asociado ya tiene un préstamo activo.";
        }
        
        double monto;
        int plazo;
        try {
            monto = Double.parseDouble(montoTexto.trim());
            plazo = Integer.parseInt(plazoTexto.trim());
        } catch (NumberFormatException e) {
            return "Monto y plazo deben ser números.";
        }
        if (monto <= 0 || plazo <= 0) {
            return "Monto y plazo deben ser mayores que cero.";
        }
        String id = "P" + (prestamos.size() + 1);
        double total = politica.calcularTotal(monto, plazo); // polimorfismo
        prestamos.add(new Prestamo(id, a, monto, plazo, LocalDate.now(), total));
        return "OK";
}
    
/**
*
* Busca un préstamo por su identificador.
* @param id identificador, por ejemplo "P1"
* @return el préstamo o null
*/
    
    public Prestamo buscar(String id) {
        for (Prestamo p : prestamos) {
            if (p.getId().equalsIgnoreCase(id.trim())) {
                return p;
            }
        }
        return null;
}
    
/**
* @return lista de préstamos con estado ACTIVO
*/

    public ArrayList<Prestamo> listarActivos() {
        ArrayList<Prestamo> activos = new ArrayList<>();
        for (Prestamo p : prestamos) {
            if (p.estaActivo()) {
                activos.add(p);
            }
        }
        return activos;
    }
}
