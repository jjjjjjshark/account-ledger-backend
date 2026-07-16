# 帳戶記帳系統 — 後端 (Backend)

以 Spring Boot 實作的 REST API,提供開戶、以帳號查詢、存款/提款與交易明細等功能。
- **線上 Demo**:https://account-ledger-frontend.vercel.app/
> 前端專案請見 [`../account-ledger-frontend`](../account-ledger-frontend/README.md);完整 API 規格請見 [`../API.md`](../API.md)。

---

## 技術棧

| 分類 | 技術 |
|---|---|
| 語言 / 框架 | Java 17、Spring Boot 4.1 |
| Web | Spring Web MVC |
| 資料存取 | Spring Data JPA |
| 驗證 | Bean Validation |
| 資料庫 | 本機:H2(記憶體);正式:PostgreSQL |
| 容器 | Docker(多階段 Maven 建置) |

---

## 分層架構

```
Controller  →  Service  →  Repository  →  Database
 (接口/驗證)   (商業邏輯)    (JPA 存取)      (H2 / PostgreSQL)
```

- **Controller**:接收請求、組裝 `ApiResponse` 回應。
- **Service**:存提款商業邏輯(金額驗證、餘額計算、交易紀錄),以 `@Transactional` 確保一致性。
- **Repository**:`JpaRepository`,含自訂查詢 `findByAccountNumber`。
- **GlobalExceptionHandler**:全域例外處理,統一把錯誤轉成 `ApiResponse`。

---

## 專案結構

```
account-ledger/
├── src/main/java/com/example/accountledger/
│   ├── controller/
│   │   ├── AccountController.java        # 開戶 / 查詢 / 交易明細
│   │   └── TransactionController.java    # 存款 / 提款
│   ├── service/
│   │   └── TransactionService.java       # 存提款邏輯
│   ├── repository/
│   │   ├── AccountRepository.java
│   │   └── TransactionRecordRepository.java
│   ├── entity/
│   │   ├── Account.java                  # 帳戶 (accountNumber 唯一)
│   │   ├── TransactionRecord.java        # 交易紀錄
│   │   └── TransactionType.java          # DEPOSIT / WITHDRAW
│   ├── dto/
│   │   └── ApiResponse.java              # 統一回應格式
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java
│   │   ├── AccountNotFoundException.java
│   │   ├── DuplicateAccountException.java
│   │   ├── InsufficientBalanceException.java
│   │   └── InvalidAmountException.java
│   └── config/
│       └── CorsConfig.java               # CORS(來源由環境變數控制)
├── src/main/resources/
│   ├── application.properties            # 本機 (H2)
│   └── application-prod.properties       # 正式 (PostgreSQL)
└── Dockerfile
```

---

## 資料模型

**Account**:`id`、`accountNumber`(唯一)、`ownerName`、`balance`
**TransactionRecord**:`id`、`account`、`type`(DEPOSIT/WITHDRAW)、`amount`、`balanceBefore`、`balanceAfter`、`createdAt`

---

## 統一回應格式

所有回應(成功/失敗)皆為:

```json
{ "status": 200, "msg": "查詢成功", "data": { }, "timestamp": "..." }
```

| 狀態碼 | 情境 |
|---|---|
| 200 / 201 | 成功 |
| 400 | 金額必須大於 0 / 餘額不足 |
| 404 | 帳戶不存在 |
| 409 | 帳號已存在 |
| 500 | 系統未預期錯誤 |

詳細請見 [API 文件](../API.md)。

---

## 本機執行

需求:Java 17+(本機使用 H2 記憶體資料庫,免安裝資料庫)

```bash
cd account-ledger
./mvnw spring-boot:run      # Windows 可用 mvnw.cmd 或 run.cmd
```

啟動於 `http://localhost:8080`,API 前綴為 `/api`。

---

## 設定檔與環境變數

**本機 `application.properties`**
- 使用 H2 記憶體資料庫
- `app.cors.allowed-origins=http://localhost:5173`

**正式 `application-prod.properties`**(以 `SPRING_PROFILES_ACTIVE=prod` 啟用)

| 環境變數 | 說明 |
|---|---|
| `PGHOST` / `PGPORT` / `PGDATABASE` / `PGUSER` / `PGPASSWORD` | PostgreSQL 連線資訊(Railway 自動提供) |
| `APP_CORS_ALLOWED_ORIGINS` | 允許的前端來源(可逗號分隔多個) |
| `PORT` | 對外連接埠(Railway 自動提供) |

---

## 部署(Railway + Docker)

1. 建立 PostgreSQL 資料庫。
2. 後端服務 **Root Directory** 設為 `account-ledger`(自動偵測 `Dockerfile`)。
3. 設定環境變數:`SPRING_PROFILES_ACTIVE=prod`、`APP_CORS_ALLOWED_ORIGINS=<前端網域>`、PostgreSQL 的 `PG*`。

正式環境:`https://account-ledger-backend-production.up.railway.app`
