package coopetica.presentacion;
import coopetica.logica.CuentaServicio;
import coopetica.modelo.Cuenta;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

/**
*
* Ventana para abrir cuentas, consultar saldo, depositar y retirar.
* @author Fabiola
*/

public class VentanaCuentas extends JFrame {
    private final CuentaServicio servicio;
    private final JTextField txtCedula = new JTextField(12);
    private final JRadioButton rbAhorro = new JRadioButton("Ahorro", true);
    private final JRadioButton rbCorriente = new JRadioButton("Corriente");
    private final JTextField txtNumero = new JTextField(12);
    private final JTextField txtMonto = new JTextField(12);
    private final JTextArea area = new JTextArea(6, 35);

/**
*
* Construye la ventana de cuentas.
* @param servicio servicio de cuentas
*/
    public VentanaCuentas(CuentaServicio servicio) {
        this.servicio = servicio;
        setTitle("Cuentas");
        setLayout(new BorderLayout());
    
        ButtonGroup grupo = new ButtonGroup(); 
        grupo.add(rbAhorro);
        grupo.add(rbCorriente);
    
        JButton btnAbrir = new JButton("Abrir cuenta");
        JButton btnSaldo = new JButton("Consultar saldo");
        JButton btnDepositar = new JButton("Depositar");
        JButton btnRetirar = new JButton("Retirar");
    
        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.add(new JLabel("Cédula del asociado:"));
        form.add(txtCedula);
        form.add(rbAhorro);
        form.add(rbCorriente);
        form.add(new JLabel(""));
        form.add(btnAbrir);
        form.add(new JLabel("Número de cuenta:"));
        form.add(txtNumero);
        form.add(new JLabel("Monto:"));
        form.add(txtMonto);
        JPanel acciones = new JPanel();
        acciones.add(btnSaldo);
        acciones.add(btnDepositar);
        acciones.add(btnRetirar);
    
        area.setEditable(false);
        add(form, BorderLayout.NORTH);
        add(acciones, BorderLayout.CENTER);
        add(new JScrollPane(area), BorderLayout.SOUTH);
    
        btnAbrir.addActionListener(e -> abrir());
        btnSaldo.addActionListener(e -> consultar());
        btnDepositar.addActionListener(e -> mover(true));
        btnRetirar.addActionListener(e -> mover(false));
    
        pack();
        setLocationRelativeTo(null);
}
    private void abrir() {
        String r = servicio.abrirCuenta(txtCedula.getText(), rbAhorro.isSelected());
    area.setText(r.startsWith("OK") ? "Cuenta abierta con número " + r.substring(4) : r);
    }
    
    private void consultar() {
    Cuenta c = servicio.buscarCuenta(txtNumero.getText());
    area.setText(c == null ? "No existe esa cuenta." : c.toString());
    }
    private void mover(boolean esDeposito) {
        String r = servicio.mover(txtNumero.getText(), txtMonto.getText(), esDeposito);
        if (r.equals("OK")) {
            consultar();
        } else {
            JOptionPane.showMessageDialog(this, r,"No se pudo", JOptionPane.WARNING_MESSAGE);
        }
    }
}