package controlador;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

import modelo.Procesos;
import modelo.dao.VentaDAO;
import modelo.dto.VentaDTO;
import vista.VentanaActualizar;
import vista.VentanaConsultar;
import vista.VentanaLista;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;

/**
 * Coordinador — orquesta el flujo de la aplicación.
 * Es el único que conoce tanto el modelo como las vistas.
 * Captura las SQLException del DAO para que las vistas no las manejen.
 */
public class Coordinador {

    // Vistas
    private VentanaPrincipal  miVentanaPrincipal;
    private VentanaRegistro   miVentanaRegistro;
    private VentanaConsultar  miVentanaConsultar;
    private VentanaActualizar miVentanaActualizar;
    private VentanaLista      miVentanaLista;

    // Modelo
    private Procesos miProcesos;
    private VentaDAO miVentaDAO;

    // ── NAVEGACIÓN ────────────────────────────────────────────────────────────

    public void mostrarVentanaPrincipal() {
        miVentanaPrincipal.setVisible(true);
    }

    public void mostrarVentanaRegistro() {
        miVentanaRegistro.limpiar();
        miVentanaRegistro.setVisible(true);
    }

    public void mostrarVentanaConsultar() {
        miVentanaConsultar.limpiar();
        miVentanaConsultar.setVisible(true);
    }

    public void mostrarVentanaActualizar() {
        miVentanaActualizar.limpiar();
        miVentanaActualizar.setVisible(true);
    }

    public void mostrarVentanaLista() {
        miVentanaLista.cargarTabla(obtenerModeloTabla());
        miVentanaLista.setVisible(true);
    }

    // ── OPERACIONES CRUD ──────────────────────────────────────────────────────

    /**
     * Procesa los cálculos de la venta y la persiste en la BD.
     * @return "ok" si se guardó, "error" si falló.
     */
    public String registrarVenta(VentaDTO dto) {
        miProcesos.procesarVenta(dto);
        try {
            return miVentaDAO.registrarVenta(dto);
        } catch (SQLException e) {
            System.out.println("Error BD registrar: " + e.getMessage());
            return "error";
        }
    }

    /**
     * Busca una venta por su ID.
     * @return el DTO si existe, null si no se encontró.
     */
    public VentaDTO consultarVenta(int id) {
        try {
            return miVentaDAO.consultarVentaPorId(id);
        } catch (SQLException e) {
            System.out.println("Error BD consultar: " + e.getMessage());
            return null;
        }
    }

    /**
     * Recalcula descuento/total y actualiza el registro en la BD.
     * @return "ok" si actualizó, "error" si falló.
     */
    public String actualizarVenta(VentaDTO dto) {
        miProcesos.procesarVenta(dto);
        try {
            return miVentaDAO.actualizarVenta(dto);
        } catch (SQLException e) {
            System.out.println("Error BD actualizar: " + e.getMessage());
            return "error";
        }
    }

    /**
     * Elimina una venta por ID.
     * @return "ok" si eliminó, "error" si falló.
     */
    public String eliminarVenta(int id) {
        try {
            return miVentaDAO.eliminarVenta(id);
        } catch (SQLException e) {
            System.out.println("Error BD eliminar: " + e.getMessage());
            return "error";
        }
    }

    /**
     * Construye el DefaultTableModel con la lista de ventas.
     * La Vista solo pinta el modelo; no accede a los datos directamente.
     */
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Nombre", "Apellido", "Tipo", "Producto", "Cantidad", "Total Final"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        try {
            ArrayList<VentaDTO> lista = miVentaDAO.consultarLista();
            for (VentaDTO dto : lista) {
                String tipoLabel = dto.getTipo().isEmpty() ? "Sin tipo" : dto.getTipo();
                Object[] fila = {
                    dto.getId(),
                    dto.getNombre(),
                    dto.getApellido(),
                    tipoLabel,
                    dto.getProducto(),
                    dto.getCantidad(),
                    String.format("$ %.2f", dto.getTotalFinal())
                };
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.out.println("Error BD lista: " + e.getMessage());
        }
        return modelo;
    }

    // ── SETTERS (Relaciones inyecta las dependencias) ─────────────────────────

    public void setVentanaPrincipal(VentanaPrincipal v)   { this.miVentanaPrincipal = v; }
    public void setVentanaRegistro(VentanaRegistro v)     { this.miVentanaRegistro = v; }
    public void setVentanaConsultar(VentanaConsultar v)   { this.miVentanaConsultar = v; }
    public void setVentanaActualizar(VentanaActualizar v) { this.miVentanaActualizar = v; }
    public void setVentanaLista(VentanaLista v)           { this.miVentanaLista = v; }
    public void setProcesos(Procesos p)                   { this.miProcesos = p; }
    public void setVentaDAO(VentaDAO dao)                 { this.miVentaDAO = dao; }
}
