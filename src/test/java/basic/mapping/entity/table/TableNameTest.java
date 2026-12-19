package basic.mapping.entity.table;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class TableNameTest extends JpaTest {

    @Test
    void saveAndFind() {
        Member member = new Member(1L, "HelloA");
        em.persist(member);

        em.flush();
        em.clear();

        Member findMember = em.find(Member.class, 1L);
        System.out.println("findMember.name = " + findMember.getName());

        tx.commit();
    }
}