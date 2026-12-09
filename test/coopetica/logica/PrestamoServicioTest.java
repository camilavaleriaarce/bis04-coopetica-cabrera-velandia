package coopetica.logica;

import coopetica.modelo.Prestamo;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas de préstamos, cuotas y política de interés.
 *
 * @author Fabiola
 */
public class PrestamoServicioTest {

    private AsociadoServicio asociados;
    private PrestamoServicio prestamos;

    @Before
    public void prepararDatos() {
        asociados = new AsociadoServicio();
        asociados.registrarSucursal("S01", "Central");
        asociados.registrarAsociado("111", "A-1", "Ana", asociados.getSucursales().get(0), "0");
        prestamos = new PrestamoServicio(asociados);
    }

    @Test
    public void generaUnaCuotaPorMes() {
        prestamos.solicitar("111", "120000", "12");
        assertEquals(12, prestamos.buscar("P1").getCuotas().size());
    }

    @Test
    public void soloUnPrestamoActivo() {
        prestamos.solicitar("111", "1000", "2");
        String r = prestamos.solicitar("111", "500", "1");
        assertEquals("El asociado ya tiene un préstamo activo.", r);
    }

    @Test
    public void pagarTodasLasCuotasCierraElPrestamo() {
        prestamos.solicitar("111", "1000", "2");
        Prestamo p = prestamos.buscar("P1");
        p.pagarCuota(1);
        p.pagarCuota(2);
        assertEquals(Prestamo.PAGADO, p.getEstado());
    }

    @Test
    public void lasDosPoliticasDanTotalesDistintos() {
        assertEquals(1120.0, new InteresSimple().calcularTotal(1000, 12), 0.001);
        assertEquals(1050.0, new InteresPromocion().calcularTotal(1000, 12), 0.001);
    }
}
