package basic.mapping.ddl.v2;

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