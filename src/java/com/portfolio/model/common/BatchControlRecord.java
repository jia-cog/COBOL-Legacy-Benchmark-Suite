package com.portfolio.model.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Java POJO representing the Batch Control Record.
 * Maps to COBOL copybook: BCHCTL.cpy
 * 
 * Used for job-level control and process sequencing.
 * Works with CheckpointControl for program-level checkpointing.
 * 
 * COBOL Field Mapping:
 * - BCT-KEY
 *   - BCT-JOB-NAME: PIC X(8) -> jobName
 *   - BCT-PROCESS-DATE: PIC X(8) -> processDate (YYYYMMDD)
 *   - BCT-SEQUENCE-NO: PIC 9(4) -> sequenceNumber
 * - BCT-DATA
 *   - BCT-STATUS: PIC X(1) -> status (R=Ready, A=Active, W=Waiting, D=Done, E=Error)
 *   - BCT-PROCESS-CONTROL
 *     - BCT-STEP-NAME: PIC X(8) -> stepName
 *     - BCT-PROGRAM-NAME: PIC X(8) -> programName
 *     - BCT-START-TIME: PIC X(8) -> startTime
 *     - BCT-END-TIME: PIC X(8) -> endTime
 *   - BCT-DEPENDENCIES
 *     - BCT-PREREQ-COUNT: PIC 9(2) COMP -> prerequisiteCount
 *     - BCT-PREREQ-JOBS: OCCURS 10 TIMES -> prerequisites
 *   - BCT-RETURN-INFO
 *     - BCT-RETURN-CODE: PIC S9(4) COMP -> returnCode
 *     - BCT-ERROR-DESC: PIC X(80) -> errorDescription
 * - BCT-STATISTICS
 *   - BCT-RESTART-COUNT: PIC 9(2) COMP -> restartCount
 *   - BCT-ATTEMPT-TS: PIC X(26) -> attemptTimestamp
 *   - BCT-COMPLETE-TS: PIC X(26) -> completeTimestamp
 * - BCT-FILLER: PIC X(50) -> (reserved)
 */
public class BatchControlRecord {

    // Key fields (BCT-KEY)
    private String jobName;              // BCT-JOB-NAME: PIC X(8)
    private LocalDate processDate;       // BCT-PROCESS-DATE: PIC X(8)
    private int sequenceNumber;          // BCT-SEQUENCE-NO: PIC 9(4)

    // Status field
    private BatchStatus status;          // BCT-STATUS: PIC X(1)

    // Process control fields (BCT-PROCESS-CONTROL)
    private String stepName;             // BCT-STEP-NAME: PIC X(8)
    private String programName;          // BCT-PROGRAM-NAME: PIC X(8)
    private LocalTime startTime;         // BCT-START-TIME: PIC X(8)
    private LocalTime endTime;           // BCT-END-TIME: PIC X(8)

    // Dependencies (BCT-DEPENDENCIES)
    private int prerequisiteCount;       // BCT-PREREQ-COUNT: PIC 9(2) COMP
    private PrerequisiteJob[] prerequisites;  // BCT-PREREQ-JOBS OCCURS 10 TIMES

    // Return info (BCT-RETURN-INFO)
    private int returnCode;              // BCT-RETURN-CODE: PIC S9(4) COMP
    private String errorDescription;     // BCT-ERROR-DESC: PIC X(80)

    // Statistics (BCT-STATISTICS)
    private int restartCount;            // BCT-RESTART-COUNT: PIC 9(2) COMP
    private LocalDateTime attemptTimestamp;   // BCT-ATTEMPT-TS: PIC X(26)
    private LocalDateTime completeTimestamp;  // BCT-COMPLETE-TS: PIC X(26)

    /**
     * Batch status codes matching COBOL 88-level conditions.
     */
    public enum BatchStatus {
        READY('R'),    // BCT-STATUS-READY
        ACTIVE('A'),   // BCT-STATUS-ACTIVE
        WAITING('W'),  // BCT-STATUS-WAITING
        DONE('D'),     // BCT-STATUS-DONE
        ERROR('E');    // BCT-STATUS-ERROR

        private final char code;

