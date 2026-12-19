package basic.mapping.column.v2;

import basic.mapping.column.v1.RoleType;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

class ColumnTest extends JpaTest {

    @Test
    void save() {
        Member member = new Member();
        member.setMemberId(1L);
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

}