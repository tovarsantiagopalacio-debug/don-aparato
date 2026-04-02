package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controlador.Coordinador;
import modelo.dto.VentaDTO;

/**
 * VentanaConsultar — busca una venta por ID y permite eliminarla.
 * Flujo: ingresa ID → Buscar → muestra datos → opcional Eliminar.
 */
public class VentanaConsultar extends JDialog implements ActionListener {

    private Coordinador miCoordinador;

    private JLabel     lblInstruccion;
    private JLabel     lblId;
    private JTextField txtId;
    private JButton    btnBuscar;

    // Resultados
    private JLabel lblResultado;
    private JLabel lblNombre;
    private JLabel lblApellido;
    private JLabel lblEdad;
    private JLabel lblTelefono;
    private JLabel lblTipo;
    private JLabel lblProducto;
    private JLabel lblValorUnitario;
    private JLabel lblCantidad;
    private JLabel lblDescuento;
    private JLabel lblTotalFinal;

    private JButton btnEliminar;
    private JButton btnCerrar;

    // Guarda el ID encontrado para el eliminar
    private int idEncontrado = -1;

    public VentanaConsultar(JFrame parent) {
        super(parent, "Consultar / Eliminar Venta", true);
        iniciarComponentes();
        configurarVentana();
    }

    private void iniciarComponentes() {

        lblInstruccion = new JLabel("Ingrese el ID de la venta:");
        lblInstruccion.setBounds(20, 20, 220, 20);
        lblInstruccion.setFont(new Font("Arial", Font.BOLD, 13));

        lblId = new JLabel("ID:");
        lblId.setBounds(20, 52, 40, 25);
        txtId = new JTextField();
        txtId.setBounds(65, 52, 80, 25);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(160, 52, 90, 25);
        btnBuscar.setBackground(new Color(30, 80, 160));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(this);

        // Separador visual (línea ficticia con label)
        JLabel lblLinea = new JLabel("──────────────────────────────────────");
        lblLinea.setBounds(20, 88, 430, 15);
        lblLinea.setForeground(Color.LIGHT_GRAY);

        lblResultado = new JLabel("");
        lblResultado.setBounds(20, 108, 430, 22);
        lblResultado.setFont(new Font("Arial", Font.BOLD, 13));

        lblNombre        = crearLabelResultado(135);
        lblApellido      = crearLabelResultado(160);
        lblEdad          = crearLabelResultado(185);
        lblTelefono      = crearLabelResultado(210);
        lblTipo          = crearLabelResultado(235);
        lblProducto      = crearLabelResultado(260);
        lblValorUnitario = crearLabelResultado(285);
        lblCantidad      = crearLabelResultado(310);
        lblDescuento     = crearLabelResultado(335);
        lblTotalFinal    = crearLabelResultado(360);
        lblTotalFinal.setFont(new Font("Arial", Font.BOLD, 13));

        btnEliminar = new JButton("Eliminar esta Venta");
        btnEliminar.setBounds(20, 400, 180, 38);
        btnEliminar.setBackground(new Color(200, 60, 60));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setEnabled(false);
        btnEliminar.addActionListener(this);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(340, 400, 100, 38);
        btnCerrar.addActionListener(this);
    }

    private JLabel crearLabelResultado(int y) {
        JLabel lbl = new JLabel("");
        lbl.setBounds(20, y, 430, 20);
        lbl.setForeground(Color.DARK_GRAY);
        return lbl;
    }

    private void configurarVentana() {
        setLayout(null);
        setSize(480, 490);
        setLocationRelativeTo(getParent());
        setResizable(false);

        add(lblInstruccion);
        add(lblId);
        add(txtId);
        add(btnBuscar);
        add(lblResultado);
        add(lblNombre);
        add(lblApellido);
        add(lblEdad);
        add(lblTelefono);
        add(lblTipo);
        add(lblProducto);
        add(lblValorUnitario);
        add(lblCantidad);
        add(lblDescuento);
        add(lblTotalFinal);
        add(btnEliminar);
        add(btnCerrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        if (fuente == btnBuscar) {
            buscarVenta();
        } else if (fuente == btnEliminar) {
            eliminarVenta();
        } else if (fuente == btnCerrar) {
            dispose();
        }
    }

    private void buscarVenta() {
        if (txtId.getText().trim().isEmpty()) {
            lblResultado.setText("Ingrese un ID válido.");
            lblResultado.setForeground(Color.RED);
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            VentaDTO dto = miCoordinador.consultarVenta(id);

            if (dto == null) {
                limpiarResultados();
                lblResultado.setText("No se encontró una venta con ID: " + id);
                lblResultado.setForeground(Color.RED);
                btnEliminar.setEnabled(false);
                idEncontrado = -1;
            } else {
                mostrarDatos(dto);
                btnEliminar.setEnabled(true);
                idEncontrado = dto.getId();
            }
        } catch (NumberFormatException ex) {
            lblResultado.setText("El ID debe ser un número entero.");
            lblResultado.setForeground(Color.RED);
        }
    }

    private void mostrarDatos(VentaDTO dto) {
        lblResultado.setText("Venta encontrada — ID: " + dto.getId());
        lblResultado.setForeground(new Color(30, 130, 60));

        lblNombre.setText("Nombre:          " + dto.getNombre());
        lblApellido.setText("Apellido:          " + dto.getApellido());
        lblEdad.setText("Edad:               " + dto.getEdad());
        lblTelefono.setText("Teléfono:         " + dto.getTelefono());
        lblTipo.setText("Tipo:                " + (dto.getTipo().isEmpty() ? "Sin tipo" : dto.getTipo()));
        lblProducto.setText("Producto:         " + dto.getProducto());
        lblValorUnitario.setText("Valor unitario:  " + String.format("$ %.2f", dto.getValorUnitario()));
        lblCantidad.setText("Cantidad:         " + dto.getCantidad());
        lblDescuento.setText("Descuento:       " + String.format("$ %.2f", dto.getDescuento()));
        lblTotalFinal.setText("Total final:        " + String.format("$ %.2f", dto.getTotalFinal()));
    }

    private void eliminarVenta() {
        if (idEncontrado == -1) return;
        String resultado = miCoordinador.eliminarVenta(idEncontrado);
        if (resultado.equals("ok")) {
            limpiarResultados();
            lblResultado.setText("Venta ID " + idEncontrado + " eliminada correctamente.");
            lblResultado.setForeground(new Color(30, 130, 60));
            btnEliminar.setEnabled(false);
            idEncontrado = -1;
            txtId.setText("");
        } else {
            lblResultado.setText("Error al eliminar. Intente de nuevo.");
            lblResultado.setForeground(Color.RED);
        }
    }

    private void limpiarResultados() {
        lblNombre.setText("");
        lblApellido.setText("");
        lblEdad.setText("");
        lblTelefono.setText("");
        lblTipo.setText("");
        lblProducto.setText("");
        lblValorUnitario.setText("");
        lblCantidad.setText("");
        lblDescuento.setText("");
        lblTotalFinal.setText("");
    }

    public void limpiar() {
        txtId.setText("");
        limpiarResultados();
        lblResultado.setText("");
        btnEliminar.setEnabled(false);
        idEncontrado = -1;
    }

    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}
