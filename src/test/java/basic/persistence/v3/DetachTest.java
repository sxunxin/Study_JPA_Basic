package basic.persistence.v3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

class DetachTest extends JpaTest {

    @BeforeEach
    void initData() {
        // 실습 데이터: 회원 A(1)를 저장해둔다.
        emf.runInTransaction(initEm -> {
            initEm.persist(new Member(1L, "memberA"));
        });
    }

    @Test
    void detach() {
        Member member = em.find(Member.class, 1L);
        member.setName("memberA_updated");

        System.out.println("detach 전: " + em.contains(member));
        em.detach(member); // 준영속 상태로 전환
        System.out.println("detach 후: " + em.contains(member));

        System.out.println("===== 커밋 직전 =====");

        tx.commit();
    }

    @Test
    void clear() {
        Member member = em.find(Member.class, 1L);
        member.setName("memberA_updated");

        em.clear(); // 영속성 컨텍스트 초기화

        Member member2 = em.find(Member.class, 1L);
        System.out.println("member2.name = " + member2.getName());
        System.out.println("member == member2 : " + (member == member2));

        System.out.println("===== 커밋 직전 =====");

        tx.commit();
    }
}