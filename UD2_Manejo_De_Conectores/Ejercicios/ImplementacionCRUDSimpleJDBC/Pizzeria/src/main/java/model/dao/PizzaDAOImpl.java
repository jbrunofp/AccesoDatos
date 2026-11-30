package model.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import model.util.EntityManagerUtil;

public class PizzaDAOImpl implements PizzaDAO {

    @Override
    public Pizza obtenerPorId(int id) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            EntityTransaction et = em.getTransaction();
            try {
                et.begin();

            } catch (Exception e){
                System.out.println(e.getMessage());
            }


        }
        return null;
    }

    @Override
    public List<Pizza> listarTodos() throws SQLException {

        List<Pizza> pizzas = new ArrayList<>();
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
        return pizzas;
    }

    @Override
    public List<Pizza> buscarPorNombre(String nombre) throws SQLException {
        List<Pizza> pizzas = new ArrayList<>();
        try (EntityManager em = EntityManagerUtil.getEntity() {

        }
        return pizzas;
    }

    @Override
    public List<PizzaResumenDTO> listarResumen() throws SQLException {
        List<PizzaResumenDTO> resumen = new ArrayList<>();
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
        return resumen;
    }

    @Override
    public void guardar(Pizza pizza) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
    }

    @Override
    public boolean actualizar(Pizza pizza) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        try (EntityManager em = EntityManagerUtil.getEntity()) {
            em.getTransaction().begin();

        }
    }

}
