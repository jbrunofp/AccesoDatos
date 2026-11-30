import java.sql.SQLException;

import controller.PizzaController;
import model.dao.PizzaDAO;
import model.dao.PizzaDAOImpl;
import model.service.PizzaService;
import model.service.PizzaServiceImpl;
import model.util.ConnectionPool;
import org.slf4j.bridge.SLF4JBridgeHandler;
import view.PizzaView;

public class Main {
    public static void main(String[] args) {
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();

        PizzaDAO dao = new PizzaDAOImpl();
        PizzaService servicio = new PizzaServiceImpl(dao);
        PizzaView vista = new PizzaView();
        PizzaController controlador = new PizzaController(servicio, vista);

        try {
            controlador.iniciar();
        } finally {
            try {
                ConnectionPool.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar el pool de conexiones: " + e.getMessage());
            }
        }
    }
}
