# 데이팅 앱 백엔드

AI 보조 데이팅 매칭 서비스의 백엔드 프로젝트입니다. 여성 우선 선택 플로우로 여성에게 남성 3명을 제시하고, 여성의 선택으로 1:1 매칭을 확정하는 시스템입니다.

## 🎯 서비스 개요

- **핵심 기능**: 여성 1명 vs 남성 3명 매칭 시스템
- **매칭 방식**: 조건 기반 필터링 + AI 점수화
- **선택 권한**: 여성 유저가 최종 선택
- **데이터 활용**: 만남 후 평가를 AI 매칭 로직에 반영

## 🚀 진행 현황

- ✅ Spring Boot 3 기반 백엔드 스캐폴딩 완료
- ✅ 핵심 엔티티 및 리포지토리 구성 완료
- ✅ 매칭 API 스켈레톤 구현 완료
- ✅ H2 더미 데이터 구성 완료
- 🔄 매칭 정책/로직 고도화 진행 중
- ⏳ 보안 및 Swagger 도입 예정

## 🛠 기술 스택

- **런타임**: Java 17
- **프레임워크**: Spring Boot 3, Spring Web, Spring Data JPA, Validation, Lombok
- **데이터베이스**: 개발용 H2 (메모리, MODE=PostgreSQL), 운영용 PostgreSQL
- **보안**: Spring Security + JWT (추후 도입)
- **문서화**: OpenAPI/Swagger (추후 도입)

## 📁 프로젝트 구조

```
app/src/main/java/com/matching/app/
├── AppApplication.java          # Spring Boot 메인 클래스
├── domain/                      # 도메인 enum
│   └── Gender.java             # 성별 enum
├── entity/                      # JPA 엔티티
│   ├── User.java               # 사용자 기본 정보
│   ├── UserProfile.java        # 사용자 상세 프로필
│   ├── Match.java              # 확정된 매칭
│   ├── MatchReview.java        # 매칭 후 평가
│   ├── MatchBatch.java         # 매칭 배치 헤더
│   └── MatchBatchCandidate.java # 배치 후보 상세
├── repository/                  # Spring Data JPA 리포지토리
│   ├── UserRepository.java
│   ├── UserProfileRepository.java
│   ├── MatchRepository.java
│   ├── MatchReviewRepository.java
│   ├── MatchBatchRepository.java
│   └── MatchBatchCandidateRepository.java
├── service/                     # 비즈니스 로직
│   └── MatchingService.java    # 매칭 서비스
├── controller/                  # REST API 컨트롤러
│   └── MatchingController.java # 매칭 API
└── config/                      # 설정
    └── DummyDataLoader.java    # 더미 데이터 로더
```

## 🗄 데이터베이스 스키마

### 핵심 테이블

| 테이블                   | 설명               | 주요 필드                                                      |
| ------------------------ | ------------------ | -------------------------------------------------------------- |
| `users`                  | 사용자 기본 정보   | login_id, nickname, age, gender, company, locations            |
| `user_profiles`          | 상세 프로필 (선택) | job, income, height, smoking, drinking, mbti 등                |
| `matches`                | 확정된 1:1 매칭    | male_user_id, female_user_id, schedule_location, schedule_time |
| `match_reviews`          | 만남 후 평가       | match_id, reviewer_id, target_id, rating, review_text          |
| `match_batches`          | 매칭 배치 헤더     | female_user_id, status, expires_at                             |
| `match_batch_candidates` | 배치 후보 상세     | batch_id, male_user_id, rank_score, shown_order                |

### 테이블 관계

- `User` ↔ `UserProfile`: 1:1
- `User` ↔ `Match`: N:1 (남성/여성 각각)
- `Match` ↔ `MatchReview`: 1:N
- `User` ↔ `MatchBatch`: 1:N (여성 기준)
- `MatchBatch` ↔ `MatchBatchCandidate`: 1:N

## 🔄 매칭 플로우

1. **배치 생성**: 여성 유저가 매칭 요청
2. **후보 선별**: 시스템이 조건에 맞는 남성 3명 선별
3. **후보 제시**: 여성 유저에게 3명의 프로필 노출
4. **선택 확정**: 여성 유저가 1명 선택하여 매칭 확정
5. **스케줄 안내**: 확정된 매칭에 대한 만남 일정 안내

