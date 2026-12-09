package coopetica.presentacion;
import coopetica.logica.InteresPromocion;
import coopetica.logica.InteresSimple;
import coopetica.logica.PrestamoServicio;
import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

/**
*
* Ventana para solicitar préstamos, ver sus cuotas y marcarlas como pagadas.
* @author Fabiola
*/

public class VentanaPrestamos extends JFrame {
    private final PrestamoServicio servicio;
    private final JTextField txtCedula = new JTextField(12);
    private final JTextField txtMonto = new JTextField(12);
    private final JTextField txtPlazo = new JTextField(12);
    private final JComboBox<String> cboPolitica =
        new JComboBox<>(new String[]{"Interés simple (1 % mensual)", "Promoción(5 % fijo)"});
    private final JTextField txtId = new JTextField(8);
    private final JTextField txtNumCuota = new JTextField(4);
    private final JTextArea area = new JTextArea(12, 45);
    
/**
*
* Construye la ventana de préstamos.
* @param servicio servicio de préstamos
*/

    public VentanaPrestamos(PrestamoServicio servicio) {
        this.servicio = servicio;
            setTitle("Préstamos y cuotas");
            setLayout(new BorderLayout());
            
            JButton btnSolicitar = new JButton("Solicitar préstamo");
            JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
            form.add(new JLabel("Cédula:"));
            form.add(txtCedula);
            form.add(new JLabel("Monto:"));
            form.add(txtMonto);
            form.add(new JLabel("Plazo (meses):"));
            form.add(txtPlazo);
            form.add(new JLabel("Política de interés:"));
            form.add(cboPolitica);
            form.add(new JLabel(""));
            form.add(btnSolicitar);
            
            JButton btnVer = new JButton("Ver cuotas");
            JButton btnPagar = new JButton("Marcar cuota pagada");
            JPanel cuotas = new JPanel();
            cuotas.add(new JLabel("Préstamo (ej. P1):"));
            cuotas.add(txtId);
            cuotas.add(btnVer);
            cuotas.add(new JLabel("N.º cuota:"));
            cuotas.add(txtNumCuota);
            cuotas.add(btnPagar);
            
            area.setEditable(false);
            JPanel centro = new JPanel(new BorderLayout());
            centro.add(cuotas, BorderLayout.NORTH);
            centro.add(new JScrollPane(area), BorderLayout.CENTER);
            
            add(form, BorderLayout.NORTH);
            add(centro, BorderLayout.CENTER);
            
            btnSolicitar.addActionListener(e -> solicitar());
            btnVer.addActionListener(e -> verCuotas());
            btnPagar.addActionListener(e -> pagar());
            
            pack();
            setLocationRelativeTo(null);

        }
        private void solicitar() {
        // Patrón Estrategia: se elige la política según el combo
        if (cboPolitica.getSelectedIndex() == 0) {
            servicio.setPolitica(new InteresSimple());
        } else {
            servicio.setPolitica(new InteresPromocion());
        }
        String r = servicio.solicitar(txtCedula.getText(), txtMonto.getText(), txtPlazo.getText());
        if (r.equals("OK")) {
            area.setText("Préstamo creado. Activos:\n");
            for (Prestamo p : servicio.listarActivos()) {
                area.append(p + "\n");
            }
        } else {
            JOptionPane.showMessageDialog(this, r,"No se pudo", JOptionPane.WARNING_MESSAGE);
        }
    }
    private void verCuotas() {
        Prestamo p = servicio.buscar(txtId.getText());
        if (p == null) {
            area.setText("No existe ese préstamo.");
            return;
        }
        area.setText(p + "\n");
        for (Cuota c : p.getCuotas()) {
            area.append(" " + c + "\n");
        }
    }
    private void pagar() {
        Prestamo p = servicio.buscar(txtId.getText());
        if (p == null) {
            JOptionPane.showMessageDialog(this, "No existe ese préstamo.");
            return;
        }
        int numero;
        try {
            numero = Integer.parseInt(txtNumCuota.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"El número de cuota debe ser un número entero.");
            return;
        }
        if (!p.pagarCuota(numero)) {
            JOptionPane.showMessageDialog(this,"Esa cuota no existe o ya estaba pagada.");
        }
        verCuotas();
    }
}
