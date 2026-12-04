package coopetica.datos;
import java.io.File;
import java.io.IOException;
/**
 * Único punto del sistema que lee y escribe los archivos de texto.
 * Aplica el patrón Singleton: solo existe un objeto GestorArchivos en todo el programa.
 *
 * @author Camila (sucursales y asociados) y Fabiola (cuentas, préstamos y cuotas)
 */
public class GestorArchivos {
    private static GestorArchivos instancia;
    private final File carpeta;
     private final File archSucursales;
    private final File archAsociados;
    private final File archCuentas;
    private final File archPrestamos;
    private final File archCuotas;
    /** Constructor privado: nadie puede hacer "new GestorArchivos()" desde afuera. */
    private GestorArchivos() {
        carpeta = new File("datos");
        archSucursales = new File(carpeta, "sucursales.txt");
        archAsociados = new File(carpeta, "asociados.txt");
        archCuentas = new File(carpeta, "cuentas.txt");
        archPrestamos = new File(carpeta, "prestamos.txt");
        archCuotas = new File(carpeta, "cuotas.txt");
    }
    /**
     * Devuelve la única instancia del gestor. La crea la primera vez.
     *
     * @return la instancia única
     */
    public static GestorArchivos getInstancia() {
        if (instancia == null) {
            instancia = new GestorArchivos();
        }
        return instancia;
    }
    /**
     * Verifica con la clase File que existan la carpeta y los archivos de datos.
     * Si no existen, los crea vacíos. Se llama al arrancar el programa.
     *
     * @throws IOException si no se pueden crear
     */
    public void prepararArchivos() throws IOException {
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        File[] archivos = {archSucursales, archAsociados, archCuentas, archPrestamos, archCuotas};
        for (File f : archivos) {
            if (!f.exists()) {
                f.createNewFile();
            }
        }
    }
}
