package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.conexion.ConexionBD;
import modelo.dto.VentaDTO;

/**
 * DAO de Venta — centraliza el acceso a la tabla `venta` en MySQL.
 * Implementa CRUD completo: Create, Read, Update, Delete.
 * Solo recibe y devuelve VentaDTO. No sabe nada de la interfaz.
 */
public class VentaDAO {

    // ── CREATE ────────────────────────────────────────────────────────────────

    public String registrarVenta(VentaDTO dto) throws SQLException {
        String resultado = "error";
        ConexionBD conexion = new ConexionBD();
        PreparedStatement st = null;

        String sql = "INSERT INTO venta "
                + "(nombre, apellido, edad, telefono, tipo, producto, valor_unitario, cantidad, descuento, total_final) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?)";

        try {
            Connection conn = conexion.getConnection();
            if (conn != null) {
                st = conn.prepareStatement(sql);
                st.setString(1, dto.getNombre());
                st.setString(2, dto.getApellido());
                st.setInt(3, dto.getEdad());
                st.setString(4, dto.getTelefono());
                st.setString(5, dto.getTipo().isEmpty() ? null : dto.getTipo());
                st.setString(6, dto.getProducto());
                st.setDouble(7, dto.getValorUnitario());
                st.setInt(8, dto.getCantidad());
                st.setDouble(9, dto.getDescuento());
                st.setDouble(10, dto.getTotalFinal());
                st.execute();
                resultado = "ok";
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar venta: " + e.getMessage());
        } finally {
            if (st != null) st.close();
            conexion.desconectar();
        }
        return resultado;
    }

    // ── READ individual ───────────────────────────────────────────────────────

    public VentaDTO consultarVentaPorId(int id) throws SQLException {
        VentaDTO dto = null;
        ConexionBD conexion = new ConexionBD();
        PreparedStatement st = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM venta WHERE id = ?";

        try {
            Connection conn = conexion.getConnection();
            if (conn != null) {
                st = conn.prepareStatement(sql);
                st.setInt(1, id);
                rs = st.executeQuery();
                if (rs.next()) {
                    dto = mapearFila(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar venta: " + e.getMessage());
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            conexion.desconectar();
        }
        return dto;
    }

    // ── READ lista ────────────────────────────────────────────────────────────

    public ArrayList<VentaDTO> consultarLista() throws SQLException {
        ArrayList<VentaDTO> lista = new ArrayList<>();
        ConexionBD conexion = new ConexionBD();
        PreparedStatement st = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM venta";

        try {
            Connection conn = conexion.getConnection();
            if (conn != null) {
                st = conn.prepareStatement(sql);
                rs = st.executeQuery();
                while (rs.next()) {
                    lista.add(mapearFila(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar lista: " + e.getMessage());
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            conexion.desconectar();
        }
        return lista;
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    public String actualizarVenta(VentaDTO dto) throws SQLException {
        String resultado = "error";
        ConexionBD conexion = new ConexionBD();
        PreparedStatement st = null;

        String sql = "UPDATE venta SET nombre=?, apellido=?, edad=?, telefono=?, tipo=?, "
                + "producto=?, valor_unitario=?, cantidad=?, descuento=?, total_final=? "
                + "WHERE id=?";

        try {
            Connection conn = conexion.getConnection();
            if (conn != null) {
                st = conn.prepareStatement(sql);
                st.setString(1, dto.getNombre());
                st.setString(2, dto.getApellido());
                st.setInt(3, dto.getEdad());
                st.setString(4, dto.getTelefono());
                st.setString(5, dto.getTipo().isEmpty() ? null : dto.getTipo());
                st.setString(6, dto.getProducto());
                st.setDouble(7, dto.getValorUnitario());
                st.setInt(8, dto.getCantidad());
                st.setDouble(9, dto.getDescuento());
                st.setDouble(10, dto.getTotalFinal());
                st.setInt(11, dto.getId());
                st.execute();
                resultado = "ok";
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar venta: " + e.getMessage());
        } finally {
            if (st != null) st.close();
            conexion.desconectar();
        }
        return resultado;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    public String eliminarVenta(int id) throws SQLException {
        String resultado = "error";
        ConexionBD conexion = new ConexionBD();
        PreparedStatement st = null;

        String sql = "DELETE FROM venta WHERE id = ?";

        try {
            Connection conn = conexion.getConnection();
            if (conn != null) {
                st = conn.prepareStatement(sql);
                st.setInt(1, id);
                st.execute();
                resultado = "ok";
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar venta: " + e.getMessage());
        } finally {
            if (st != null) st.close();
            conexion.desconectar();
        }
        return resultado;
    }

    // ── UTILIDAD ──────────────────────────────────────────────────────────────

    /**
     * Convierte una fila del ResultSet en un VentaDTO.
     * Se usa en consultarVentaPorId y consultarLista para no repetir el mapeo.
     */
    private VentaDTO mapearFila(ResultSet rs) throws SQLException {
        VentaDTO dto = new VentaDTO();
        dto.setId(rs.getInt("id"));
        dto.setNombre(rs.getString("nombre"));
        dto.setApellido(rs.getString("apellido"));
        dto.setEdad(rs.getInt("edad"));
        dto.setTelefono(rs.getString("telefono"));
        String tipo = rs.getString("tipo");
        dto.setTipo(tipo == null ? "" : tipo);
        dto.setProducto(rs.getString("producto"));
        dto.setValorUnitario(rs.getDouble("valor_unitario"));
        dto.setCantidad(rs.getInt("cantidad"));
        dto.setDescuento(rs.getDouble("descuento"));
        dto.setTotalFinal(rs.getDouble("total_final"));
        return dto;
    }
}
