package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import controlador.Coordinador;

/**
 * VentanaLista — muestra todas las ventas en una JTable.
 * El Coordinador construye el DefaultTableModel; la Vista solo lo pinta.
 */
public class VentanaLista extends JDialog implements ActionListener {

    private Coordinador miCoordinador;

    private JLabel      lblTitulo;
    private JTable      tblVentas;
    private JScrollPane spnTabla;
    private JButton     btnRefrescar;
    private JButton     btnCerrar;

    public VentanaLista(JFrame parent) {
        super(parent, "Todas las Ventas", true);
        iniciarComponentes();
        configurarVentana();
    }

    private void iniciarComponentes() {

        lblTitulo = new JLabel("Listado de Ventas Registradas", SwingConstants.CENTER);
        lblTitulo.setBounds(20, 15, 700, 25);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setForeground(new Color(30, 80, 160));

        // Tabla vacía — se llena con cargarTabla()
        tblVentas = new JTable();
        tblVentas.setRowHeight(22);
        tblVentas.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tblVentas.setFont(new Font("Arial", Font.PLAIN, 12));

        spnTabla = new JScrollPane(tblVentas);
        spnTabla.setBounds(20, 50, 700, 360);

        btnRefrescar = new JButton("Refrescar");
        btnRefrescar.setBounds(520, 425, 100, 35);
        btnRefrescar.addActionListener(this);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(630, 425, 90, 35);
        btnCerrar.addActionListener(this);
    }

    private void configurarVentana() {
        setLayout(null);
        setSize(760, 510);
        setLocationRelativeTo(getParent());
        setResizable(false);

        add(lblTitulo);
        add(spnTabla);
        add(btnRefrescar);
        add(btnCerrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        if (fuente == btnRefrescar) {
            cargarTabla(miCoordinador.obtenerModeloTabla());
        } else if (fuente == btnCerrar) {
            dispose();
        }
    }

    /**
     * Recibe el modelo de tabla ya construido por el Coordinador y lo pinta.
     */
    public void cargarTabla(DefaultTableModel modelo) {
        tblVentas.setModel(modelo);
        // Ajustar ancho de columnas
        tblVentas.getColumnModel().getColumn(0).setPreferredWidth(40);   // ID
        tblVentas.getColumnModel().getColumn(1).setPreferredWidth(100);  // Nombre
        tblVentas.getColumnModel().getColumn(2).setPreferredWidth(100);  // Apellido
        tblVentas.getColumnModel().getColumn(3).setPreferredWidth(60);   // Tipo
        tblVentas.getColumnModel().getColumn(4).setPreferredWidth(180);  // Producto
        tblVentas.getColumnModel().getColumn(5).setPreferredWidth(70);   // Cantidad
        tblVentas.getColumnModel().getColumn(6).setPreferredWidth(100);  // Total Final
    }

    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}
