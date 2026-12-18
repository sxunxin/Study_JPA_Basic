package basic.persistence.v3;

import jakarta.persistence.FlushModeType;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.List;

class FlushTest extends JpaTest {

    @Test
    void flush() {
        Member member = new Member(1L, "memberA");
        em.persist(member);

        System.out.println("=== 플러시 전 ===");
        em.flush();
        System.out.println("=== 플러시 후 ===");

        Member findMember = em.find(Member.class, 1L);
        System.out.println("findMember.name = " + findMember.getName());

        tx.commit();
    }

    @Test
    void jpqlWithoutFlush() {
        em.setFlushMode(FlushModeType.COMMIT); // JPQL 실행 시 플러시하지 않는다.

        em.persist(new Member(1L, "memberA"));
        em.persist(new Member(2L, "memberB"));
        em.persist(new Member(3L, "memberC"));

        System.out.println("=== JPQL 실행 ===");
        List<Member> members = em.createQuery("select m from Member m", Member.class)
                .getResultList();

        System.out.println("members.size = " + members.size());
        for (Member m : members) {
            System.out.println("member = " + m.getId() + ", " + m.getName());
        }
        System.out.println("=== 커밋 ===");

        tx.commit();
    }

    @Test
    void jpqlAutoFlush() {
        em.persist(new Member(1L, "memberA"));
        em.persist(new Member(2L, "memberB"));
        em.persist(new Member(3L, "memberC"));

        System.out.println("=== JPQL 실행 ===");
        List<Member> members = em.createQuery("select m from Member m", Member.class)
                .getResultList();

        System.out.println("members.size = " + members.size());
        for (Member m : members) {
            System.out.println("member = " + m.getId() + ", " + m.getName());
        }
        System.out.println("=== 커밋 ===");

        tx.commit();
    }

}