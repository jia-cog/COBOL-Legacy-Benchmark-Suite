# COBOL to Java Data Objects Mapping Document

This document provides a comprehensive mapping between the COBOL/DB2 data structures in the Investment Portfolio Management System and their corresponding Java data objects.

## Architecture Overview

The system uses a **dual-storage architecture**:
- **VSAM Files (Operational Storage)**: Used for real-time operational data access via CICS
- **DB2 Tables (Analytical Storage)**: Used for historical data, reporting, and analytical queries

### Java Package Structure

```
src/java/com/portfolio/model/
├── vsam/           # POJOs for VSAM file representations
│   ├── PositionRecord.java
│   ├── TransactionRecord.java
│   ├── PortfolioMasterRecord.java
│   └── HistoryRecord.java
├── db2/            # JPA Entities for DB2 tables
│   ├── PositionHistory.java
│   ├── PositionHistoryId.java
│   ├── ErrorLog.java
│   ├── ErrorLogId.java
│   ├── PortfolioMaster.java
│   ├── InvestmentPosition.java
│   ├── InvestmentPositionId.java
│   ├── TransactionHistory.java
│   ├── AuditLog.java
│   ├── ReturnCode.java
│   └── ReturnCodeId.java
└── common/         # Shared batch control structures
    ├── BatchControlRecord.java
    └── CheckpointControl.java
```

---

## VSAM File Mappings

### 1. POSFILE (Position Master File)

**VSAM Definition**: `src/database/vsam/vsam-definitions.txt`
**COBOL Copybook**: `src/copybook/common/POSREC.cpy`
**Java Class**: `com.portfolio.model.vsam.PositionRecord`
**CICS File Name**: `POSFILE` (defined in `src/cics/PORTDFN.csd` lines 69-79)
**Record Size**: 200 bytes

| COBOL Field | PIC Clause | Java Field | Java Type | Notes |
|-------------|------------|------------|-----------|-------|
| POS-PORTFOLIO-ID | X(08) | portfolioId | String | Part of composite key |
| POS-DATE | X(08) | positionDate | LocalDate | YYYYMMDD format |
| POS-INVESTMENT-ID | X(10) | investmentId | String | Part of composite key |
| POS-QUANTITY | S9(11)V9(4) COMP-3 | quantity | BigDecimal | 4 decimal places |
| POS-COST-BASIS | S9(13)V9(2) COMP-3 | costBasis | BigDecimal | 2 decimal places |
| POS-MARKET-VALUE | S9(13)V9(2) COMP-3 | marketValue | BigDecimal | 2 decimal places |
| POS-CURRENCY | X(03) | currencyCode | String | ISO currency code |
| POS-STATUS | X(01) | status | PositionStatus (enum) | A/C/P |
| POS-LAST-MAINT-DATE | X(26) | lastMaintenanceDate | LocalDateTime | Timestamp |
| POS-LAST-MAINT-USER | X(08) | lastMaintenanceUser | String | User ID |

**Status Codes (88-level conditions)**:
- `A` = Active (POS-STATUS-ACTIVE)
- `C` = Closed (POS-STATUS-CLOSED)
- `P` = Pending (POS-STATUS-PEND)

**Access Pattern** (from `INQPORT.cbl` lines 72-76):
```cobol
EXEC CICS READ FILE('POSFILE')
          INTO(WS-POSITION-RECORD)
          RIDFLD(POSITION-ACCOUNT OF WS-POSITION-RECORD)
          RESP(WS-RESPONSE-CODE)
END-EXEC.
```

---

### 2. TRANHIST (Transaction History File)

**VSAM Definition**: `src/database/vsam/vsam-definitions.txt`
**COBOL Copybook**: `src/copybook/common/TRNREC.cpy`
**Java Class**: `com.portfolio.model.vsam.TransactionRecord`
**Record Size**: 300 bytes
**Key Length**: 20 bytes

