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
 * VentanaActualizar — busca una venta por ID y permite editar todos sus campos.
 * Flujo: ingresa ID → Buscar → editar campos → Actualizar.
 */
public class VentanaActualizar extends JDialog implements ActionListener {

    private Coordinador miCoordinador;

    // Búsqueda
    private JLabel     lblBuscarId;
    private JTextField txtBuscarId;
    private JButton    btnBuscar;
    private JLabel     lblEstado;

    // Campos editables
    private JLabel     lblSeccion;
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
    private JLabel     lblProducto;
    private JTextField txtProducto;
    private JLabel     lblValorUnitario;
    private JTextField txtValorUnitario;
    private JLabel     lblCantidad;
    private JTextField txtCantidad;

    // Botones de acción
    private JButton btnActualizar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    // ID del registro actualmente cargado
    private int idCargado = -1;

    public VentanaActualizar(JFrame parent) {
        super(parent, "Actualizar Venta", true);
        iniciarComponentes();
        configurarVentana();
        bloquearCampos(true);
    }

    private void iniciarComponentes() {

        // Búsqueda
        lblBuscarId = new JLabel("ID de la venta:");
        lblBuscarId.setBounds(20, 18, 130, 22);
        lblBuscarId.setFont(new Font("Arial", Font.BOLD, 13));

        txtBuscarId = new JTextField();
        txtBuscarId.setBounds(155, 18, 80, 25);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(248, 18, 90, 25);
        btnBuscar.setBackground(new Color(30, 80, 160));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(this);

        lblEstado = new JLabel("");
        lblEstado.setBounds(20, 52, 400, 20);
        lblEstado.setForeground(Color.RED);

        // Sección campos editables
        lblSeccion = new JLabel("EDITAR DATOS:");
        lblSeccion.setBounds(20, 80, 200, 20);
        lblSeccion.setFont(new Font("Arial", Font.BOLD, 13));
        lblSeccion.setForeground(new Color(30, 80, 160));

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 110, 100, 20);
        txtNombre = new JTextField();
        txtNombre.setBounds(130, 110, 200, 25);

        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 143, 100, 20);
        txtApellido = new JTextField();
        txtApellido.setBounds(130, 143, 200, 25);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 176, 100, 20);
        txtEdad = new JTextField();
        txtEdad.setBounds(130, 176, 70, 25);

        lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, 209, 100, 20);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(130, 209, 160, 25);

        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(20, 242, 100, 20);
        String[] tipos = {"Sin tipo", "A", "B", "C"};
        cmbTipo = new JComboBox<>(tipos);
        cmbTipo.setBounds(130, 242, 80, 25);

        lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(20, 275, 100, 20);
        txtProducto = new JTextField();
        txtProducto.setBounds(130, 275, 200, 25);

        lblValorUnitario = new JLabel("Valor unit.:");
        lblValorUnitario.setBounds(20, 308, 100, 20);
        txtValorUnitario = new JTextField();
        txtValorUnitario.setBounds(130, 308, 120, 25);

        lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 341, 100, 20);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(130, 341, 70, 25);

        // Botones
        btnActualizar = new JButton("Guardar Cambios");
        btnActualizar.setBounds(20, 390, 160, 38);
        btnActualizar.setBackground(new Color(30, 130, 60));
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setEnabled(false);
        btnActualizar.addActionListener(this);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(195, 390, 100, 38);
        btnLimpiar.addActionListener(this);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(310, 390, 100, 38);
        btnCerrar.addActionListener(this);
    }

    private void configurarVentana() {
        setLayout(null);
        setSize(460, 480);
        setLocationRelativeTo(getParent());
        setResizable(false);

        add(lblBuscarId);  add(txtBuscarId);  add(btnBuscar);
        add(lblEstado);
        add(lblSeccion);
        add(lblNombre);        add(txtNombre);
        add(lblApellido);      add(txtApellido);
        add(lblEdad);          add(txtEdad);
        add(lblTelefono);      add(txtTelefono);
        add(lblTipo);          add(cmbTipo);
        add(lblProducto);      add(txtProducto);
        add(lblValorUnitario); add(txtValorUnitario);
        add(lblCantidad);      add(txtCantidad);
        add(btnActualizar);
        add(btnLimpiar);
        add(btnCerrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        if (fuente == btnBuscar) {
            buscarVenta();
        } else if (fuente == btnActualizar) {
            guardarCambios();
        } else if (fuente == btnLimpiar) {
            limpiar();
        } else if (fuente == btnCerrar) {
            dispose();
        }
    }

    private void buscarVenta() {
        if (txtBuscarId.getText().trim().isEmpty()) {
            lblEstado.setText("Ingrese un ID para buscar.");
            lblEstado.setForeground(Color.RED);
            return;
        }
        try {
            int id = Integer.parseInt(txtBuscarId.getText().trim());
            VentaDTO dto = miCoordinador.consultarVenta(id);

            if (dto == null) {
                lblEstado.setText("No se encontró venta con ID: " + id);
                lblEstado.setForeground(Color.RED);
                bloquearCampos(true);
                btnActualizar.setEnabled(false);
                idCargado = -1;
            } else {
                cargarEnCampos(dto);
                lblEstado.setText("Venta ID " + id + " cargada. Edite y presione Guardar.");
                lblEstado.setForeground(new Color(30, 130, 60));
                bloquearCampos(false);
                btnActualizar.setEnabled(true);
                idCargado = dto.getId();
            }
        } catch (NumberFormatException ex) {
            lblEstado.setText("El ID debe ser un número entero.");
            lblEstado.setForeground(Color.RED);
        }
    }

    private void cargarEnCampos(VentaDTO dto) {
        txtNombre.setText(dto.getNombre());
        txtApellido.setText(dto.getApellido());
        txtEdad.setText(String.valueOf(dto.getEdad()));
        txtTelefono.setText(dto.getTelefono());
        if (dto.getTipo().isEmpty()) {
            cmbTipo.setSelectedIndex(0);
        } else if (dto.getTipo().equalsIgnoreCase("A")) {
            cmbTipo.setSelectedIndex(1);
        } else if (dto.getTipo().equalsIgnoreCase("B")) {
            cmbTipo.setSelectedIndex(2);
        } else {
            cmbTipo.setSelectedIndex(3);
        }
        txtProducto.setText(dto.getProducto());
        txtValorUnitario.setText(String.valueOf(dto.getValorUnitario()));
        txtCantidad.setText(String.valueOf(dto.getCantidad()));
    }

    private void guardarCambios() {
        if (idCargado == -1) return;
        try {
            VentaDTO dto = new VentaDTO();
            dto.setId(idCargado);
            dto.setNombre(txtNombre.getText().trim());
            dto.setApellido(txtApellido.getText().trim());
            dto.setEdad(Integer.parseInt(txtEdad.getText().trim()));
            dto.setTelefono(txtTelefono.getText().trim());
            String tipoSel = (String) cmbTipo.getSelectedItem();
            dto.setTipo(tipoSel.equals("Sin tipo") ? "" : tipoSel);
            dto.setProducto(txtProducto.getText().trim());
            dto.setValorUnitario(Double.parseDouble(txtValorUnitario.getText().trim()));
            dto.setCantidad(Integer.parseInt(txtCantidad.getText().trim()));

            String resultado = miCoordinador.actualizarVenta(dto);
            if (resultado.equals("ok")) {
                lblEstado.setText("Venta ID " + idCargado + " actualizada correctamente.");
                lblEstado.setForeground(new Color(30, 130, 60));
            } else {
                lblEstado.setText("Error al actualizar. Verifique la conexión.");
                lblEstado.setForeground(Color.RED);
            }
        } catch (NumberFormatException ex) {
            lblEstado.setText("Edad, valor unitario y cantidad deben ser numéricos.");
            lblEstado.setForeground(Color.RED);
        }
    }

    private void bloquearCampos(boolean bloquear) {
        txtNombre.setEditable(!bloquear);
        txtApellido.setEditable(!bloquear);
        txtEdad.setEditable(!bloquear);
        txtTelefono.setEditable(!bloquear);
        cmbTipo.setEnabled(!bloquear);
        txtProducto.setEditable(!bloquear);
        txtValorUnitario.setEditable(!bloquear);
        txtCantidad.setEditable(!bloquear);
    }

    public void limpiar() {
        txtBuscarId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtTelefono.setText("");
        cmbTipo.setSelectedIndex(0);
        txtProducto.setText("");
        txtValorUnitario.setText("");
        txtCantidad.setText("");
        lblEstado.setText("");
        bloquearCampos(true);
        btnActualizar.setEnabled(false);
        idCargado = -1;
    }

    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}
