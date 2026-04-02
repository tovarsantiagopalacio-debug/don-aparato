package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controlador.Coordinador;
import modelo.dto.VentaDTO;

/**
 * Ventana de registro — formulario completo de compra.
 * Muestra los resultados del cálculo como indica el enunciado:
 * nombre, tipo, precio total, descuento y precio real.
 */
public class VentanaRegistro extends JDialog implements ActionListener {

    private Coordinador miCoordinador;

    // Sección datos del cliente
    private JLabel     lblSeccionCliente;
    private JLabel     lblNombre;
    private JTextField txtNombre;
    private JLabel     lblApellido;
    private JTextField txtApellido;
    private JLabel     lblEdad;
    private JTextField txtEdad;
    private JLabel     lblTelefono;
    private JTextField txtTelefono;
    private JLabel     lblTipo;
    private JComboBox<String> cmbTipo;

    // Sección datos del producto
    private JLabel     lblSeccionProducto;
    private JLabel     lblProducto;
    private JTextField txtProducto;
    private JLabel     lblValorUnitario;
    private JTextField txtValorUnitario;
    private JLabel     lblCantidad;
    private JTextField txtCantidad;

    // Sección resultados
    private JLabel lblSeccionResultados;
    private JLabel lblResultNombre;
    private JLabel lblResultTipo;
    private JLabel lblResultPrecioTotal;
    private JLabel lblResultDescuento;
    private JLabel lblResultPrecioReal;

    // Botones
    private JButton btnComprar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    public VentanaRegistro(JFrame parent) {
        super(parent, "Registrar Venta", true);
        iniciarComponentes();
        configurarVentana();
    }