| COBOL Field | PIC Clause | Java Field | Java Type | Notes |
|-------------|------------|------------|-----------|-------|
| TRN-DATE | X(08) | transactionDate | LocalDate | YYYYMMDD, part of key |
| TRN-TIME | X(06) | transactionTime | LocalTime | HHMMSS, part of key |
| TRN-PORTFOLIO-ID | X(08) | portfolioId | String | Part of key |
| TRN-SEQUENCE-NO | X(06) | sequenceNumber | String | Part of key |
| TRN-INVESTMENT-ID | X(10) | investmentId | String | Security identifier |
| TRN-TYPE | X(02) | transactionType | TransactionType (enum) | BU/SL/TR/FE |
| TRN-QUANTITY | S9(11)V9(4) COMP-3 | quantity | BigDecimal | 4 decimal places |
| TRN-PRICE | S9(11)V9(4) COMP-3 | price | BigDecimal | 4 decimal places |
| TRN-AMOUNT | S9(13)V9(2) COMP-3 | amount | BigDecimal | 2 decimal places |
| TRN-CURRENCY | X(03) | currencyCode | String | ISO currency code |
| TRN-STATUS | X(01) | status | TransactionStatus (enum) | P/D/F/R |
| TRN-PROCESS-DATE | X(26) | processDate | LocalDateTime | Processing timestamp |
| TRN-PROCESS-USER | X(08) | processUser | String | User ID |

**Transaction Type Codes**:
- `BU` = Buy (TRN-TYPE-BUY)
- `SL` = Sell (TRN-TYPE-SELL)
- `TR` = Transfer (TRN-TYPE-TRANS)
- `FE` = Fee (TRN-TYPE-FEE)

**Transaction Status Codes**:
- `P` = Pending (TRN-STATUS-PEND)
- `D` = Done (TRN-STATUS-DONE)
- `F` = Failed (TRN-STATUS-FAIL)
- `R` = Reversed (TRN-STATUS-REV)

---

### 3. PORTMSTR (Portfolio Master File)

**VSAM Definition**: `src/database/vsam/vsam-definitions.txt`
**COBOL Copybook**: `src/copybook/common/PORTFLIO.cpy`
**Java Class**: `com.portfolio.model.vsam.PortfolioMasterRecord`
**Record Size**: 400 bytes
**Key Length**: 12 bytes

| COBOL Field | PIC Clause | Java Field | Java Type | Notes |
|-------------|------------|------------|-----------|-------|
| PORT-ID | X(8) | portfolioId | String | Part of key |
| PORT-ACCOUNT-NO | X(10) | accountNumber | String | Part of key |
| PORT-CLIENT-NAME | X(30) | clientName | String | Client name |
| PORT-CLIENT-TYPE | X(1) | clientType | ClientType (enum) | I/C/T |
| PORT-CREATE-DATE | 9(8) | createDate | LocalDate | YYYYMMDD |
| PORT-LAST-MAINT | 9(8) | lastMaintenanceDate | LocalDate | YYYYMMDD |
| PORT-STATUS | X(1) | status | PortfolioStatus (enum) | A/C/S |
| PORT-TOTAL-VALUE | S9(13)V99 COMP-3 | totalValue | BigDecimal | 2 decimal places |
| PORT-CASH-BALANCE | S9(13)V99 COMP-3 | cashBalance | BigDecimal | 2 decimal places |
| PORT-LAST-USER | X(8) | lastUser | String | User ID |
| PORT-LAST-TRANS | 9(8) | lastTransactionDate | LocalDate | YYYYMMDD |

**Client Type Codes**:
- `I` = Individual (PORT-INDIVIDUAL)
- `C` = Corporate (PORT-CORPORATE)
- `T` = Trust (PORT-TRUST)

**Portfolio Status Codes**:
- `A` = Active (PORT-ACTIVE)
- `C` = Closed (PORT-CLOSED)
- `S` = Suspended (PORT-SUSPENDED)

---

### 4. POSHIST VSAM (Position History File)

**VSAM Definition**: `src/database/vsam/vsam-definitions.txt`
**COBOL Copybook**: `src/copybook/common/HISTREC.cpy`
**Java Class**: `com.portfolio.model.vsam.HistoryRecord`
**Record Size**: 350 bytes
**Key Length**: 18 bytes

| COBOL Field | PIC Clause | Java Field | Java Type | Notes |
|-------------|------------|------------|-----------|-------|
| HIST-PORTFOLIO-ID | X(08) | portfolioId | String | Part of key |
| HIST-DATE | X(08) | historyDate | LocalDate | YYYYMMDD, part of key |
| HIST-TIME | X(06) | historyTime | LocalTime | HHMMSS, part of key |
| HIST-SEQ-NO | X(04) | sequenceNumber | String | Part of key |
| HIST-RECORD-TYPE | X(02) | recordType | RecordType (enum) | PT/PS/TR |
| HIST-ACTION-CODE | X(01) | actionCode | ActionCode (enum) | A/C/D |
| HIST-BEFORE-IMAGE | X(400) | beforeImage | String | Record before change |
| HIST-AFTER-IMAGE | X(400) | afterImage | String | Record after change |
| HIST-REASON-CODE | X(04) | reasonCode | String | Change reason |
| HIST-PROCESS-DATE | X(26) | processDate | LocalDateTime | Processing timestamp |
| HIST-PROCESS-USER | X(08) | processUser | String | User ID |

