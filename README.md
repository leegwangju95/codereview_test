# Community Board Backend (Test Repository)

⚠️ **경고: 이 코드는 테스트 목적으로 의도적으로 취약점을 포함하고 있습니다!**

## 포함된 보안 취약점 및 코드 이슈

### 🔴 Critical (심각)
1. **SQL Injection** - UserController.login()
2. **평문 비밀번호 저장** - User 모델
3. **인증/인가 없음** - 모든 엔드포인트
4. **Path Traversal** - PostController.uploadFile()
5. **XSS 취약점** - HTML 필터링 없음
6. **IDOR** - 권한 체크 없는 삭제
7. **리소스 누수** - Connection 미해제

### 🟡 Warning (경고)
1. **N+1 쿼리 문제** - PostService
2. **Race Condition** - 조회수 증가
3. **메모리 누수** - static 캐시
4. **NullPointerException** - null 체크 없음
5. **비효율적인 문자열 연결** - StringBuilder 미사용
6. **캡슐화 위반** - public 필드

### 🟢 Info (정보)
1. **외래키 관계 미사용** - Long ID만 저장
2. **try-with-resources 미사용**
3. **Optional 미처리**
4. **예외 정보 노출**

## 기술 스택
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- Maven

## 사용 목적
이 코드는 AI 코드 리뷰 시스템을 테스트하기 위한 더미 데이터입니다.
