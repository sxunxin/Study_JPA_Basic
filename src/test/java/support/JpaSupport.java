package support;

import java.util.Map;

import org.hibernate.jpa.HibernatePersistenceConfiguration;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;

/**
 * 테스트 클래스가 속한 패키지와 하위 패키지의 엔티티만 등록하여
 * EntityManagerFactory를 생성하는 유틸리티 클래스
 */
public class JpaSupport {

    public static EntityManagerFactory createEntityManagerFactory(Class<?> testClass) {
        return createEntityManagerFactory(testClass, Map.of());
    }

    public static EntityManagerFactory createEntityManagerFactory(Class<?> testClass, Map<String, Object> properties) {
        return createConfiguration(testClass).properties(properties).createEntityManagerFactory();
    }

    public static PersistenceConfiguration createConfiguration(Class<?> testClass) {
        String packageName = testClass.getPackageName();
        PersistenceConfiguration configuration = new HibernatePersistenceConfiguration(packageName, testClass.getResource(""));

        // 필수 설정
        configuration.property("jakarta.persistence.jdbc.driver", "org.h2.Driver");
        configuration.property("jakarta.persistence.jdbc.user", "sa");
        configuration.property("jakarta.persistence.jdbc.password", "");
        configuration.property("jakarta.persistence.jdbc.url",
                "jdbc:h2:tcp://localhost/~/jpabasic");

        // 옵션
        configuration.property("hibernate.show_sql", "true");
        configuration.property("hibernate.format_sql", "true");
        configuration.property("hibernate.use_sql_comments", "true");
        configuration.property("hibernate.hbm2ddl.auto", "create");

        configuration.property("hibernate.physical_naming_strategy",
                "org.hibernate.boot.model.naming.PhysicalNamingStrategySnakeCaseImpl");

        return configuration;
    }
}
