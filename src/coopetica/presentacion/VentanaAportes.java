package coopetica.presentacion;

import coopetica.logica.AsociadoServicio;
import coopetica.modelo.Asociado;
import java.awt.GridLayout;
import javax.swing.*;

/**
 * Ventana para depositar y retirar aportes de un asociado.
 *
 * @author Camila
 */
public class VentanaAportes extends JFrame {

    /** Servicio con las reglas de sucursales, asociados y aportes. */
    private final AsociadoServicio servicio;
    /** Campo para la cédula. */
    private final JTextField txtCedula = new JTextField(12);
    /** Campo para el monto del aporte. */
    private final JTextField txtMonto = new JTextField(12);
    /** Etiqueta que muestra el saldo de aportes. */
    private final JLabel lblSaldo = new JLabel("Saldo: -");

    /**
     * Construye la ventana de aportes.
     *
     * @param servicio servicio de asociados
     */
    public VentanaAportes(AsociadoServicio servicio) {
        this.servicio = servicio;
        setTitle("Aportes");
        setLayout(new GridLayout(4, 2, 5, 5));

        JButton btnConsultar = new JButton("Consultar saldo");
        JButton btnDepositar = new JButton("Depositar aporte");
        JButton btnRetirar = new JButton("Retirar aporte");

        add(new JLabel("Cédula:"));
        add(txtCedula);
        add(new JLabel("Monto:"));
        add(txtMonto);
        add(btnDepositar);
        add(btnRetirar);
        add(btnConsultar);
        add(lblSaldo);

        btnConsultar.addActionListener(e -> mostrarSaldo());
        btnDepositar.addActionListener(e -> mover(true));
        btnRetirar.addActionListener(e -> mover(false));

        pack();
        setLocationRelativeTo(null);
    }

    private void mover(boolean esDeposito) {
        String r = servicio.moverAporte(txtCedula.getText(), txtMonto.getText(), esDeposito);
        if (r.equals("OK")) {
            JOptionPane.showMessageDialog(this, esDeposito ? "Aporte depositado." : "Aporte retirado.");
            txtMonto.setText("");
            mostrarSaldo();
        } else {
            JOptionPane.showMessageDialog(this, r, "No se pudo", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void mostrarSaldo() {
        Asociado a = servicio.buscarPorCedula(txtCedula.getText());
        lblSaldo.setText(a == null ? "No existe esa cédula" : "Saldo: " + a.getSaldoAportes());
    }
}
