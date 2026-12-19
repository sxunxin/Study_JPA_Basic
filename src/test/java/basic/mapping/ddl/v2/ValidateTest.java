package basic.mapping.ddl.v2;

import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.Test;
import support.JpaSupport;

import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class ValidateTest {

    @Test
    void validate() {
        // 이전 실행: age 가 없는 v1의 Member 로 테이블을 만든다.
        JpaSupport.createEntityManagerFactory(basic.mapping.ddl.v1.Member.class).close();

        // 이번 실행: age 가 있는 v2의 Member 를 validate 로 실행한다.
        System.out.println("=== validate");
        assertThatThrownBy(() -> JpaSupport.createEntityManagerFactory(getClass(),
                Map.of("hibernate.hbm2ddl.auto", "validate")))
                .isInstanceOf(PersistenceException.class);
    }
}