        BatchStatus(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static BatchStatus fromCode(char code) {
            for (BatchStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown batch status code: " + code);
        }
    }

    /**
     * Prerequisite job structure matching BCT-PREREQ-JOBS.
     */
    public static class PrerequisiteJob {
        private String jobName;          // BCT-PREREQ-NAME: PIC X(8)
        private int sequenceNumber;      // BCT-PREREQ-SEQ: PIC 9(4)
        private int returnCode;          // BCT-PREREQ-RC: PIC S9(4) COMP

        public PrerequisiteJob() {
        }

        public PrerequisiteJob(String jobName, int sequenceNumber) {
            this.jobName = jobName;
            this.sequenceNumber = sequenceNumber;
        }

        public String getJobName() {
            return jobName;
        }

        public void setJobName(String jobName) {
            this.jobName = jobName;
        }

        public int getSequenceNumber() {
            return sequenceNumber;
        }

        public void setSequenceNumber(int sequenceNumber) {
            this.sequenceNumber = sequenceNumber;
        }

        public int getReturnCode() {
            return returnCode;
        }

        public void setReturnCode(int returnCode) {
            this.returnCode = returnCode;
        }

        public boolean isSuccessful() {
            return returnCode == 0 || returnCode == 4;
        }
    }

    // Constructors
    public BatchControlRecord() {
        this.prerequisites = new PrerequisiteJob[10];
    }

    public BatchControlRecord(String jobName, LocalDate processDate, int sequenceNumber) {
        this();
        this.jobName = jobName;
        this.processDate = processDate;
        this.sequenceNumber = sequenceNumber;
    }

    // Getters and Setters
    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public LocalDate getProcessDate() {
        return processDate;
    }

    public void setProcessDate(LocalDate processDate) {
        this.processDate = processDate;
    }

    public int getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(int sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public BatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchStatus status) {
        this.status = status;
    }

    public String getStepName() {
        return stepName;
    }

    public void setStepName(String stepName) {
        this.stepName = stepName;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public int getPrerequisiteCount() {
        return prerequisiteCount;
    }

    public void setPrerequisiteCount(int prerequisiteCount) {
        this.prerequisiteCount = prerequisiteCount;
    }

    public PrerequisiteJob[] getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(PrerequisiteJob[] prerequisites) {
        this.prerequisites = prerequisites;
    }

    public int getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(int returnCode) {
        this.returnCode = returnCode;
    }

    public String getErrorDescription() {
        return errorDescription;
    }

    public void setErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }

    public int getRestartCount() {
        return restartCount;
    }

    public void setRestartCount(int restartCount) {
        this.restartCount = restartCount;
    }

    public LocalDateTime getAttemptTimestamp() {
        return attemptTimestamp;
    }

    public void setAttemptTimestamp(LocalDateTime attemptTimestamp) {
        this.attemptTimestamp = attemptTimestamp;
    }

    public LocalDateTime getCompleteTimestamp() {
        return completeTimestamp;
    }

    public void setCompleteTimestamp(LocalDateTime completeTimestamp) {
        this.completeTimestamp = completeTimestamp;
    }

    /**
     * Checks if all prerequisites are satisfied.
     */
    public boolean arePrerequisitesSatisfied() {
        for (int i = 0; i < prerequisiteCount; i++) {
            if (prerequisites[i] != null && !prerequisites[i].isSuccessful()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if the job completed successfully.
     */
    public boolean isSuccessful() {
        return status == BatchStatus.DONE && (returnCode == 0 || returnCode == 4);
    }

    /**
     * Generates the composite key for this record.
     */
    public String getCompositeKey() {
        StringBuilder key = new StringBuilder();
        key.append(String.format("%-8s", jobName != null ? jobName : ""));
        if (processDate != null) {
            key.append(String.format("%04d%02d%02d",
                processDate.getYear(),
                processDate.getMonthValue(),
                processDate.getDayOfMonth()));
        } else {
            key.append("        ");
        }
        key.append(String.format("%04d", sequenceNumber));
        return key.toString();
    }

    @Override
    public String toString() {
        return "BatchControlRecord{" +
                "jobName='" + jobName + '\'' +
                ", processDate=" + processDate +
                ", sequenceNumber=" + sequenceNumber +
                ", status=" + status +
                ", programName='" + programName + '\'' +
                ", returnCode=" + returnCode +
                '}';
    }
}
