package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import controlador.Coordinador;

/**
 * Ventana principal — menú de navegación del sistema.
 * Cada botón delega al Coordinador; la vista no toma decisiones.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private Coordinador miCoordinador;

    private JLabel  lblTitulo;
    private JLabel  lblSubtitulo;
    private JButton btnRegistrar;
    private JButton btnConsultar;
    private JButton btnActualizar;
    private JButton btnLista;
    private JButton btnSalir;

    public VentanaPrincipal() {
        iniciarComponentes();
        configurarVentana();
    }

    private void iniciarComponentes() {
        lblTitulo = new JLabel("DON APARATO", SwingConstants.CENTER);
        lblTitulo.setBounds(30, 20, 340, 40);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(30, 80, 160));

        lblSubtitulo = new JLabel("Sistema de Ventas", SwingConstants.CENTER);
        lblSubtitulo.setBounds(30, 60, 340, 25);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitulo.setForeground(Color.GRAY);

        btnRegistrar = new JButton("Registrar Venta");
        btnRegistrar.setBounds(100, 110, 200, 40);
        btnRegistrar.addActionListener(this);

        btnConsultar = new JButton("Consultar / Eliminar");
        btnConsultar.setBounds(100, 165, 200, 40);
        btnConsultar.addActionListener(this);

        btnActualizar = new JButton("Actualizar Venta");
        btnActualizar.setBounds(100, 220, 200, 40);
        btnActualizar.addActionListener(this);

        btnLista = new JButton("Ver Todas las Ventas");
        btnLista.setBounds(100, 275, 200, 40);
        btnLista.addActionListener(this);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(100, 330, 200, 40);
        btnSalir.setBackground(new Color(200, 60, 60));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.addActionListener(this);
    }

    private void configurarVentana() {
        setTitle("Don Aparato - Electrodomésticos");
        setLayout(null);
        setSize(400, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        add(lblTitulo);
        add(lblSubtitulo);
        add(btnRegistrar);
        add(btnConsultar);
        add(btnActualizar);
        add(btnLista);
        add(btnSalir);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        if (fuente == btnRegistrar) {
            miCoordinador.mostrarVentanaRegistro();
        } else if (fuente == btnConsultar) {
            miCoordinador.mostrarVentanaConsultar();
        } else if (fuente == btnActualizar) {
            miCoordinador.mostrarVentanaActualizar();
        } else if (fuente == btnLista) {
            miCoordinador.mostrarVentanaLista();
        } else if (fuente == btnSalir) {
            System.exit(0);
        }
    }

    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}
