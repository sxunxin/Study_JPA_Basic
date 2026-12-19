package basic.mapping.column.v1;

import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

class ColumnTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member();
        member.setId(1L);
        member.setUsername("memberA");
        member.setAge(20);
        member.setRoleType(RoleType.USER);
        member.setBirthDate(LocalDate.of(2000, 1, 1));
        member.setCreatedDate(LocalDateTime.now());
        member.setLastModifiedDate(LocalDateTime.now());
        member.setPoint(new BigDecimal("1000.50"));
        member.setDescription("JPA 공부 중");
        member.setTemp(100);

        em.persist(member);

        tx.commit();
    }

    @Override
    protected Map<String, Object> properties() {
        // 이름 전략을 하이버네이트의 기본 전략으로 바꾼다. 필드 이름이 그대로 컬럼 이름이 된다.
        return Map.of("hibernate.physical_naming_strategy",
                "org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl");
    }
}