package coopetica.presentacion;

import coopetica.logica.AsociadoServicio;
import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

/**
 * Ventana para registrar, listar y buscar asociados.
 *
 * @author Camila
 */
public class VentanaAsociados extends JFrame {

    /** Servicio con las reglas de sucursales, asociados y aportes. */
    private final AsociadoServicio servicio;
    /** Campo para la cédula. */
    private final JTextField txtCedula = new JTextField(12);
    /** Campo para el número de asociado. */
    private final JTextField txtNumero = new JTextField(12);
    /** Campo para el nombre. */
    private final JTextField txtNombre = new JTextField(12);
    /** Campo para el aporte inicial. */
    private final JTextField txtSaldo = new JTextField("0", 12);
    /** Lista desplegable con las sucursales. */
    private final JComboBox<Sucursal> cboSucursal = new JComboBox<>();
    /** Área donde se muestran los resultados. */
    private final JTextArea area = new JTextArea(12, 45);

    /**
     * Construye la ventana de asociados con su formulario y sus botones.
     *
     * @param servicio servicio que guarda las reglas de asociados
     */
    public VentanaAsociados(AsociadoServicio servicio) {
        this.servicio = servicio;
        setTitle("Asociados");
        setLayout(new BorderLayout());

        for (Sucursal s : servicio.getSucursales()) {
            cboSucursal.addItem(s);           // el combo muestra el toString() de Sucursal
        }

        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.add(new JLabel("Cédula:"));          form.add(txtCedula);
        form.add(new JLabel("Número asociado:")); form.add(txtNumero);
        form.add(new JLabel("Nombre:"));          form.add(txtNombre);
        form.add(new JLabel("Sucursal:"));        form.add(cboSucursal);
        form.add(new JLabel("Aporte inicial:"));  form.add(txtSaldo);
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnBuscar = new JButton("Buscar por cédula");
        form.add(btnRegistrar); form.add(btnBuscar);

        area.setEditable(false);
        JButton btnListar = new JButton("Listar todos");

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(btnListar, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> registrar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());

        pack();
        setLocationRelativeTo(null);
    }

    private void registrar() {
        String r = servicio.registrarAsociado(txtCedula.getText(), txtNumero.getText(),
                txtNombre.getText(), (Sucursal) cboSucursal.getSelectedItem(), txtSaldo.getText());
        if (r.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Asociado registrado.");
            listar();
        } else {
            JOptionPane.showMessageDialog(this, r, "Revise los datos", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buscar() {
        Asociado a = servicio.buscarPorCedula(txtCedula.getText());
        area.setText(a == null ? "No se encontró ese asociado." : a.toString());
    }

    private void listar() {
        area.setText("");
        for (Asociado a : servicio.getAsociados()) {
            area.append(a + "\n");
        }
    }
}
