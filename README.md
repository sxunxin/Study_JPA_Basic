# JPA 기본편

인프런 - 김영한, [[2027 리뉴얼] 자바 ORM 표준 JPA 프로그래밍 - 기본편](https://www.inflearn.com/course/orm-jpa-basic)

## 학습 목표
JPA가 왜 필요한지 이해하고, 스프링 없이 순수 JPA(Hibernate)로
엔티티 매핑, 영속성 컨텍스트, 연관관계 매핑, 프록시, 값 타입, JPQL을 직접 다뤄본다.
객체와 관계형 데이터베이스 사이의 패러다임 차이를 JPA가 어떻게 해결하는지
내부 동작 원리부터 학습해, 이후 스프링 부트와 JPA를 함께 사용하는 실무 개발의 기반을 다진다.

## 다룬 내용
- JPA 소개
- JPA 시작
  - H2 데이터베이스 설치, 프로젝트 생성
  - JPA 설정하기 (PersistenceConfiguration)
  - 회원 저장, 조회, 수정, 삭제
  - JPQL 소개
- 영속성 관리 - 내부 동작 방식
- 엔티티 매핑
- 연관관계 매핑 기초
- 다양한 연관관계 매핑
  - 다대일, 일대다, 일대일, 다대다
- 고급 매핑
  - 상속관계 매핑, @MappedSuperclass
- 프록시와 연관관계 관리
  - 프록시, 즉시 로딩과 지연 로딩, 영속성 전이(Cascade), 고아 객체
- 값 타입
  - 기본값 타입, 임베디드 타입, 값 타입 컬렉션
- 객체지향 쿼리 언어 1 - 기본 문법
- 객체지향 쿼리 언어 2 - 중급 문법
  - 경로 표현식, 페치 조인, 다형성 쿼리, 엔티티 직접 사용, Named 쿼리, 벌크 연산

## 실행 방법

H2 데이터베이스 먼저 실행

```bash
cd ~
java -cp h2-2.5.252.jar org.h2.tools.Server -web -webAllowOthers -tcp
```

- H2 콘솔: `http://localhost:8082` (Codespaces에서는 PORTS 탭의 8082 포트 주소로 접속)
- JDBC URL: `jdbc:h2:tcp://localhost/~/jpabasic`
- 3장: `src/main/java`의 `hellojpa.JpaMain`을 `main()`으로 실행
- 4장부터: `src/test/java`의 테스트 코드로 실행

```bash
./gradlew test
```

## 개발 환경
- Java 25
- Jakarta Persistence 3.2
- Hibernate ORM 7.4.5.Final
- Gradle
- H2 Database 2.5.252 (JDBC 드라이버 2.4.240)
- GitHub Codespaces (VS Code)
