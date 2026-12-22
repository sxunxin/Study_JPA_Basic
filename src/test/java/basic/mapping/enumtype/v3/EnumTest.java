package basic.mapping.enumtype.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class EnumTest extends JpaTest {

    @Test
    void save() {
        em.persist(new Member(1L, "memberA", RoleType.USER));
        em.persist(new Member(2L, "memberB", RoleType.ADMIN));
        em.persist(new Member(3L, "memberC", RoleType.GUEST));

        tx.commit();
    }
}