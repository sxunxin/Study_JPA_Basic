package basic.mapping.ddl.v1;

import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.Test;
import support.JpaSupport;

import java.util.Map;

class DialectTest {

    @Test
    void h2() {
        EntityManagerFactory emf = JpaSupport.createEntityManagerFactory(getClass(),
                Map.of("hibernate.dialect", "org.hibernate.dialect.H2Dialect"));
        emf.close();
    }

    @Test
    void oracle() {
        EntityManagerFactory emf = JpaSupport.createEntityManagerFactory(getClass(),
                Map.of("hibernate.dialect", "org.hibernate.dialect.OracleDialect"));
        emf.close();
    }

    @Test
    void mysql() {
        EntityManagerFactory emf = JpaSupport.createEntityManagerFactory(getClass(),
                Map.of("hibernate.dialect", "org.hibernate.dialect.MySQLDialect"));
        emf.close();
    }
}