## 📡 API 명세

### 매칭 배치 생성

```http
POST /api/matches/batches?femaleUserId={여성유저ID}
```

**응답 예시:**

```json
{
  "batchId": 1,
  "status": "PENDING",
  "expiresAt": "2024-01-15T10:00:00"
}
```

### 배치 후보 조회

```http
GET /api/matches/batches/{batchId}
```

**응답 예시:**

```json
[
  {
    "id": 1,
    "maleUser": {
      "id": 3,
      "nickname": "Mike3",
      "age": 30,
      "company": "M Corp3"
    },
    "rankScore": 0.85,
    "shownOrder": 1,
    "selected": false
  }
]
```

### 매칭 확정

```http
POST /api/matches/batches/{batchId}/confirm?selectedMaleUserId={남성유저ID}
```

**응답 예시:**

```json
{
  "matchId": 1,
  "maleUserId": 3,
  "femaleUserId": 1,
  "confirmed": true
}
```

## 🚀 로컬 실행 방법

### 필수 요구사항

- JDK 17 이상
- IDE (IntelliJ IDEA, Eclipse, VS Code 등)

### 실행 방법

#### 1. IDE에서 실행

1. 프로젝트를 IDE에서 열기
2. `AppApplication.java` 실행
3. 애플리케이션이 8080 포트에서 시작됨

#### 2. Gradle로 실행 (로컬에 Gradle 설치된 경우)

```bash
cd app
gradle bootRun
```

#### 3. H2 데이터베이스 확인

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:matchdb;MODE=PostgreSQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
- Username: `sa`
- Password: (비어있음)

## 🧪 더미 데이터

애플리케이션 시작 시 자동으로 다음 더미 데이터가 생성됩니다:

- **여성 유저**: 2명 (f1, f2)
- **남성 유저**: 6명 (m1~m6)
- **기본 프로필**: 나이, 회사, 흡연/음주 여부, 키 등

## 🔧 개발 가이드

### 코드 컨벤션

- 엔티티와 리포지토리는 각각 `entity/`, `repository/` 패키지에 위치
- 서비스 레이어에서 `@Transactional` 사용하여 트랜잭션 관리
- 컨트롤러는 얇게 유지하고 비즈니스 로직은 서비스에 위임

### 예외 처리

- 잘못된 요청: `IllegalArgumentException`
- 잘못된 상태: `IllegalStateException`
- 추후 에러 응답 규격화 예정

### 데이터베이스 마이그레이션

- 개발 단계: JPA DDL 자동 생성 (`ddl-auto: update`)
- 운영 단계: Flyway 또는 Liquibase 도입 예정

## 📋 향후 개발 계획

### 1단계: 매칭 로직 고도화

- [ ] 기본 필터링 (나이, 지역, 흡연, 음주, 키 등)
- [ ] AI 점수화 가중치 적용
- [ ] 다양성 및 중복노출 방지 정책
- [ ] 남성 대기열 및 쿨다운 정책
- [ ] 배치 만료 자동 처리

### 2단계: API 확장

- [ ] 배치 만료/취소 API
- [ ] 재요청 및 통계 조회 API
- [ ] 스케줄 정보 입력/수정 API

### 3단계: 보안 및 문서화

- [ ] Spring Security + JWT 인증
- [ ] 소셜 로그인 연동
- [ ] OpenAPI/Swagger 문서화

### 4단계: AI 학습 데이터 고도화

- [ ] 항목별 척도화 평가
- [ ] 피드백 기반 추천 알고리즘
- [ ] 매칭 성공률 분석 및 개선

## 🤝 기여 방법

1. 이슈 생성 또는 기존 이슈 확인
2. 기능 브랜치 생성 (`feature/기능명`)
3. 코드 작성 및 테스트
4. Pull Request 생성
5. 코드 리뷰 후 머지

## 📞 문의

프로젝트 관련 문의사항이 있으시면 이슈를 통해 연락해 주세요.

---

**참고**: 이 프로젝트는 데이팅 앱의 MVP(Minimum Viable Product) 단계로, 백엔드 우선 개발을 진행하고 있습니다. 프론트엔드는 추후 개발 예정입니다.
