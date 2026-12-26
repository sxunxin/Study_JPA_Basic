package basic.association.v3;

import org.junit.jupiter.api.Test;

class PureObjectTest {

    @Test
    void ownerOnly() {
        Team team = new Team();
        team.setName("TeamA");

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team); // 연관관계의 주인에만 값 설정

        System.out.println("member.team = " + member.getTeam().getName());
        System.out.println("team.members.size = " + team.getMembers().size());
    }

    @Test
    void bothSides() {
        Team team = new Team();
        team.setName("TeamA");

        Member member = new Member();
        member.setUsername("member1");
        member.setTeam(team);           // 연관관계의 주인에 값 설정
        team.getMembers().add(member);  // 반대편에도 값 설정

        System.out.println("member.team = " + member.getTeam().getName());
        System.out.println("team.members.size = " + team.getMembers().size());
    }


}