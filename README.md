# JPA BASIC

인프런 - 김영한, [자바 ORM 표준 JPA 프로그래밍 - 기본편](https://www.inflearn.com/course/ORM-JPA-Basic)

## 학습 목표
SQL 중심 개발의 한계와 객체-관계형 패러다임 불일치 문제를 이해하고,
JPA가 이를 어떻게 해결하는지 학습한다.
영속성 컨텍스트의 내부 동작 방식, 엔티티 매핑, 연관관계 매핑, 프록시와 지연 로딩 등
JPA의 핵심 원리를 익히고, JPQL로 객체지향 쿼리를 작성하며
실무에서 JPA를 올바르게 사용하기 위한 기본기를 다진다.

## 다룬 내용
- JPA 소개 (SQL 중심적인 개발의 문제점, JPA와 ORM)
- JPA 시작 (Hello JPA, 프로젝트 생성과 애플리케이션 개발)
- 영속성 관리 - 내부 동작 방식
  - 영속성 컨텍스트
  - 플러시
- 엔티티 매핑
  - 객체와 테이블 매핑, 필드와 컬럼 매핑
  - 기본 키 매핑
  - 데이터베이스 스키마 자동 생성
- 연관관계 매핑 기초
  - 단방향 연관관계
  - 양방향 연관관계와 연관관계의 주인
- 다양한 연관관계 매핑 (다대일, 일대다, 일대일, 다대다)
- 고급 매핑 (상속관계 매핑, @MappedSuperclass)
- 프록시와 연관관계 관리
  - 프록시
  - 즉시 로딩과 지연 로딩
  - 영속성 전이(CASCADE)와 고아 객체
- 값 타입 (기본값 타입, 임베디드 타입, 값 타입 컬렉션)
- 객체지향 쿼리 언어 1 - 기본 문법 (JPQL, 프로젝션, 페이징, 조인, 서브 쿼리)
- 객체지향 쿼리 언어 2 - 중급 문법 (경로 표현식, 페치 조인, 벌크 연산)

## 실행 방법

1. H2 서버 실행

```bash
H2_JAR=$(find ~/.gradle -name "h2-*.jar" | grep -v -E "sources|javadoc" | head -1)
java -cp "$H2_JAR" org.h2.tools.Server -tcp -web -webAllowOthers -ifNotExists
```

2. `JpaMain` 실행

- H2 콘솔: Codespaces PORTS 탭의 8082 포트 주소로 접속

## 개발 환경
- Java 17
- Gradle
- Hibernate (JPA)
- H2 Database
- Lombok
- GitHub Codespaces (VS Code)
