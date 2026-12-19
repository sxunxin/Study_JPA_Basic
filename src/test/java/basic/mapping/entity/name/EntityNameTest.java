package basic.mapping.entity.name;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class EntityNameTest extends JpaTest {

    @Test
    void jpqlClassName() {
        // 엔티티 이름이 HelloMember 이므로 Member 라는 엔티티를 찾을 수 없다.
        assertThatThrownBy(() -> em.createQuery("select m from Member m", Member.class))
                .isInstanceOf(IllegalArgumentException.class);

        tx.commit();
    }

    @Test
    void jpqlEntityName() {
        List<Member> result = em.createQuery("select m from HelloMember m", Member.class)
                .getResultList();

        tx.commit();
    }
}