package basic.association.tostring;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ToStringTest extends JpaTest {

    @Test
    void printMember() {
        Team team = new Team();
        team.setName("TeamA");
        em.persist(team);

        Member member = new Member();
        member.setUsername("member1");
        member.changeTeam(team);
        em.persist(member);

        // toString()이 서로를 끝없이 호출해서 StackOverflowError가 발생한다.
        assertThatThrownBy(() -> System.out.println("member = " + member))
                .isInstanceOf(StackOverflowError.class);
    }
}