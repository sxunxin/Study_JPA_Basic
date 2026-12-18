package support;

import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

/**
* JPA 테스트의 공통 부모 클래스.
* 테스트 메서드를 실행하기 전에 엔티티 매니저와 트랜잭션을 준비하고, 끝나면 정리한다.
*/
public abstract class JpaTest {
    protected EntityManagerFactory emf;
    protected EntityManager em;
    protected EntityTransaction tx;

    @BeforeEach
    void beforeEach() {
        emf = JpaSupport.createEntityManagerFactory(getClass(), properties());
        em = emf.createEntityManager();
        tx = em.getTransaction();
        tx.begin();
    }

    @AfterEach
    void afterEach() {
        if (tx != null && tx.isActive()) {
            tx.rollback();
        }
        if (em != null && em.isOpen()) {
            em.close();
        }
        if (emf != null) {
            emf.close();
        }
    }

    /**
    * 테스트 클래스에서 설정을 추가하거나 바꾸고 싶으면 이 메서드를 오버라이딩한다.
    */
    protected Map<String, Object> properties() {
        return Map.of();
    }
}