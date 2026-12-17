# com.plutozone.demo.Spring
> YOU ARE STRICTLY PROHIBITED TO COPY, DISCLOSE, DISTRIBUTE, MODIFY OR USE THIS DOCUMENT IN PART OR AS A WHOLE WITHOUT THE PRIOR WRITTEN CONSENT OF PLUTOZONE.COM.<br>
PLUTOZONE.COM OWNS THE INTELLECTUAL PROPERTY RIGHTS IN AND TO THIS DOCUMENT.<br>
COPYRIGHT © 2005 PLUTOZONE.COM ALL RIGHTS RESERVED
***
> plutozone.com의 사전 서면 동의 없이 본 문서의 전부 또는 일부를 복사, 공개, 배포, 수정하거나 사용하는 행위는 엄격히 금지됩니다.<br>
본 문서에 대한 지적재산권은 plutozone.com이 보유하고 있습니다.<br>
Copyright © 2005 plutozone.com All Rights Reserved
***


## 1. Overview
본 프로젝트는 Spring MVC + Maven 기반의 Backend Demo(Frontend Demo는 com.plutozone.demo.react를 참고)데모를 제공한다.

### 1-1. Frontend and Backend
```text
┌────────────────────────┐
│        Browser         │
│                        │
│   React 19.x + Vite    │
└──────────┬─────────────┘
           │ HTTP / JSON
           ▼
┌────────────────────────┐
│        Tomcat          │
│                        │
│       Spring 7.x       │
│     Spring Security    │
│                        │
│       Controller       │
│           ↓            │
│        Service         │
│           ↓            │
│    Repository/Mapper   │
│           ↓            │
│  MySQL or PostgreSQL   │
└────────────────────────┘
```

| 구분 | 영역 | 사용 |
| :---: | :--- | :--- |
| Backend | Java | Java 21.x LTS |
| Backend | Framework | Spring 7.x |
| Backend | Security | Spring Security 7.x |
| Backend | Build | Maven 3.9+ |
| Backend | WAS | Tomcat 11.x |
| Backend | DB | MySQL or PostgreSQL |
| Backend | DB Connect | MyBatis |
| Backend | JSON | Jackson |
| Backend | API | REST API |
| Frontend | Framework | React 19.x |
| Frontend | Build | Vite |
| Frontend | HTTP Client | Axios or Fetch |
| Common | Source | Git |

### 1-2. 향후(필수 or 개선 or 권장 or 확장)
- [예정] [필수] JWT 만료에 따른 응답(403) 개선 및 JWT 만료 갱신 방안
- [예정] [개선] Non-Builder(Maven, Gradle, ...) or Ant for 성능 및 확장
- [예정] [개선] Thymeleaf vs. JSP + JSTL for Page Navigator, Tag Library, ...
- [예정] [개선] applicaiton.properies(로컬, 개발, 상용 등)
- [예정] [개선] Dynamic Properties
- [예정] [개선] 에러 Web 페이지와 API 응답 등 for 보안
- [예정] [개선] JWT Payload(중요 정보 암호화 등 포함)
- [예정] [개선] API 요청 및 응답에 header(응답 코드 및 메시지 포함)/body 구조(문자열 for header.ver) 적용 및 규격서 제공
- [예정] [개선] CI 테이블 분리와 개인정보 암호화 그리고 검색용 HMAC 여부(원본 = 암호화 저장 by AES-256 + 검색 인덱스 by HMAC-SHA256)
- [예정] [권장] Spring 등 라이브러리 패치 등 관리 방안(시스템 및 서비스 관리 메뉴얼에 기재 포함)
- [예정] [확장] 서버 측에서 Redis나 JTI 차단 목록(deny-list)을 사용(참고: JWT는 stateless이며 로그 아웃 시 클라이언트는 해당 토큰을 즉시 폐기)

| 영역 | 현재 또는 대상 | 개선 |
| :--- | :--- | :--- |
| Spring Framework Version | 7.x | 7.x 최신 patch |
| Spring Boot | 미사용 | 필요 시 Spring MVC에 포함된 RESTful API를 Spring Boot로 별도 구축 |
| Secret | 환경변수 | Vault/KMS/Secret Manager 등 |
| WAS | Tomcat 단일 노드 | Tomcat 다중 노드 |
| Authentication | JWT | JWT + Refresh Token 등 |
| Authorization | 없음 | 권한 등 |
| Logout | Client discard | Client discard + Redis JTI Revoke |
| Password | Argon2 | Argon2id 정책 강화 |
| DB | MySQL | Primary + Read Replica |
| DB Pool | HikariCP | 다중 노드 합산 산정 |
| DB Proxy | 없음 | ProxySQL 검토 |
| Posts | 없음 | 페이징, 검색, 댓글, 파일 업로드 등 |
| Cache | 없음 | Redis 등 |
| Rate Limit | 없음 | WAF/API Gateway/Redis 등 |
| 장애 대응 | 없음 | Retry/Timeout/Circuit Breaker 등 |
| 모니터링 | 없음 | Micrometer/Prometheus/Grafana 등 |
| 로그 | 기본 | 중앙 로그 시스템 |
| 배포 | WAR | 검증 + LB + 다중 Tomcat 등 |
| 검증 | 없음 | JUnit 5 + Spring Test |
| API 문서 | 없음 | OpenAPI/Swagger 등 |

## 2. History
- 2026-10-23 [CREATE] Initial Release


## 3. Spring for Backend
```text
                  Tomcat
                    ↓
  web.xml / WebApplicaitonInitializer.java
                    ↓
            DispatcherServlet
                    ↓
        Spring MVC(include RESTful API)
```
### 3-1. Installation
#### JDK 21
- 다운로드 및 압축 해제
- 환경 변수(%JAVA_HOME%) 및 경로(%JAVA_HOME%\bin) 설정 후 확인(java -version)

#### Tomcat 11
- 다운로드 및 압축 해제
- 설정(문자셋 등) 후 확인

#### Eclipse or IntelliJ IDEA
- 다운로드 및 설치 또는 압축 해제

#### MySQL or PostgreSQL
- 다운로드 및 설치

#### 필요 시 Git
- 다운로드 및 설치

#### 필요 시 Maven 3.9+
- 다운로드 및 압축 해제
- 환경 변수(%MAVEN_HOME%) 및 경로(%MAVEN_HOME%\bin) 설정 후 확인(mvn -v)

### 3-2. Project
```cmd
tree /F > folder-structure.txt
```

### 3-3. pom.xml
Spring 7.x에서 사용할 정확한 세부 버전은 프로젝트 생성 시점의 Spring Framework BOM/Maven Central 기준 확인하고 Spring 7은 Jakarta EE 기반이므로 과거의 javax.servlet.*가 아니라 jakarta.servlet.*를 사용한다.

### 3-4. DispatcherServlet
Web Applicaiton Initializer로 프로젝트를 설정하여 web.xml을 최소화한다.


## 4. Run
### 4-1. Create a MariaDB Database and User
```sql
CREATE DATABASE app CHARACTER SET utf8 COLLATE utf8_unicode_ci;
```
### 4-2. Execute `src/main/resources/db/init.sql`
### 4-3. Set environment
- DB_URL=jdbc:mariadb://localhost:3306/app
- DB_USER=app
- DB_PASSWORD=...
- JWT_SECRET=<at least 32 random characters>
### 4-4. Build
```cmd
mvn clean package
```
### 4-5. Deploy `target/ROOT.war` to external Tomcat 11 `webapps/`
### 4-6. Open `http://localhost:8080/`