package basic.association.v2;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class UnidirectionalTest extends JpaTest {

    @Test
    void createTable() {
        // 테이블이 어떻게 만들어지는지만 확인한다.
    }

    @Test
    void saveAndFind() {
        // 팀 저장
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        // 회원 저장
        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team); // 단방향 연관관계 설정, 참조 저장
        em.persist(member);

        // 조회
        Member findMember = em.find(Member.class, member.getMemberId());
        Team findTeam = findMember.getTeam(); // 참조를 사용해서 연관관계 조회
        System.out.println("findTeam.name = " + findTeam.getName());

        tx.commit();
    }

    @Test
    void findAfterClear() {
        // 팀 저장
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        // 회원 저장
        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team);
        em.persist(member);

        em.flush();
        em.clear();

        // 조회
        Member findMember = em.find(Member.class, member.getMemberId());
        Team findTeam = findMember.getTeam(); // 참조를 사용해서 연관관계 조회
        System.out.println("findTeam.name = " + findTeam.getName());

        tx.commit();
    }

    @Test
    void updateTeam() {
        Team teamA = new Team();
        teamA.setName("TeamA");
        em.persist(teamA);

        Team teamB = new Team();
        teamB.setName("TeamB");
        em.persist(teamB);

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(teamA);
        em.persist(member);

        em.flush();
        em.clear();

        // 연관관계 수정: TeamA -> TeamB
        Member findMember = em.find(Member.class, member.getMemberId());
        Team findTeamB = em.find(Team.class, teamB.getTeamId());
        findMember.setTeam(findTeamB);

        tx.commit();
    }
}