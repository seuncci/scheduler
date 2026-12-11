# scheduler

Java와 Spring Boot를 학습하며 구현하는 일정 관리 서비스 프로젝트

Java와 Spring을 다시 공부하면서 회원가입부터 일정 관리까지 하나씩 구현

## 기술 스택

- Java 17
- Spring boot 4.2.0
- Spring Data JPA
- H2 database

## 현재 구현 기능

### 회원(Member)

- [x] 회원가입 API
- [x] 아이디 중복 검사
- [x] 이메일 중복 검사
- [x] 회원가입 요청 데이터 검증
- [x] 공통 예외 처리
- [x] 로그인 API
- [x] 로그아웃 API

## API

| Method | Url       | 설명 |
| ------ | -------------  | ---- |
| POST   | /members/signup | 회원가입 |
| POST   | /members/login | 로그인 |
| POST   | /members/me | 회원 정보 조회 |
| POST   | /members/logout | 로그아웃 |

## 향후 구현 예정 기능

- 회원 정보 조회 및 수정
- 그룹 관리
- 일정 관리
- 메모 및 댓글
