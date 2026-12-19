package basic.mapping.ddl.v1;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class DdlTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member(1L, "HelloA");
        em.persist(member);

        tx.commit();
    }
}