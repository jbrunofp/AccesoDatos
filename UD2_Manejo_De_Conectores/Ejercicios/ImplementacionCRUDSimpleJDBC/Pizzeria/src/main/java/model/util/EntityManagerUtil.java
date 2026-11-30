package model.util;
import java.sql.SQLException;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class EntityManagerUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/pizzeria";
    private static final String USER = "root";
    private static final String PASS = "Holaaloh3343.";

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");

    public static EntityManager getEntity() throws SQLException {
        return emf.createEntityManager();
    }

}
