package basic.association.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.List;

class BidirectionalTest extends JpaTest {

    @Test
    void createTable() {
        // 테이블이 어떻게 만들어지는지만 확인한다.
    }

    @Test
    void findMembers() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team);
        em.persist(member);

        em.flush();
        em.clear();

        Member findMember = em.find(Member.class, member.getMemberId());
        // 반대 방향으로 객체 그래프 탐색
        List<Member> members = findMember.getTeam().getMembers();

        for (Member m : members) {
            System.out.println("m = " + m.getUsername());
        }

        tx.commit();
    }

    @Test
    void saveTeamsAndMembers() {
        Team teamA = new Team();
        teamA.setName("TeamA");
        em.persist(teamA);

        Team teamB = new Team();
        teamB.setName("TeamB");
        em.persist(teamB);

        Member memberA = new Member();
        memberA.setUsername("memberA");
        memberA.setTeam(teamA);
        em.persist(memberA);

        Member memberB = new Member();
        memberB.setUsername("memberB");
        memberB.setTeam(teamA);
        em.persist(memberB);

        Member memberC = new Member();
        memberC.setUsername("memberC");
        memberC.setTeam(teamB);
        em.persist(memberC);

        tx.commit();
    }
}