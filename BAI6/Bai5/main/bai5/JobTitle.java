package bai5;

import java.time.LocalDateTime;

public class JobTitle {

    private int jobTitleId;
    private String jobTitle;
    private String description;
    private String jobSpecFileName;
    private byte[] jobSpecContent;
    private long jobSpecSizeBytes;
    private String note;
    private LocalDateTime createdAt;

    public int getJobTitleId() {
        return jobTitleId;
    }

    public void setJobTitleId(int jobTitleId) {
        this.jobTitleId = jobTitleId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getJobSpecFileName() {
        return jobSpecFileName;
    }

    public void setJobSpecFileName(String jobSpecFileName) {
        this.jobSpecFileName = jobSpecFileName;
    }

    public byte[] getJobSpecContent() {
        return jobSpecContent;
    }

    public void setJobSpecContent(byte[] jobSpecContent) {
        this.jobSpecContent = jobSpecContent;
    }

    public long getJobSpecSizeBytes() {
        return jobSpecSizeBytes;
    }

    public void setJobSpecSizeBytes(long jobSpecSizeBytes) {
        this.jobSpecSizeBytes = jobSpecSizeBytes;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
