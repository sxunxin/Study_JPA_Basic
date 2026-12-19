package basic.mapping.ddl.v2;

import org.junit.jupiter.api.Test;
import support.JpaSupport;

import java.util.Map;

class UpdateTest {

    @Test
    void update() {
        // 이전 실행: age 가 없는 v1의 Member 로 테이블을 만든다.
        JpaSupport.createEntityManagerFactory(basic.mapping.ddl.v1.Member.class).close();

        // 이번 실행: age 가 있는 v2의 Member 를 update 로 실행한다.
        System.out.println("=== update");
        JpaSupport.createEntityManagerFactory(getClass(),
                Map.of("hibernate.hbm2ddl.auto", "update")).close();
    }
}