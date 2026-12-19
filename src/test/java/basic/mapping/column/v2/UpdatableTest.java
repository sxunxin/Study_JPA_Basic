package basic.mapping.column.v2;

import basic.mapping.column.v1.RoleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.time.LocalDateTime;

class UpdatableTest extends JpaTest {

    @BeforeEach
    void initData() {
        // 실습 데이터: 회원 1을 저장해둔다. 가입일과 수정일은 2026-01-01 09:00 이다.
        emf.runInTransaction(initEm -> {
            Member member = new Member();
            member.setMemberId(1L);
            member.setUsername("memberA");
            member.setAge(20);
            member.setRoleType(RoleType.USER);
            member.setCreatedDate(LocalDateTime.of(2026, 1, 1, 9, 0));
            member.setLastModifiedDate(LocalDateTime.of(2026, 1, 1, 9, 0));
            initEm.persist(member);
        });
    }

    @Test
    void update() {
        Member findMember = em.find(Member.class, 1L);
        findMember.setAge(30);
        findMember.setCreatedDate(LocalDateTime.of(2026, 12, 31, 9, 0)); // 가입일을 실수로 바꾼다.
        findMember.setLastModifiedDate(LocalDateTime.of(2026, 12, 31, 9, 0));

        tx.commit();
    }
}