**Record Type Codes**:
- `PT` = Portfolio (HIST-TYPE-PORT)
- `PS` = Position (HIST-TYPE-POS)
- `TR` = Transaction (HIST-TYPE-TRN)

**Action Codes**:
- `A` = Add (HIST-ACTION-ADD)
- `C` = Change (HIST-ACTION-CHG)
- `D` = Delete (HIST-ACTION-DEL)

---

## DB2 Table Mappings

### 1. POSHIST (Position History Table)

**DB2 DDL**: `src/database/db2/POSHIST.sql`
**COBOL Copybook**: `src/copybook/db2/DBTBLS.cpy` (POSHIST-RECORD)
**Java Entity**: `com.portfolio.model.db2.PositionHistory`
**Application Plan**: `PORTPLAN` (defined in `src/cics/PORTDFN.csd` lines 82-88)
**Partitioned By**: TRANS_DATE (quarterly)

| DB2 Column | DB2 Type | COBOL Field | Java Field | Java Type |
|------------|----------|-------------|------------|-----------|
| ACCOUNT_NO | CHAR(8) | PH-ACCOUNT-NO | accountNo | String |
| PORTFOLIO_ID | CHAR(10) | PH-PORTFOLIO-ID | portfolioId | String |
| TRANS_DATE | DATE | PH-TRANS-DATE | transDate | LocalDate |
| TRANS_TIME | TIME | PH-TRANS-TIME | transTime | LocalTime |
| TRANS_TYPE | CHAR(2) | PH-TRANS-TYPE | transType | TransactionType (enum) |
| SECURITY_ID | CHAR(12) | PH-SECURITY-ID | securityId | String |
| QUANTITY | DECIMAL(15,3) | PH-QUANTITY | quantity | BigDecimal |
| PRICE | DECIMAL(15,3) | PH-PRICE | price | BigDecimal |
| AMOUNT | DECIMAL(15,2) | PH-AMOUNT | amount | BigDecimal |
| FEES | DECIMAL(15,2) | PH-FEES | fees | BigDecimal |
| TOTAL_AMOUNT | DECIMAL(15,2) | PH-TOTAL-AMOUNT | totalAmount | BigDecimal |
| COST_BASIS | DECIMAL(15,2) | PH-COST-BASIS | costBasis | BigDecimal |
| GAIN_LOSS | DECIMAL(15,2) | PH-GAIN-LOSS | gainLoss | BigDecimal |
| PROCESS_DATE | DATE | PH-PROCESS-DATE | processDate | LocalDate |
| PROCESS_TIME | TIME | PH-PROCESS-TIME | processTime | LocalTime |
| PROGRAM_ID | CHAR(8) | PH-PROGRAM-ID | programId | String |
| USER_ID | CHAR(8) | PH-USER-ID | userId | String |
| AUDIT_TIMESTAMP | TIMESTAMP | PH-AUDIT-TIMESTAMP | auditTimestamp | LocalDateTime |

**Primary Key**: (ACCOUNT_NO, PORTFOLIO_ID, TRANS_DATE, TRANS_TIME)

**SQL Query Pattern** (from `INQHIST.cbl` lines 130-135):
```sql
SELECT TRANS_DATE, TRANS_TYPE, TRANS_UNITS, TRANS_PRICE, TRANS_AMOUNT 
FROM POSHIST 
WHERE ACCOUNT_NO = ? 
ORDER BY TRANS_DATE DESC
```

---

### 2. ERRLOG (Error Logging Table)

**DB2 DDL**: `src/database/db2/ERRLOG.sql`
**COBOL Copybook**: `src/copybook/db2/DBTBLS.cpy` (ERRLOG-RECORD)
**Java Entity**: `com.portfolio.model.db2.ErrorLog`

