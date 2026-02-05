package com.portfolio.model.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Java POJO representing the Checkpoint/Restart Control Structure.
 * Maps to COBOL copybook: CKPRST.cpy
 * 
 * Used for program-level checkpointing during batch processing.
 * Works with BatchControlRecord for job-level control.
 * 
 * COBOL Field Mapping:
 * - CK-HEADER
 *   - CK-PROGRAM-ID: PIC X(8) -> programId
 *   - CK-RUN-DATE: PIC X(8) -> runDate (YYYYMMDD)
 *   - CK-RUN-TIME: PIC X(6) -> runTime (HHMMSS)
 *   - CK-STATUS: PIC X(1) -> status (I=Initial, A=Active, C=Complete, F=Failed, R=Restarted)
 * - CK-COUNTERS
 *   - CK-RECORDS-READ: PIC 9(9) COMP -> recordsRead
 *   - CK-RECORDS-PROC: PIC 9(9) COMP -> recordsProcessed
 *   - CK-RECORDS-ERROR: PIC 9(9) COMP -> recordsError
 *   - CK-RESTART-COUNT: PIC 9(2) COMP -> restartCount
 * - CK-POSITION
 *   - CK-LAST-KEY: PIC X(50) -> lastKey
 *   - CK-LAST-TIME: PIC X(26) -> lastTime
 *   - CK-PHASE: PIC X(2) -> phase (00=Init, 10=Read, 20=Process, 30=Update, 40=Term)
 * - CK-RESOURCES
 *   - CK-FILE-STATUS OCCURS 5 TIMES -> fileStatuses
 * - CK-CONTROL-INFO
 *   - CK-COMMIT-FREQ: PIC 9(5) COMP VALUE 1000 -> commitFrequency
 *   - CK-MAX-ERRORS: PIC 9(3) COMP VALUE 100 -> maxErrors
 *   - CK-MAX-RESTARTS: PIC 9(2) COMP VALUE 3 -> maxRestarts
 *   - CK-RESTART-MODE: PIC X(1) -> restartMode (N=Normal, R=Restart, C=Recover)
 */
public class CheckpointControl {

    // Header fields (CK-HEADER)
    private String programId;            // CK-PROGRAM-ID: PIC X(8)
    private LocalDate runDate;           // CK-RUN-DATE: PIC X(8)
    private LocalTime runTime;           // CK-RUN-TIME: PIC X(6)
    private CheckpointStatus status;     // CK-STATUS: PIC X(1)

    // Counters (CK-COUNTERS)
    private long recordsRead;            // CK-RECORDS-READ: PIC 9(9) COMP
    private long recordsProcessed;       // CK-RECORDS-PROC: PIC 9(9) COMP
    private long recordsError;           // CK-RECORDS-ERROR: PIC 9(9) COMP
    private int restartCount;            // CK-RESTART-COUNT: PIC 9(2) COMP

    // Position (CK-POSITION)
    private String lastKey;              // CK-LAST-KEY: PIC X(50)
    private LocalDateTime lastTime;      // CK-LAST-TIME: PIC X(26)
    private ProcessPhase phase;          // CK-PHASE: PIC X(2)

    // Resources (CK-RESOURCES)
    private FileStatus[] fileStatuses;   // CK-FILE-STATUS OCCURS 5 TIMES

    // Control info (CK-CONTROL-INFO)
    private int commitFrequency = 1000;  // CK-COMMIT-FREQ: PIC 9(5) COMP VALUE 1000
    private int maxErrors = 100;         // CK-MAX-ERRORS: PIC 9(3) COMP VALUE 100
    private int maxRestarts = 3;         // CK-MAX-RESTARTS: PIC 9(2) COMP VALUE 3
    private RestartMode restartMode;     // CK-RESTART-MODE: PIC X(1)

    /**
     * Checkpoint status codes matching COBOL 88-level conditions.
     */
    public enum CheckpointStatus {
        INITIAL('I'),    // CK-INITIAL
        ACTIVE('A'),     // CK-ACTIVE
        COMPLETE('C'),   // CK-COMPLETE
        FAILED('F'),     // CK-FAILED
        RESTARTED('R');  // CK-RESTARTED

        private final char code;

