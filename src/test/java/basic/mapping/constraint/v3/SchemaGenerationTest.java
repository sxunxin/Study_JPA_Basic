package basic.mapping.constraint.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.Map;

class SchemaGenerationTest extends JpaTest {

    @Override
    protected Map<String, Object> properties() {
        // 하이버네이트 속성은 끄고, JPA 표준 속성을 사용한다.
        return Map.of(
                "hibernate.hbm2ddl.auto", "none",
                "jakarta.persistence.schema-generation.database.action", "drop-and-create");
    }

    @Test
    void save() {
        Member member = new Member(1L, "HelloA");
        em.persist(member);

        tx.commit();
    }
}