| DB2 Column | DB2 Type | COBOL Field | Java Field | Java Type |
|------------|----------|-------------|------------|-----------|
| ERROR_TIMESTAMP | TIMESTAMP | EL-ERROR-TIMESTAMP | errorTimestamp | LocalDateTime |
| PROGRAM_ID | CHAR(8) | EL-PROGRAM-ID | programId | String |
| ERROR_TYPE | CHAR(1) | EL-ERROR-TYPE | errorType | ErrorType (enum) |
| ERROR_SEVERITY | INTEGER | EL-ERROR-SEVERITY | errorSeverity | Integer |
| ERROR_CODE | CHAR(8) | EL-ERROR-CODE | errorCode | String |
| ERROR_MESSAGE | VARCHAR(200) | EL-ERROR-MESSAGE | errorMessage | String |
| PROCESS_DATE | DATE | EL-PROCESS-DATE | processDate | LocalDate |
| PROCESS_TIME | TIME | EL-PROCESS-TIME | processTime | LocalTime |
| USER_ID | CHAR(8) | EL-USER-ID | userId | String |
| ADDITIONAL_INFO | VARCHAR(500) | EL-ADDITIONAL-INFO | additionalInfo | String |

**Primary Key**: (ERROR_TIMESTAMP, PROGRAM_ID)

**Error Type Codes**:
- `S` = System (EL-TYPE-SYSTEM)
- `A` = Application (EL-TYPE-APP)
- `D` = Data (EL-TYPE-DATA)

**Error Severity Levels**:
- `1` = Info (EL-SEV-INFO)
- `2` = Warning (EL-SEV-WARN)
- `3` = Error (EL-SEV-ERROR)
- `4` = Severe (EL-SEV-SEVERE)

---

### 3. PORTFOLIO_MASTER (Portfolio Master Table)

**DB2 DDL**: `src/database/db2/db2-definitions.sql`
**Java Entity**: `com.portfolio.model.db2.PortfolioMaster`

| DB2 Column | DB2 Type | Java Field | Java Type |
|------------|----------|------------|-----------|
| PORTFOLIO_ID | CHAR(8) | portfolioId | String |
| ACCOUNT_TYPE | CHAR(2) | accountType | String |
| BRANCH_ID | CHAR(2) | branchId | String |
| CLIENT_ID | CHAR(10) | clientId | String |
| PORTFOLIO_NAME | VARCHAR(50) | portfolioName | String |
| CURRENCY_CODE | CHAR(3) | currencyCode | String |
| RISK_LEVEL | CHAR(1) | riskLevel | String |
| STATUS | CHAR(1) | status | PortfolioStatus (enum) |
| OPEN_DATE | DATE | openDate | LocalDate |
| CLOSE_DATE | DATE | closeDate | LocalDate |
| LAST_MAINT_DATE | TIMESTAMP | lastMaintDate | LocalDateTime |
| LAST_MAINT_USER | VARCHAR(8) | lastMaintUser | String |

**Primary Key**: PORTFOLIO_ID

---

### 4. INVESTMENT_POSITIONS (Investment Positions Table)

**DB2 DDL**: `src/database/db2/db2-definitions.sql`
**Java Entity**: `com.portfolio.model.db2.InvestmentPosition`

| DB2 Column | DB2 Type | Java Field | Java Type |
|------------|----------|------------|-----------|
| PORTFOLIO_ID | CHAR(8) | portfolioId | String |
| INVESTMENT_ID | CHAR(10) | investmentId | String |
| POSITION_DATE | DATE | positionDate | LocalDate |
| QUANTITY | DECIMAL(18,4) | quantity | BigDecimal |
| COST_BASIS | DECIMAL(18,2) | costBasis | BigDecimal |
| MARKET_VALUE | DECIMAL(18,2) | marketValue | BigDecimal |
| CURRENCY_CODE | CHAR(3) | currencyCode | String |
| LAST_MAINT_DATE | TIMESTAMP | lastMaintDate | LocalDateTime |
| LAST_MAINT_USER | VARCHAR(8) | lastMaintUser | String |

**Primary Key**: (PORTFOLIO_ID, INVESTMENT_ID, POSITION_DATE)
**Foreign Key**: PORTFOLIO_ID references PORTFOLIO_MASTER(PORTFOLIO_ID)

---

### 5. TRANSACTION_HISTORY (Transaction History Table)

**DB2 DDL**: `src/database/db2/db2-definitions.sql`
**Java Entity**: `com.portfolio.model.db2.TransactionHistory`

| DB2 Column | DB2 Type | Java Field | Java Type |
|------------|----------|------------|-----------|
| TRANSACTION_ID | CHAR(20) | transactionId | String |
| PORTFOLIO_ID | CHAR(8) | portfolioId | String |
| TRANSACTION_DATE | DATE | transactionDate | LocalDate |
| TRANSACTION_TIME | TIME | transactionTime | LocalTime |
| INVESTMENT_ID | CHAR(10) | investmentId | String |
| TRANSACTION_TYPE | CHAR(2) | transactionType | TransactionType (enum) |
| QUANTITY | DECIMAL(18,4) | quantity | BigDecimal |
| PRICE | DECIMAL(18,4) | price | BigDecimal |
| AMOUNT | DECIMAL(18,2) | amount | BigDecimal |
| CURRENCY_CODE | CHAR(3) | currencyCode | String |
| STATUS | CHAR(1) | status | TransactionStatus (enum) |
| PROCESS_DATE | TIMESTAMP | processDate | LocalDateTime |
| PROCESS_USER | VARCHAR(8) | processUser | String |

