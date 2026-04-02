package controlador;

import modelo.Procesos;
import modelo.dao.VentaDAO;
import vista.VentanaActualizar;
import vista.VentanaConsultar;
import vista.VentanaLista;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;

/**
 * Relaciones — ensambla y conecta todas las instancias del sistema.
 * Es el único lugar donde se hace "new" de cada clase.
 * Después de Relaciones nadie más hace new de vistas ni de modelo.
 */
public class Relaciones {

    public Relaciones() {

        // 1. Crear instancias del modelo
        Coordinador coordinador = new Coordinador();
        Procesos    procesos    = new Procesos();
        VentaDAO    ventaDAO    = new VentaDAO();

        // 2. Crear instancias de las vistas
        VentanaPrincipal  vPrincipal   = new VentanaPrincipal();
        VentanaRegistro   vRegistro    = new VentanaRegistro(vPrincipal);
        VentanaConsultar  vConsultar   = new VentanaConsultar(vPrincipal);
        VentanaActualizar vActualizar  = new VentanaActualizar(vPrincipal);
        VentanaLista      vLista       = new VentanaLista(vPrincipal);

        // 3. Inyectar modelo en Coordinador
        coordinador.setProcesos(procesos);
        coordinador.setVentaDAO(ventaDAO);

        // 4. Inyectar vistas en Coordinador
        coordinador.setVentanaPrincipal(vPrincipal);
        coordinador.setVentanaRegistro(vRegistro);
        coordinador.setVentanaConsultar(vConsultar);
        coordinador.setVentanaActualizar(vActualizar);
        coordinador.setVentanaLista(vLista);

        // 5. Inyectar Coordinador en cada vista
        vPrincipal.setCoordinador(coordinador);
        vRegistro.setCoordinador(coordinador);
        vConsultar.setCoordinador(coordinador);
        vActualizar.setCoordinador(coordinador);
        vLista.setCoordinador(coordinador);

        // 6. Mostrar ventana principal (siempre al final)
        coordinador.mostrarVentanaPrincipal();
    }
}
