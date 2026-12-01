package model.dao;

import java.sql.SQLException;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.dto.PizzaResumenDTO;
import model.entity.Pizza;

public interface PizzaDAO {
    Pizza obtenerPorId(int id, EntityManager em) throws SQLException;
    // List<Pizza> listarTodos(EntityManager em) throws SQLException;
    // List<Pizza> buscarPorNombre(String nombre, EntityManager em) throws SQLException;
    // List<PizzaResumenDTO> listarResumen(EntityManager em) throws SQLException;
    boolean guardar(Pizza pizza, EntityManager em) throws SQLException;
    boolean actualizar(int id, EntityManager em, String nombre, String descripcion, double precio, boolean disponible) throws SQLException;
    boolean eliminar(int id, EntityManager em) throws SQLException;
}
