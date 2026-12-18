package basic.persistence.v1;

import org.junit.jupiter.api.Test;

import support.JpaTest;

class MemberTest extends JpaTest {
    
    @Test
    void save() {
        Member member = new Member();
        member.setId(1L);
        member.setName("HelloA");

        em.persist(member);

        tx.commit();
    }

    @Test
    void find() {
        Member findMember = em.find(Member.class, 1L);
        System.out.println("findMember = " + findMember);

        tx.commit();
    }

    @Test
    void persist() {
        // 비영속
        Member member = new Member();
        member.setId(100L);
        member.setName("HelloJPA");
        // 영속
        System.out.println("=== BEFORE ===");
        em.persist(member);
        System.out.println("=== AFTER ===");
        tx.commit();
    }

}
