package coopetica.datos;
import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import coopetica.modelo.Cuenta;
import coopetica.modelo.CuentaAhorro;
import coopetica.modelo.CuentaCorriente;
import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.time.LocalDate;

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

    // ===================== SUCURSALES (Camila) =====================

    /**
     * Guarda todas las sucursales. Formato de cada línea: codigo,nombre
     *
     * @param sucursales lista a guardar
     * @throws IOException si falla la escritura
     */
    public void guardarSucursales(ArrayList<Sucursal> sucursales) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archSucursales))) {
            for (Sucursal s : sucursales) {
                bw.write(s.getCodigo() + "," + s.getNombre());
                bw.newLine();
            }
        }
    }

    /**
     * Lee las sucursales del archivo.
     *
     * @return lista de sucursales leídas
     * @throws IOException si falla la lectura o una línea está mal
     */
    public ArrayList<Sucursal> cargarSucursales() throws IOException {
        ArrayList<Sucursal> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archSucursales))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] d = linea.split(",");
                if (d.length != 2) {
                    throw new IOException("Línea inválida en sucursales.txt: " + linea);
                }
                lista.add(new Sucursal(d[0], d[1]));
            }
        }
        return lista;
    }

    // ===================== ASOCIADOS (Camila) =====================

    /**
     * Guarda los asociados. Formato: cedula,numeroAsociado,nombre,codigoSucursal,saldoAportes
     *
     * @param asociados lista a guardar
     * @throws IOException si falla la escritura
     */
    public void guardarAsociados(ArrayList<Asociado> asociados) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archAsociados))) {
            for (Asociado a : asociados) {
                bw.write(a.getCedula() + "," + a.getNumeroAsociado() + "," + a.getNombre() + ","
                        + a.getSucursal().getCodigo() + "," + a.getSaldoAportes());
                bw.newLine();
            }
        }
    }

    /**
     * Lee los asociados y los conecta con su sucursal.
     *
     * @param sucursales sucursales ya cargadas, para buscar la de cada asociado
     * @return lista de asociados
     * @throws IOException si una línea está mal o la sucursal no existe
     */
    public ArrayList<Asociado> cargarAsociados(ArrayList<Sucursal> sucursales) throws IOException {
        ArrayList<Asociado> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archAsociados))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] d = linea.split(",");
                try {
                    Sucursal suc = buscarSucursal(sucursales, d[3]);
                    double saldo = Double.parseDouble(d[4]);
                    lista.add(new Asociado(d[0], d[1], d[2], suc, saldo));
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    throw new IOException("Línea inválida en asociados.txt: " + linea, e);
                }
            }
        }
        return lista;
    }

    /**
     * Busca la sucursal con ese código dentro de la lista.
     *
     * @param sucursales lista donde se busca
     * @param codigo código de la sucursal
     * @return la sucursal encontrada
     * @throws IOException si no existe una sucursal con ese código
     */
    private Sucursal buscarSucursal(ArrayList<Sucursal> sucursales, String codigo) throws IOException {
        for (Sucursal s : sucursales) {
            if (s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        throw new IOException("No existe la sucursal " + codigo);
    }

    
    // ===================== CUENTAS (Fabiola) =====================
/**
*
* Guarda las cuentas de todos los asociados.
* Formato: tipo(A o C),numero,cedula,saldo,extra (tasa o límite)
* @param asociados asociados con sus cuentas
* @throws IOException si falla la escritura
*/

    public void guardarCuentas(ArrayList<Asociado> asociados) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archCuentas))) {
           for (Asociado a : asociados) {
            for (Cuenta c : a.getCuentas()) {
                String linea;
                if (c instanceof CuentaAhorro) {
                    linea = "A," + c.getNumero() + "," + c.getCedulaAsociado() + ","
                            +c.getSaldo() + "," + ((CuentaAhorro) c).getTasaInteres();
                }else{
                    linea = "C," + c.getNumero() + "," + c.getCedulaAsociado() + ","
                            + c.getSaldo() + "," + ((CuentaCorriente) c).getLimiteSobregiro();
                }
                bw.write(linea);
                bw.newLine();
            }
        }
    }
} 
            
