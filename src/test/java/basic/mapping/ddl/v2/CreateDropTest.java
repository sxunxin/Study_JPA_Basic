package basic.mapping.ddl.v2;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.Map;

class CreateDropTest extends JpaTest {

    @Test
    void createDrop() {
        em.persist(new Member(1L, "HelloA"));

        tx.commit();
    }

    @Override
    protected Map<String, Object> properties() {
        return Map.of("hibernate.hbm2ddl.auto", "create-drop");
    }
}