**Primary Key**: TRANSACTION_ID (format: YYYYMMDDHHMMSS + 6-digit sequence)
**Foreign Key**: PORTFOLIO_ID references PORTFOLIO_MASTER(PORTFOLIO_ID)

---

### 6. AUDITLOG (Security Audit Trail)

**COBOL Copybook**: `src/copybook/common/AUDITLOG.cpy`
**Java Entity**: `com.portfolio.model.db2.AuditLog`

| COBOL Field | Java Field | Java Type |
|-------------|------------|-----------|
| AUD-TIMESTAMP | auditTimestamp | LocalDateTime |
| AUD-SYSTEM-ID | systemId | String |
| AUD-USER-ID | userId | String |
| AUD-PROGRAM | programId | String |
| AUD-TERMINAL | terminalId | String |
| AUD-TYPE | auditType | AuditType (enum) |
| AUD-ACTION | action | AuditAction (enum) |
| AUD-STATUS | status | AuditStatus (enum) |
| AUD-PORTFOLIO-ID | portfolioId | String |
| AUD-ACCOUNT-NO | accountNo | String |
| AUD-BEFORE-IMAGE | beforeImage | String |
| AUD-AFTER-IMAGE | afterImage | String |
| AUD-MESSAGE | message | String |

---

### 7. RTNCODES (Return Code Logging)

**DB2 DDL**: `src/database/db2/RTNCODES.sql`
**COBOL Copybook**: `src/copybook/common/RTNCODE.cpy`
**Java Entity**: `com.portfolio.model.db2.ReturnCode`

| DB2 Column | COBOL Field | Java Field | Java Type |
|------------|-------------|------------|-----------|
| TIMESTAMP | - | timestamp | LocalDateTime |
| PROGRAM_ID | RC-PROGRAM-ID | programId | String |
| RETURN_CODE | RC-CURRENT-CODE | returnCode | Integer |
| HIGHEST_CODE | RC-HIGHEST-CODE | highestCode | Integer |
| STATUS_CODE | RC-STATUS | statusCode | StatusCode (enum) |
| MESSAGE_TEXT | RC-MESSAGE | messageText | String |

**Standard Return Codes** (from ERRHAND.cpy):
- `0` = Success (ERR-SUCCESS)
- `4` = Warning (ERR-WARNING)
- `8` = Error (ERR-ERROR)
- `12` = Severe (ERR-SEVERE)
- `16` = Terminal (ERR-TERMINAL)

---

## Batch Control Structures

### BatchControlRecord

**COBOL Copybook**: `src/copybook/batch/BCHCTL.cpy`
**Java Class**: `com.portfolio.model.common.BatchControlRecord`

Used by: BCHCTL00, PRCSEQ00 programs for job-level control and process sequencing.

### CheckpointControl

**COBOL Copybook**: `src/copybook/batch/CKPRST.cpy`
**Java Class**: `com.portfolio.model.common.CheckpointControl`

Used by: All batch programs for checkpoint/restart functionality.

---

## Data Type Conversion Reference

| COBOL Type | Java Type | Notes |
|------------|-----------|-------|
| PIC X(n) | String | Fixed-length character |
| PIC 9(n) | int/long | Numeric display |
| PIC S9(n)V9(m) COMP-3 | BigDecimal | Packed decimal |
| PIC S9(n) COMP | int/long | Binary |
| DATE | LocalDate | YYYY-MM-DD |
| TIME | LocalTime | HH:MM:SS |
| TIMESTAMP | LocalDateTime | Full timestamp |

---

## DB2 Connection Configuration

**Application Plan**: `PORTPLAN` (defined in `src/database/db2/PORTPLAN.sql`)
- Isolation Level: CS (Cursor Stability)
- Acquire: USE
- Release: COMMIT

**CICS DB2 Entry** (from `src/cics/PORTDFN.csd` lines 82-88):
```
DEFINE DB2ENTRY(PORTDB2)
       AUTHTYPE(USERID)
       PLAN(PORTPLAN)
       PRIORITY(HIGH)
       PROTECTNUM(5)
       GROUP(PORTGRP)
```
