package com.arnaud.onyx;

import com.google.firebase.firestore.ServerTimestamp;
import java.util.Date;

public class ChatMessage {
    private String id;
    private String senderId;
    private String text;
    private String mediaUrl;
    private String type; // "TEXT", "IMAGE", "VIDEO", "AUDIO", "SYSTEM"
    private String status; // "SENT", "DELIVERED", "READ"
    @ServerTimestamp
    private Date timestamp;

    public ChatMessage() {}

    public ChatMessage(String senderId, String text, String type) {
        this.senderId = senderId;
        this.text = text;
        this.type = type;
        this.status = "SENT";
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}
