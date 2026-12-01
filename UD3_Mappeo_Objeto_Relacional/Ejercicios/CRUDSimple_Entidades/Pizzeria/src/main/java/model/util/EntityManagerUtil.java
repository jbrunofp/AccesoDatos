package model.util;
import java.sql.SQLException;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class EntityManagerUtil {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");

    public static EntityManager getEntity() throws SQLException {
        return emf.createEntityManager();
    }

}
