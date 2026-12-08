package coopetica.logica;

import coopetica.modelo.Sucursal;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas de las reglas de asociados y aportes.
 *
 * @author Camila
 */
public class AsociadoServicioTest {

    private AsociadoServicio servicio;
    private Sucursal sucursal;

    /** Antes de cada prueba crea una sucursal y un asociado con 1000 de aportes. */
    @Before
    public void prepararDatos() {
        servicio = new AsociadoServicio();          // sin cargar archivos: lista vacía
        servicio.registrarSucursal("S01", "Central");
        sucursal = servicio.getSucursales().get(0);
        servicio.registrarAsociado("111", "A-1", "Ana", sucursal, "1000");
    }

    /** No se puede registrar dos veces la misma cédula. */
    @Test
    public void noPermiteCedulaRepetida() {
        String r = servicio.registrarAsociado("111", "A-2", "Otra", sucursal, "0");
        assertEquals("Ya existe un asociado con esa cédula.", r);
        assertEquals(1, servicio.getAsociados().size());
    }

    /** Un depósito negativo se rechaza y el saldo no cambia. */
    @Test
    public void rechazaDepositoNegativo() {
        String r = servicio.moverAporte("111", "-50", true);
        assertNotEquals("OK", r);
        assertEquals(1000, servicio.buscarPorCedula("111").getSaldoAportes(), 0.001);
    }

    /** No se puede retirar más de lo que hay. */
    @Test
    public void retiroNoDejaSaldoNegativo() {
        String r = servicio.moverAporte("111", "5000", false);
        assertEquals("El retiro dejaría el saldo en negativo.", r);
    }
}
