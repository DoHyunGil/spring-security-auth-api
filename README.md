## 프로젝트 소개

Spring Security를 활용한 사용자 인증 기능을 구현한 프로젝트입니다.

## 기술 스택

- Java 21
- Spring Boot 4
- Spring MVC + Thymeleaf
- Spring Security (세션 기반 인증)
- Spring Data JDBC
- PostgreSQL
- Bootstrap 5

## 주요 기능
- 로그인 / 로그아웃 기능
- 회원가입 API 추가 구현
- Spring Security 기반 인증 처리

## 학습 내용
- Spring Security 인증 흐름 이해
- 세션 기반 인증 구조 학습
- REST API 설계 및 계층 분리 경험

## DB 스키마

`src/main/resources/schema.sql`

## 실행 전 준비

1. PostgreSQL 실행
2. 데이터베이스 생성
   - DB 이름: `Diti_Study`
3. `application.properties`의 DB 접속 정보 확인

## 실행 방법

프로젝트 루트에서:

```bash
./mvnw.cmd spring-boot:run
```

브라우저 접속:

- `http://localhost:8080/login`

## 테스트 계정

- email: `test@example.com`
- password: `test1234`

## 프로젝트 구조

- `src/main/java/com/diti/study/security` : 보안 설정 및 사용자 인증 연동
- `src/main/java/com/diti/study/web` : 페이지 컨트롤러
- `src/main/java/com/diti/study/user` : 사용자 도메인/리포지토리/시드
- `src/main/resources/templates` : Thymeleaf 뷰 템플릿
- `src/main/resources/schema.sql` : DB 스키마

