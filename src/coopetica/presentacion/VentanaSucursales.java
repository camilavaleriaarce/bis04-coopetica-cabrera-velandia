package coopetica.presentacion;

import coopetica.logica.AsociadoServicio;
import coopetica.modelo.Sucursal;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

/**
 * Ventana para registrar y listar sucursales.
 *
 * @author Camila
 */
public class VentanaSucursales extends JFrame {

    private final AsociadoServicio servicio;
    private final JTextField txtCodigo = new JTextField(10);
    private final JTextField txtNombre = new JTextField(15);
    private final JTextArea area = new JTextArea(10, 35);

    /**
     * Construye la ventana de sucursales.
     *
     * @param servicio servicio que guarda las sucursales
     */
    public VentanaSucursales(AsociadoServicio servicio) {
        this.servicio = servicio;
        setTitle("Sucursales");
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.add(new JLabel("Código:"));
        form.add(txtCodigo);
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnListar = new JButton("Listar");
        form.add(btnRegistrar);
        form.add(btnListar);

        area.setEditable(false);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> registrar());
        btnListar.addActionListener(e -> listar());

        listar();
        pack();
        setLocationRelativeTo(null);
    }

    private void registrar() {
        String r = servicio.registrarSucursal(txtCodigo.getText(), txtNombre.getText());
        if (r.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Sucursal registrada.");
            txtCodigo.setText("");
            txtNombre.setText("");
            listar();
        } else {
            JOptionPane.showMessageDialog(this, r, "Revise los datos", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void listar() {
        area.setText("");
        for (Sucursal s : servicio.getSucursales()) {
            area.append(s + "\n");
        }
    }
}
