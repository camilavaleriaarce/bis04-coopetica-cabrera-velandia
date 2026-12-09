package coopetica.presentacion;
import coopetica.logica.AsociadoServicio;
import coopetica.logica.GeneradorReportes;
import coopetica.logica.PrestamoServicio;
import java.awt.BorderLayout;
import java.io.File;
import java.io.IOException;
import javax.swing.*;

/**
*
* Muestra los dos reportes y permite guardarlos con JFileChooser.
* @author Fabiola
*/

public class VentanaReportes extends JFrame {
    private final AsociadoServicio asociados;
    private final PrestamoServicio prestamos;
    private final GeneradorReportes generador = new GeneradorReportes();
    private final JTextArea area = new JTextArea(18, 50);
    
    /**
    * @param asociados servicio de asociados
    * @param prestamos servicio de préstamos
    */
    
    public VentanaReportes(AsociadoServicio asociados, PrestamoServicio prestamos) {
        this.asociados = asociados;
        this.prestamos = prestamos;
        setTitle("Reportes");
        setLayout(new BorderLayout());
        
        JButton btnR1 = new JButton("Asociados por sucursal");
        JButton btnR2 = new JButton("Préstamos activos");
        JButton btnGuardar = new JButton("Guardar en archivo...");
        JPanel botones = new JPanel();
        botones.add(btnR1); botones.add(btnR2); botones.add(btnGuardar);
        
        area.setEditable(false);
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        
        btnR1.addActionListener(e -> area.setText(
                generador.asociadosPorSucursal(asociados.getSucursales(),
    asociados.getAsociados())));
        btnR2.addActionListener(e ->
area.setText(generador.prestamosActivos(prestamos.listarActivos())));
        btnGuardar.addActionListener(e -> guardar());
        
        pack();
        setLocationRelativeTo(null);
    }
    
    private void guardar() {
        if (area.getText().isBlank()) {
            JOptionPane.showMessageDialog(this,"Primero genere un reporte.");
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setSelectedFile(new File("reporte.txt"));
        int opcion = selector.showSaveDialog(this);
        if (opcion == JFileChooser.APPROVE_OPTION) {
            File destino = selector.getSelectedFile();
            try {
                generador.guardar(destino, area.getText());
                JOptionPane.showMessageDialog(this, "Reporte guardado en " + 
destino.getAbsolutePath());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo guardar: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
