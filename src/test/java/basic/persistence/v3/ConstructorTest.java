package basic.persistence.v3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

class ConstructorTest extends JpaTest {

    @BeforeEach
    void initData() {
        emf.runInTransaction(initEm -> {
            initEm.persist(new Member(1L, "HelloJPA"));
        });
    }

    @Test
    void find() {
        Member findMember = em.find(Member.class, 1L);
        System.out.println("findMember.name = " + findMember.getName());

        tx.commit();
    }
}