package coopetica.logica;
import coopetica.modelo.Asociado;
import coopetica.modelo.Cuenta;
import coopetica.modelo.CuentaAhorro;
import coopetica.modelo.CuentaCorriente;
import coopetica.datos.GestorArchivos;
import java.io.IOException;

/**
*
* Reglas de negocio de las cuentas de ahorro y corrientes.
* @author Fabiola
*/

    public class CuentaServicio {
        private final AsociadoServicio asociadoServicio;
        private int consecutivo = 1;
/**
* @param asociadoServicio servicio de asociados, para encontrar al dueño
*/

    public CuentaServicio(AsociadoServicio asociadoServicio) {
        this.asociadoServicio = asociadoServicio;
}

/**
* Abre una cuenta nueva.
*
* @param cedula cédula del dueño
* @param esAhorro true para ahorro, false para corriente
* @return "OK: número de cuenta" o el mensaje de error
*/

    public String abrirCuenta(String cedula, boolean esAhorro) {
        Asociado a = asociadoServicio.buscarPorCedula(cedula);
        if (a == null) {
            return "No existe un asociado con esa cédula.";
        }
        
        String numero = "C" + consecutivo++;
        Cuenta nueva = esAhorro? new CuentaAhorro(numero, a.getCedula(), 0, 0.03): new CuentaCorriente(numero, a.getCedula(), 0, 50000);
        a.agregarCuenta(nueva);
        return "OK: " + numero;
    }

/**
*
* Busca una cuenta por número entre todos los asociados.
* @param numero número de cuenta
* @return la cuenta o null
*/
    
    public Cuenta buscarCuenta(String numero) {
        for (Asociado a : asociadoServicio.getAsociados()) {
            for (Cuenta c : a.getCuentas()) {
                if (c.getNumero().equalsIgnoreCase(numero.trim())) {
                    return c;
                }
            }
        }
        return null;
}  

/**
* Deposita o retira en una cuenta.
*
* @param numero número de cuenta
* @param montoTexto monto escrito en la ventana
* @param esDeposito true para depositar, false para retirar
* @return "OK" o el mensaje de error
*/
    public String mover(String numero, String montoTexto, boolean esDeposito) {
        Cuenta c = buscarCuenta(numero);
        if (c == null) {
            return "No existe esa cuenta.";
        }
        double monto;
        try {
            monto = Double.parseDouble(montoTexto.trim());
        } catch (NumberFormatException e) {
            return "El monto debe ser un número.";
        }
        if (monto <= 0) {
            return "El monto debe ser mayor que cero.";
        }
        if (esDeposito) {
            c.depositar(monto);
            return "OK";
        }
        // Polimorfismo: la misma llamada retirar() se comporta distinto en ahorro y corriente
        return c.retirar(monto) ? "OK" : "Fondos insuficientes para este tipo de cuenta.";
    }
   
/**
*
* Carga las cuentas y se las asigna a cada asociado.
* @throws IOException si el archivo está dañado
*/

    public void cargar() throws IOException {
        GestorArchivos.getInstancia().cargarCuentas(asociadoServicio.getAsociados());
        for (Asociado a : asociadoServicio.getAsociados()) {
            consecutivo += a.getCuentas().size();
        }
    }
    
/**
*
* Guarda todas las cuentas.
* @throws IOException si falla la escritura
*/
    public void guardar() throws IOException {
        GestorArchivos.getInstancia().guardarCuentas(asociadoServicio.getAsociados());
    }  
}
