package com.simple.app;

import java.time.LocalDateTime;

public class Message {
    private String id;
    private String text;
    private LocalDateTime timestamp;

    public Message() {
    }

    public Message(String id, String text) {
        this.id = id;
        this.text = text;
        this.timestamp = LocalDateTime.now();
    }

    public Message(String id, String text, LocalDateTime timestamp) {
        this.id = id;
        this.text = text;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id='" + id + '\'' +
                ", text='" + text + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}