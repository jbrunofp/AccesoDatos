package model.service;

import java.sql.SQLException;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import model.dao.PizzaDAO;
import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import model.util.EntityManagerUtil;

public class PizzaServiceImpl implements PizzaService {
    private final PizzaDAO pizzaDAO;

    public PizzaServiceImpl(PizzaDAO pizzaDAO) {
        this.pizzaDAO = pizzaDAO;
    }

    /*@Override
    public List<Pizza> listarPizzas() throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();
            et.begin();
            pizzaDAO.listarTodos(em);
            et.commit();
        }
        return null;
    }*/

    @Override
    public Pizza buscarPorId(int id) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();
            et.begin();
            Pizza pizza = pizzaDAO.obtenerPorId(id, em);
            if (pizza != null) {
                et.commit();
                return pizza;
            } else {
                et.rollback();
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("La pizza no existe");
            return null;
        }
    }

    /*@Override
    public List<Pizza> buscarPorNombre(String nombre) throws SQLException {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Debes indicar un nombre para buscar.");
        }
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();

        }
        return pizzaDAO.buscarPorNombre(nombre.trim());
    }*/

    /*@Override
    public List<PizzaResumenDTO> listarResumen() throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();

        }
        return pizzaDAO.listarResumen();
    }*/

    @Override
    public void insertarPizza(Pizza pizza) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();
            et.begin();
            validar(pizza);
            if (pizzaDAO.guardar(pizza, em)) {
                et.commit();
            } else {
                et.rollback();
            }
        }
    }

    @Override
    public boolean actualizarPizza(int id, String nombre, String descripcion, double precio, boolean disponible) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();
            et.begin();
            boolean actualizar = pizzaDAO.actualizar(id, em, nombre, descripcion, precio, disponible);
            if (actualizar) {
                et.commit();
            } else {
                et.rollback();
            }
            return actualizar;
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminarPizza(int id) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();
            et.begin();
            boolean eliminar = pizzaDAO.eliminar(id, em);
            if (eliminar) {
                et.commit();
            } else {
                et.rollback();
            }
            return eliminar;
        }
    }

    // Reglas de negocio: nombre no vacío y precio mayor que cero
    private void validar(Pizza pizza) {
        if (pizza.getNombre() == null || pizza.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la pizza no puede estar vacío.");
        }
        if (pizza.getNombre().length() > 100) {
            throw new IllegalArgumentException("El nombre no puede superar los 100 caracteres.");
        }
        if (pizza.getDescripcion() != null && pizza.getDescripcion().length() > 255) {
            throw new IllegalArgumentException("La descripción no puede superar los 255 caracteres.");
        }
        if (!(pizza.getPrecio() > 0)) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        if (pizza.getPrecio() > 9999.99) {
            throw new IllegalArgumentException("El precio no puede superar 9999,99 €.");
        }
    }
}