    private void iniciarComponentes() {

        // --- Sección cliente ---
        lblSeccionCliente = new JLabel("DATOS DEL CLIENTE");
        lblSeccionCliente.setBounds(20, 15, 250, 20);
        lblSeccionCliente.setFont(new Font("Arial", Font.BOLD, 13));
        lblSeccionCliente.setForeground(new Color(30, 80, 160));

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 45, 90, 20);
        txtNombre = new JTextField();
        txtNombre.setBounds(120, 45, 160, 25);

        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 78, 90, 20);
        txtApellido = new JTextField();
        txtApellido.setBounds(120, 78, 160, 25);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 111, 90, 20);
        txtEdad = new JTextField();
        txtEdad.setBounds(120, 111, 70, 25);

        lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, 144, 90, 20);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(120, 144, 160, 25);

        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(20, 177, 90, 20);
        String[] tipos = {"Sin tipo", "A", "B", "C"};
        cmbTipo = new JComboBox<>(tipos);
        cmbTipo.setBounds(120, 177, 80, 25);

        // --- Sección producto ---
        lblSeccionProducto = new JLabel("DATOS DEL PRODUCTO");
        lblSeccionProducto.setBounds(20, 220, 250, 20);
        lblSeccionProducto.setFont(new Font("Arial", Font.BOLD, 13));
        lblSeccionProducto.setForeground(new Color(30, 80, 160));

        lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(20, 250, 90, 20);
        txtProducto = new JTextField();
        txtProducto.setBounds(120, 250, 200, 25);

        lblValorUnitario = new JLabel("Valor unit.:");
        lblValorUnitario.setBounds(20, 283, 90, 20);
        txtValorUnitario = new JTextField();
        txtValorUnitario.setBounds(120, 283, 120, 25);

        lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 316, 90, 20);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(120, 316, 70, 25);

        // --- Sección resultados ---
        lblSeccionResultados = new JLabel("RESULTADO DE LA COMPRA");
        lblSeccionResultados.setBounds(20, 360, 280, 20);
        lblSeccionResultados.setFont(new Font("Arial", Font.BOLD, 13));
        lblSeccionResultados.setForeground(new Color(30, 80, 160));

        lblResultNombre       = new JLabel("");
        lblResultNombre.setBounds(20, 388, 380, 20);

        lblResultTipo         = new JLabel("");
        lblResultTipo.setBounds(20, 413, 380, 20);

        lblResultPrecioTotal  = new JLabel("");
        lblResultPrecioTotal.setBounds(20, 438, 380, 20);

        lblResultDescuento    = new JLabel("");
        lblResultDescuento.setBounds(20, 463, 380, 20);

        lblResultPrecioReal   = new JLabel("");
        lblResultPrecioReal.setBounds(20, 488, 380, 20);
        lblResultPrecioReal.setFont(new Font("Arial", Font.BOLD, 13));

        // --- Botones ---
        btnComprar = new JButton("Realizar Compra");
        btnComprar.setBounds(20, 530, 160, 38);
        btnComprar.setBackground(new Color(30, 130, 60));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.addActionListener(this);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(195, 530, 100, 38);
        btnLimpiar.addActionListener(this);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(310, 530, 100, 38);
        btnCerrar.addActionListener(this);
    }

    private void configurarVentana() {
        setLayout(null);
        setSize(450, 620);
        setLocationRelativeTo(getParent());
        setResizable(false);

        add(lblSeccionCliente);
        add(lblNombre);      add(txtNombre);
        add(lblApellido);    add(txtApellido);
        add(lblEdad);        add(txtEdad);
        add(lblTelefono);    add(txtTelefono);
        add(lblTipo);        add(cmbTipo);

        add(lblSeccionProducto);
        add(lblProducto);        add(txtProducto);
        add(lblValorUnitario);   add(txtValorUnitario);
        add(lblCantidad);        add(txtCantidad);

        add(lblSeccionResultados);
        add(lblResultNombre);
        add(lblResultTipo);
        add(lblResultPrecioTotal);
        add(lblResultDescuento);
        add(lblResultPrecioReal);

        add(btnComprar);
        add(btnLimpiar);
        add(btnCerrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        if (fuente == btnComprar) {
            realizarCompra();
        } else if (fuente == btnLimpiar) {
            limpiar();
        } else if (fuente == btnCerrar) {
            dispose();
        }
    }

    private void realizarCompra() {
        // Validar campos vacíos
        if (txtNombre.getText().trim().isEmpty()
                || txtApellido.getText().trim().isEmpty()
                || txtEdad.getText().trim().isEmpty()
                || txtTelefono.getText().trim().isEmpty()
                || txtProducto.getText().trim().isEmpty()
                || txtValorUnitario.getText().trim().isEmpty()
                || txtCantidad.getText().trim().isEmpty()) {
            lblResultNombre.setText("Complete todos los campos antes de comprar.");
            lblResultNombre.setForeground(Color.RED);
            return;
        }

        try {
            VentaDTO dto = new VentaDTO();
            dto.setNombre(txtNombre.getText().trim());
            dto.setApellido(txtApellido.getText().trim());
            dto.setEdad(Integer.parseInt(txtEdad.getText().trim()));
            dto.setTelefono(txtTelefono.getText().trim());

            String tipoSeleccionado = (String) cmbTipo.getSelectedItem();
            dto.setTipo(tipoSeleccionado.equals("Sin tipo") ? "" : tipoSeleccionado);

            dto.setProducto(txtProducto.getText().trim());
            dto.setValorUnitario(Double.parseDouble(txtValorUnitario.getText().trim()));
            dto.setCantidad(Integer.parseInt(txtCantidad.getText().trim()));

            String resultado = miCoordinador.registrarVenta(dto);

            if (resultado.equals("ok")) {
                mostrarResultados(dto);
            } else {
                lblResultNombre.setText("Error al registrar. Verifique la conexión a BD.");
                lblResultNombre.setForeground(Color.RED);
            }

        } catch (NumberFormatException ex) {
            lblResultNombre.setText("Edad, valor unitario y cantidad deben ser numéricos.");
            lblResultNombre.setForeground(Color.RED);
        }
    }

    private void mostrarResultados(VentaDTO dto) {
        String tipoLabel = dto.getTipo().isEmpty() ? "Sin tipo" : "Tipo " + dto.getTipo();

        lblResultNombre.setText("Cliente: " + dto.getNombre() + " " + dto.getApellido());
        lblResultNombre.setForeground(new Color(30, 80, 160));

        lblResultTipo.setText("Tipo de usuario: " + tipoLabel);
        lblResultTipo.setForeground(Color.DARK_GRAY);

        lblResultPrecioTotal.setText("Precio total de la compra: "
                + String.format("$ %.2f", dto.getValorUnitario() * dto.getCantidad()));
        lblResultPrecioTotal.setForeground(Color.DARK_GRAY);

        if (dto.getTipo().isEmpty()) {
            lblResultDescuento.setText("Descuento: No se le realiza descuento");
        } else {
            lblResultDescuento.setText("Descuento aplicado: " + String.format("$ %.2f", dto.getDescuento()));
        }
        lblResultDescuento.setForeground(new Color(160, 100, 0));

        lblResultPrecioReal.setText("Precio real a pagar: " + String.format("$ %.2f", dto.getTotalFinal()));
        lblResultPrecioReal.setForeground(new Color(30, 130, 60));
    }

    public void limpiar() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtTelefono.setText("");
        cmbTipo.setSelectedIndex(0);
        txtProducto.setText("");
        txtValorUnitario.setText("");
        txtCantidad.setText("");
        lblResultNombre.setText("");
        lblResultTipo.setText("");
        lblResultPrecioTotal.setText("");
        lblResultDescuento.setText("");
        lblResultPrecioReal.setText("");
    }

    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}
