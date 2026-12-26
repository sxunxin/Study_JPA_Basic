package basic.association.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.List;

class OwnerTest extends JpaTest {

    @Test
    void saveInverseOnly() {
        Member member = new Member();
        member.setUsername("member1");
        em.persist(member);

        Team team = new Team();
        team.setName("TeamA");
        team.getMembers().add(member); // 역방향(주인이 아닌 방향)만 연관관계 설정
        em.persist(team);

        tx.commit();
    }

    @Test
    void saveOwner() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team); // 연관관계의 주인에 값 설정
        em.persist(member);

        tx.commit();
    }

    @Test
    void findMembersAfterClear() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team);
        em.persist(member);

        em.flush();
        em.clear();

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

    @Test
    void findMembersWithoutClear() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team);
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

    @Test
    void findMembersBothSides() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team);           // 연관관계의 주인에 값 설정
        team.getMembers().add(member);  // 순수 객체 상태를 위해 반대편에도 값 설정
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