package basic.association.v1;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class TableModelingTest extends JpaTest {

    @Test
    void save() {
        // 팀 저장
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        // 회원 저장
        Member member = new Member();
        member.setUsername("member1");
        member.setTeamId(team.getTeamId()); // 외래 키 식별자를 직접 다룬다
        em.persist(member);

        tx.commit();
    }

    @Test
    void find() {
        // 팀 저장
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        // 회원 저장
        Member member = new Member();
        member.setUsername("member1");
        member.setTeamId(team.getTeamId());
        em.persist(member);

        em.flush();
        em.clear();

        // 조회
        Member findMember = em.find(Member.class, member.getMemberId());
        Long findTeamId = findMember.getTeamId();
        Team findTeam = em.find(Team.class, findTeamId); // 연관관계가 없어서 다시 조회
        System.out.println("findTeam.name = " + findTeam.getName());

        tx.commit();
    }
}