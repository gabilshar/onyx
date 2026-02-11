package com.arnaud.onyx;

public class Punishment {
    private String id;
    private String title;
    private String description;
    private String icon; // Icon name or URL
    private int intensity; // 1 to 5 (Crânes)
    private int pointMalus;
    private int durationMinutes; // -1 for indefinite
    private int phaseRequired;
    private boolean available;

    public Punishment() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public int getIntensity() { return intensity; }
    public void setIntensity(int intensity) { this.intensity = intensity; }

    public int getPointMalus() { return pointMalus; }
    public void setPointMalus(int pointMalus) { this.pointMalus = pointMalus; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public int getPhaseRequired() { return phaseRequired; }
    public void setPhaseRequired(int phaseRequired) { this.phaseRequired = phaseRequired; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
