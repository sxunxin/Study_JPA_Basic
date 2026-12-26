package basic.association.v4;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.List;

class ConvenienceMethodTest extends JpaTest {

    @Test
    void changeTeam() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.changeTeam(team); // 연관관계 편의 메서드
        em.persist(member);

        // em.flush(), em.clear()를 호출하지 않는다.

        Team findTeam = em.find(Team.class, team.getTeamId());
        List<Member> members = findTeam.getMembers();

        System.out.println("===== 팀의 회원 목록 출력 시작 =====");
        System.out.println("members.size = " + members.size());
        for (Member m : members) {
            System.out.println("m = " + m.getUsername());
        }
        System.out.println("===== 팀의 회원 목록 출력 끝 =====");

        tx.commit();
    }
}