package basic.mapping.constraint.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class ConstraintTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member(1L, "HelloA");
        em.persist(member);

        tx.commit();
    }

}