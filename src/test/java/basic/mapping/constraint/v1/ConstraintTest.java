package basic.mapping.constraint.v1;

import jakarta.persistence.RollbackException;
import org.hibernate.PropertyValueException;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class ConstraintTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member(1L, "HelloA");
        em.persist(member);

        tx.commit();
    }

    @Test
    void saveLongName() {
        Member member = new Member(1L, "HelloJPA_LongName");
        em.persist(member);

        // 컬럼 길이(10자)를 넘어서 데이터베이스가 오류를 낸다.
        assertThatThrownBy(() -> tx.commit())
                .isInstanceOf(RollbackException.class);
    }

    @Test
    void saveNullName() {
        Member member = new Member(1L, null);
        // nullable = false 인 필드는 하이버네이트가 저장 전에 먼저 확인한다.
        assertThatThrownBy(() -> em.persist(member))
                .isInstanceOf(PropertyValueException.class);
    }
}