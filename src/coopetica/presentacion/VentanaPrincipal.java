package coopetica.presentacion;

import coopetica.logica.AsociadoServicio;
import coopetica.logica.CuentaServicio;
import coopetica.logica.PrestamoServicio;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * Menú principal. Carga los datos al abrir y los guarda al cerrar.
 *
 * @author Camila y Fabiola
 */
public class VentanaPrincipal extends JFrame {

    /** Servicio compartido por las ventanas de sucursales, asociados y aportes. */
    private final AsociadoServicio asociadoServicio = new AsociadoServicio();
    
    private final CuentaServicio cuentaServicio = new CuentaServicio(asociadoServicio);
    private final PrestamoServicio prestamoServicio = new PrestamoServicio(asociadoServicio);
    
    /** Construye la ventana y carga los datos. */
    public VentanaPrincipal() {
        setTitle("CoopeTica R.L. - Sistema de gestión");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        JButton btnSucursales = new JButton("Sucursales");
        JButton btnAsociados = new JButton("Asociados");
        JButton btnAportes = new JButton("Aportes");
        JButton btnCuentas = new JButton("Cuentas");
        JButton btnPrestamos = new JButton("Préstamos y cuotas");
        JButton btnReportes = new JButton("Reportes");
        JButton btnGuardar = new JButton("Guardar ahora");
        JButton btnSalir = new JButton("Salir");

        add(btnSucursales);
        add(btnAsociados);
        add(btnAportes);
        add(btnCuentas);
        add(btnPrestamos);
        add(btnReportes);
        add(btnGuardar);
        add(btnSalir);

        // Botones de Camila
        btnSucursales.addActionListener(e -> new VentanaSucursales(asociadoServicio).setVisible(true));
        btnAsociados.addActionListener(e -> new VentanaAsociados(asociadoServicio).setVisible(true));
        btnAportes.addActionListener(e -> new VentanaAportes(asociadoServicio).setVisible(true));

        // Botones de Fabiola
        btnCuentas.addActionListener(e -> new VentanaCuentas(cuentaServicio).setVisible(true));
        btnPrestamos.addActionListener(e -> new VentanaPrestamos(prestamoServicio).setVisible(true));
        btnReportes.addActionListener(e -> new VentanaReportes(asociadoServicio, prestamoServicio).setVisible(true));
        
        // Botones generales
        btnGuardar.addActionListener(e -> {
            if (guardarTodo()) {
                JOptionPane.showMessageDialog(this, "Datos guardados.");
            }
        });
        btnSalir.addActionListener(e -> salir());

        // Evento de cerrar con la X: guarda antes de salir
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }
        });

        try {
            asociadoServicio.cargar();   // 1. sucursales y asociados
            cuentaServicio.cargar(); // 2. cuentas de cada asociado
            prestamoServicio.cargar(); // 3. préstamos y cuotas 
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No se pudieron leer los datos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setSize(420, 300);
        setLocationRelativeTo(null);
    }

    /**
     * Guarda los datos en los archivos.
     *
     * @return true si se guardó bien
     */
    private boolean guardarTodo() {
        try {
            asociadoServicio.guardar();
            cuentaServicio.guardar();
            prestamoServicio.guardar();
            return true;
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /** Pregunta si se desea guardar y cierra el programa. */
    private void salir() {
        int opcion = JOptionPane.showConfirmDialog(this, "¿Desea guardar y salir?",
                "Salir", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION && guardarTodo()) {
            dispose();
            System.exit(0);
        }
    }
}
