package basic.persistence.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.util.Map;

class JdbcBatchTest extends JpaTest {

    @Override
    protected Map<String, Object> properties() {
        // 이 테스트 클래스에만 JDBC 배치 설정을 추가한다.
        return Map.of("hibernate.jdbc.batch_size", "10");
    }

    @Test
    void batch() {
        Member memberA = new Member(1L, "memberA");
        Member memberB = new Member(2L, "memberB");

        em.persist(memberA);
        em.persist(memberB);

        System.out.println("===== persist() 호출 직후 =====");

        tx.commit();
    }
}