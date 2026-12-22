package basic.mapping.enumtype.v2;

import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaSupport;

import java.util.Map;

class EnumTest {

    EntityManagerFactory emf;

    @BeforeEach
    void beforeEach() {
        // 이전 실행: GUEST 를 추가하기 전인 v1의 엔티티로 테이블을 만들고 회원 A(USER), B(ADMIN)를 저장한다.
        EntityManagerFactory oldEmf = JpaSupport.createEntityManagerFactory(basic.mapping.enumtype.v1.Member.class);
        oldEmf.runInTransaction(em -> {
            em.persist(new basic.mapping.enumtype.v1.Member(1L, "memberA", basic.mapping.enumtype.v1.RoleType.USER));
            em.persist(new basic.mapping.enumtype.v1.Member(2L, "memberB", basic.mapping.enumtype.v1.RoleType.ADMIN));
        });
        oldEmf.close();

        // 이번 실행: GUEST 를 추가한 v2의 엔티티를 사용한다. 데이터를 유지해야 하므로 update로 실행한다.
        System.out.println("=== update");
        emf = JpaSupport.createEntityManagerFactory(getClass(),
                Map.of("hibernate.hbm2ddl.auto", "update"));
    }

    @AfterEach
    void afterEach() {
        emf.close();
    }

    @Test
    void saveGuest() {
        emf.runInTransaction(em -> {
            em.persist(new Member(3L, "memberC", RoleType.GUEST));
        });
    }

    @Test
    void find() {
        emf.runInTransaction(em -> {
            Member memberA = em.find(Member.class, 1L);
            Member memberB = em.find(Member.class, 2L);
            System.out.println("memberA.roleType = " + memberA.getRoleType());
            System.out.println("memberB.roleType = " + memberB.getRoleType());
        });
    }
}