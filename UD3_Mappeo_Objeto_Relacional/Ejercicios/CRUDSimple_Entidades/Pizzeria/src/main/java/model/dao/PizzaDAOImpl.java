package model.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import model.util.EntityManagerUtil;

public class PizzaDAOImpl implements PizzaDAO {

    @Override
    public Pizza obtenerPorId(int id, EntityManager em) {
        try {
            return em.find(Pizza.class, id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*@Override
    public List<Pizza> listarTodos(EntityManager em) throws SQLException {

        List<Pizza> pizzas = new ArrayList<>();
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
        return pizzas;
    }*/

    /*@Override
    public List<Pizza> buscarPorNombre(String nombre, EntityManager em) throws SQLException {
        List<Pizza> pizzas = new ArrayList<>();
        try (EntityManager em = EntityManagerUtil.getEntity() {

        }
        return pizzas;
    }*/

    /*@Override
    public List<PizzaResumenDTO> listarResumen(EntityManager em) throws SQLException {
        List<PizzaResumenDTO> resumen = new ArrayList<>();
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
        return resumen;
    }*/

    @Override
    public boolean guardar(Pizza pizza, EntityManager em) {
        try {
            em.persist(pizza);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(int id, EntityManager em, String nombre, String descripcion, double precio, boolean disponible) {
        try {
            Pizza pizza = em.find(Pizza.class, id);
            pizza.setNombre(nombre);
            pizza.setDescripcion(descripcion);
            pizza.setPrecio(precio);
            pizza.setDisponible(disponible);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id, EntityManager em) {
        try {
            Pizza pizza = em.find(Pizza.class, id);
            em.remove(pizza);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

}
