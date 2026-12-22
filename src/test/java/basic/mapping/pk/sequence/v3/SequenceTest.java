package basic.mapping.pk.sequence.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class SequenceTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member();
        member.setUsername("memberA");

        System.out.println("=== persist 호출 전");
        em.persist(member);
        System.out.println("=== persist 호출 후");
        System.out.println("member.memberId = " + member.getMemberId());

        System.out.println("=== commit 호출 전");
        tx.commit();
    }

    @Test
    void saveThree() {
        Member member1 = new Member();
        member1.setUsername("member1");
        Member member2 = new Member();
        member2.setUsername("member2");
        Member member3 = new Member();
        member3.setUsername("member3");

        System.out.println("=== member1 persist");
        em.persist(member1);
        System.out.println("=== member2 persist");
        em.persist(member2);
        System.out.println("=== member3 persist");
        em.persist(member3);

        System.out.println("member1.memberId = " + member1.getMemberId());
        System.out.println("member2.memberId = " + member2.getMemberId());
        System.out.println("member3.memberId = " + member3.getMemberId());

        tx.commit();
    }

    @Test
    void save52() {
        for (int i = 1; i <= 52; i++) {
            Member member = new Member();
            member.setUsername("member" + i);

            System.out.println("=== persist " + i);
            em.persist(member);
            System.out.println("memberId = " + member.getMemberId());
        }

        tx.commit();
    }
}