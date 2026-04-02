package modelo;

import modelo.dto.VentaDTO;

/**
 * Capa de lógica de negocio.
 * Contiene las reglas de descuento del enunciado.
 * NO importa nada de java.awt ni javax.swing.
 */
public class Procesos {

    /**
     * Calcula el subtotal antes de descuento.
     */
    public double calcularSubtotal(double valorUnitario, int cantidad) {
        return valorUnitario * cantidad;
    }

    /**
     * Calcula el monto del descuento según el tipo de cliente.
     * Tipo A = 40%, Tipo B = 20%, Tipo C = 10%, Sin tipo = 0%
     */
    public double calcularDescuento(String tipo, double subtotal) {
        double descuento = 0;
        if (tipo != null && !tipo.isEmpty()) {
            if (tipo.equalsIgnoreCase("A")) {
                descuento = subtotal * 0.40;
            } else if (tipo.equalsIgnoreCase("B")) {
                descuento = subtotal * 0.20;
            } else if (tipo.equalsIgnoreCase("C")) {
                descuento = subtotal * 0.10;
            }
        }
        return descuento;
    }

    /**
     * Aplica el descuento al subtotal y retorna el total final.
     */
    public double calcularTotalFinal(double subtotal, double descuento) {
        return subtotal - descuento;
    }

    /**
     * Rellena los campos descuento y totalFinal en el DTO recibido.
     * El Coordinador llama este método antes de delegar al DAO.
     */
    public void procesarVenta(VentaDTO dto) {
        double subtotal  = calcularSubtotal(dto.getValorUnitario(), dto.getCantidad());
        double descuento = calcularDescuento(dto.getTipo(), subtotal);
        double total     = calcularTotalFinal(subtotal, descuento);
        dto.setDescuento(descuento);
        dto.setTotalFinal(total);
    }
}
