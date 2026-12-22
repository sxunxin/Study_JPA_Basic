package basic.mapping.pk.assigned;

import org.hibernate.id.IdentifierGenerationException;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AssignedTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member();
        member.setMemberId("ID_A");
        member.setUsername("memberA");

        em.persist(member);

        tx.commit();
    }

    @Test
    void saveWithoutId() {
        Member member = new Member();
        member.setUsername("memberA");

        // 식별자를 직접 할당하지 않아서 예외가 발생한다.
        assertThatThrownBy(() -> em.persist(member))
                .isInstanceOf(IdentifierGenerationException.class);
    }
}