        CheckpointStatus(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static CheckpointStatus fromCode(char code) {
            for (CheckpointStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown checkpoint status code: " + code);
        }
    }

    /**
     * Process phase codes matching COBOL 88-level conditions.
     */
    public enum ProcessPhase {
        INIT("00"),      // CK-PHASE-INIT
        READ("10"),      // CK-PHASE-READ
        PROCESS("20"),   // CK-PHASE-PROC
        UPDATE("30"),    // CK-PHASE-UPDT
        TERMINATE("40"); // CK-PHASE-TERM

        private final String code;

        ProcessPhase(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }

        public static ProcessPhase fromCode(String code) {
            for (ProcessPhase phase : values()) {
                if (phase.code.equals(code)) {
                    return phase;
                }
            }
            throw new IllegalArgumentException("Unknown process phase code: " + code);
        }
    }

    /**
     * Restart mode codes matching COBOL 88-level conditions.
     */
    public enum RestartMode {
        NORMAL('N'),   // CK-MODE-NORMAL
        RESTART('R'),  // CK-MODE-RESTART
        RECOVER('C');  // CK-MODE-RECOVER

        private final char code;

        RestartMode(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static RestartMode fromCode(char code) {
            for (RestartMode mode : values()) {
                if (mode.code == code) {
                    return mode;
                }
            }
            throw new IllegalArgumentException("Unknown restart mode code: " + code);
        }
    }

    /**
     * File status structure matching CK-FILE-STATUS.
     */
    public static class FileStatus {
        private String fileName;         // CK-FILE-NAME: PIC X(8)
        private String filePosition;     // CK-FILE-POS: PIC X(50)
        private String status;           // CK-FILE-STATUS: PIC X(2)

        public FileStatus() {
        }

        public FileStatus(String fileName) {
            this.fileName = fileName;
        }

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        public String getFilePosition() {
            return filePosition;
        }

        public void setFilePosition(String filePosition) {
            this.filePosition = filePosition;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public boolean isSuccess() {
            return "00".equals(status);
        }
    }

    // Constructors
    public CheckpointControl() {
        this.fileStatuses = new FileStatus[5];
        this.restartMode = RestartMode.NORMAL;
        this.phase = ProcessPhase.INIT;
    }

    public CheckpointControl(String programId, LocalDate runDate) {
        this();
        this.programId = programId;
        this.runDate = runDate;
        this.status = CheckpointStatus.INITIAL;
    }

    // Getters and Setters
    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public LocalDate getRunDate() {
        return runDate;
    }

    public void setRunDate(LocalDate runDate) {
        this.runDate = runDate;
    }

    public LocalTime getRunTime() {
        return runTime;
    }

    public void setRunTime(LocalTime runTime) {
        this.runTime = runTime;
    }

    public CheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CheckpointStatus status) {
        this.status = status;
    }

    public long getRecordsRead() {
        return recordsRead;
    }

    public void setRecordsRead(long recordsRead) {
        this.recordsRead = recordsRead;
    }

    public long getRecordsProcessed() {
        return recordsProcessed;
    }

    public void setRecordsProcessed(long recordsProcessed) {
        this.recordsProcessed = recordsProcessed;
    }

    public long getRecordsError() {
        return recordsError;
    }

    public void setRecordsError(long recordsError) {
        this.recordsError = recordsError;
    }

    public int getRestartCount() {
        return restartCount;
    }

    public void setRestartCount(int restartCount) {
        this.restartCount = restartCount;
    }

    public String getLastKey() {
        return lastKey;
    }

    public void setLastKey(String lastKey) {
        this.lastKey = lastKey;
    }

    public LocalDateTime getLastTime() {
        return lastTime;
    }

    public void setLastTime(LocalDateTime lastTime) {
        this.lastTime = lastTime;
    }

    public ProcessPhase getPhase() {
        return phase;
    }

    public void setPhase(ProcessPhase phase) {
        this.phase = phase;
    }

    public FileStatus[] getFileStatuses() {
        return fileStatuses;
    }

    public void setFileStatuses(FileStatus[] fileStatuses) {
        this.fileStatuses = fileStatuses;
    }

    public int getCommitFrequency() {
        return commitFrequency;
    }

    public void setCommitFrequency(int commitFrequency) {
        this.commitFrequency = commitFrequency;
    }

    public int getMaxErrors() {
        return maxErrors;
    }

    public void setMaxErrors(int maxErrors) {
        this.maxErrors = maxErrors;
    }

    public int getMaxRestarts() {
        return maxRestarts;
    }

    public void setMaxRestarts(int maxRestarts) {
        this.maxRestarts = maxRestarts;
    }

    public RestartMode getRestartMode() {
        return restartMode;
    }

    public void setRestartMode(RestartMode restartMode) {
        this.restartMode = restartMode;
    }

    /**
     * Checks if a checkpoint should be taken based on records processed.
     */
    public boolean shouldCheckpoint() {
        return recordsProcessed > 0 && recordsProcessed % commitFrequency == 0;
    }

    /**
     * Checks if the maximum error threshold has been exceeded.
     */
    public boolean hasExceededMaxErrors() {
        return recordsError >= maxErrors;
    }

    /**
     * Checks if the maximum restart count has been exceeded.
     */
    public boolean hasExceededMaxRestarts() {
        return restartCount >= maxRestarts;
    }

    /**
     * Checks if the process can be restarted.
     */
    public boolean canRestart() {
        return !hasExceededMaxRestarts() && 
               (status == CheckpointStatus.FAILED || status == CheckpointStatus.ACTIVE);
    }

    /**
     * Increments the records read counter.
     */
    public void incrementRecordsRead() {
        this.recordsRead++;
    }

    /**
     * Increments the records processed counter.
     */
    public void incrementRecordsProcessed() {
        this.recordsProcessed++;
    }

    /**
     * Increments the records error counter.
     */
    public void incrementRecordsError() {
        this.recordsError++;
    }

    /**
     * Generates the checkpoint record key.
     */
    public String getCheckpointKey() {
        StringBuilder key = new StringBuilder();
        key.append(String.format("%-8s", programId != null ? programId : ""));
        if (runDate != null) {
            key.append(String.format("%04d%02d%02d",
                runDate.getYear(),
                runDate.getMonthValue(),
                runDate.getDayOfMonth()));
        } else {
            key.append("        ");
        }
        return key.toString();
    }

    @Override
    public String toString() {
        return "CheckpointControl{" +
                "programId='" + programId + '\'' +
                ", runDate=" + runDate +
                ", status=" + status +
                ", recordsRead=" + recordsRead +
                ", recordsProcessed=" + recordsProcessed +
                ", recordsError=" + recordsError +
                ", phase=" + phase +
                ", restartMode=" + restartMode +
                '}';
    }
}