/**
*
* Lee las cuentas y se las agrega a su asociado.
* @param asociados asociados ya cargados
* @throws IOException si una línea está mal
*/
    
    public void cargarCuentas(ArrayList<Asociado> asociados) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(archCuentas))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] d = linea.split(",");
                try {
                    double saldo = Double.parseDouble(d[3]);
                    double extra = Double.parseDouble(d[4]);
                    Cuenta c;
                    if (d[0].equals("A")) {
                        c = new CuentaAhorro(d[1], d[2], saldo, extra);
                    } else {
                        c = new CuentaCorriente(d[1], d[2], saldo, extra);
                    }
                    for (Asociado a : asociados) {
                        if (a.getCedula().equals(d[2])) {
                            a.agregarCuenta(c);
                        }
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    throw new IOException("Línea inválida en cuentas.txt: " + linea, e);
                }
            }
        }
    }
    
    // ===================== PRÉSTAMOS Y CUOTAS (Fabiola) =====================
/**
*
* Guarda préstamos y sus cuotas en dos archivos.
* prestamos.txt: id,cedula,monto,plazo,fechaSolicitud,estado
* cuotas.txt: idPrestamo,numero,monto,fechaVencimiento,pagada
* @param prestamos lista de préstamos
* @throws IOException si falla la escritura
*/
    
    public void guardarPrestamos(ArrayList<Prestamo> prestamos) throws IOException {
        try (BufferedWriter bwP = new BufferedWriter(new FileWriter(archPrestamos));
             BufferedWriter bwC = new BufferedWriter(new FileWriter(archCuotas))) {
            for (Prestamo p : prestamos) {
                bwP.write(p.getId() + "," + p.getAsociado().getCedula() + "," + p.getMonto() + ","
                        + p.getPlazoMeses() + "," + p.getFechaSolicitud() + "," + p.getEstado());
                bwP.newLine();
                for (Cuota c : p.getCuotas()) {
                    bwC.write(p.getId() + "," + c.getNumero() + "," + c.getMonto() + "," 
                            + c.getFechaVencimiento() + "," + c.isPagada());
                    bwC.newLine();
                }
            }
        }
    }     


/**
* Lee préstamos y cuotas, y conecta cada cuota con su préstamo.
* @param asociados asociados ya cargados
* @return lista de préstamos
* @throws IOException si una línea está mal
*/

    public ArrayList<Prestamo> cargarPrestamos(ArrayList<Asociado> asociados) throws IOException {
        ArrayList<Prestamo> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archPrestamos))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
            }
                
            String[] d = linea.split(",");
            try{
                Asociado dueno = null;
                for (Asociado a : asociados) {
                    if (a.getCedula().equals(d[1])) {
                        dueno = a;
                    }
                }   
                lista.add(new Prestamo(d[0], dueno, Double.parseDouble(d[2]),
                    Integer.parseInt(d[3]), LocalDate.parse(d[4]), d[5]));
            } catch (RuntimeException e) {
                throw new IOException("Línea inválida en prestamos.txt: " + linea, e);
            }
        }
    }
        try (BufferedReader br = new BufferedReader(new FileReader(archCuotas))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            if (linea.isBlank()) {
                continue;
            }
            String[] d = linea.split(",");
            try{
                Cuota c = new Cuota(Integer.parseInt(d[1]), Double.parseDouble(d[2]),
                    LocalDate.parse(d[3]), Boolean.parseBoolean(d[4]));
                for (Prestamo p : lista) {
                    if (p.getId().equals(d[0])) {
                        p.agregarCuotaLeida(c);
                    }
                }
            } catch (RuntimeException e) {
                throw new IOException("Línea inválida en cuotas.txt: " + linea, e);
            }
        }
    }
    return lista;
    }
}
        
