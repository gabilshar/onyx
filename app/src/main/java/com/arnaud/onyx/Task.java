package com.arnaud.onyx;

import java.util.Date;
import java.util.List;

public class Task {
    private String id;
    private String title;
    private String description;
    private String assignedTo;
    private String status; // "TODO", "WAITING", "DONE", "FAILED", "IMPOSSIBLE"
    private String proofUrl;
    private String proofType; // "PHOTO", "GPS", "CHRONO", "TEXT", "NONE"
    private String proofText;
    private String impossibleReason;
    private String type; // "ROUTINE", "DEFI"
    private String icon; // "Goutte", "Haltère", etc.
    private int points;
    private int penaltyPoints;
    private int phase;
    private Date deadline;
    private Date visibleFrom;
    private boolean autoValidate;
    private List<Boolean> history; // Pour les ronds/croix (7 derniers jours)

    public Task() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getProofUrl() { return proofUrl; }
    public void setProofUrl(String proofUrl) { this.proofUrl = proofUrl; }

    public String getProofType() { return proofType; }
    public void setProofType(String proofType) { this.proofType = proofType; }

    public String getProofText() { return proofText; }
    public void setProofText(String proofText) { this.proofText = proofText; }

    public String getImpossibleReason() { return impossibleReason; }
    public void setImpossibleReason(String impossibleReason) { this.impossibleReason = impossibleReason; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    public int getPenaltyPoints() { return penaltyPoints; }
    public void setPenaltyPoints(int penaltyPoints) { this.penaltyPoints = penaltyPoints; }

    public int getPhase() { return phase; }
    public void setPhase(int phase) { this.phase = phase; }

    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public Date getVisibleFrom() { return visibleFrom; }
    public void setVisibleFrom(Date visibleFrom) { this.visibleFrom = visibleFrom; }

    public boolean isAutoValidate() { return autoValidate; }
    public void setAutoValidate(boolean autoValidate) { this.autoValidate = autoValidate; }

    public List<Boolean> getHistory() { return history; }
    public void setHistory(List<Boolean> history) { this.history = history; }
}
