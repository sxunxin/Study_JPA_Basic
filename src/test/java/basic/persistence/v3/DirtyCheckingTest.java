package basic.persistence.v3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

class DirtyCheckingTest extends JpaTest {

    @BeforeEach
    void initData() {
        // 실습 데이터: 회원 A(1), 회원 B(2)를 저장해둔다.
        emf.runInTransaction(initEm -> {
            initEm.persist(new Member(1L, "memberA"));
            initEm.persist(new Member(2L, "memberB"));
        });
    }

    @Test
    void update() {
        Member member = em.find(Member.class, 1L);
        member.setName("memberA_updated");

        System.out.println("===== setName() 호출 직후 =====");

        tx.commit();
    }

    @Test
    void updateSameValue() {
        Member member = em.find(Member.class, 1L);
        member.setName("memberA_updated");
        member.setName("memberA"); // 처음과 같은 값으로 다시 변경

        System.out.println("===== setName() 호출 직후 =====");

        tx.commit();
    }

    @Test
    void updateAndPersist() {
        Member member = em.find(Member.class, 1L);
        member.setName("memberA_updated");

        if (member.getName().equals("memberA_updated")) {
            em.persist(member); // 변경되었으면 다시 저장해야 하지 않을까?
        }

        System.out.println("===== persist() 호출 직후 =====");

        tx.commit();
    }

    @Test
    void remove() {
        Member member = em.find(Member.class, 2L);
        em.remove(member);

        System.out.println("===== remove() 호출 직후 =====");

        tx.commit();
    }
}