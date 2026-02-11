package com.arnaud.onyx;

public class Reward {
    private String id;
    private String title;
    private String description;
    private String imageUrl;
    private int cost;
    private int phaseRequired;
    private boolean available;
    private String status; // For purchases/inventory

    public Reward() {} // Nécessaire pour Firebase

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getCost() { return cost; }
    public void setCost(int cost) { this.cost = cost; }

    public int getPhaseRequired() { return phaseRequired; }
    public void setPhaseRequired(int phaseRequired) { this.phaseRequired = phaseRequired; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
