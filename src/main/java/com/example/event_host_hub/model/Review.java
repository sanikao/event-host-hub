package com.example.event_host_hub.model;

public class Review {
    private int id;
    private int hostId;
    private String authorName;
    private String eventType;
    private int rating;
    private String comment;

    public Review() {
    }

    public Review(int id, int hostId, String authorName, String eventType, int rating, String comment) {
        this.id = id;
        this.hostId = hostId;
        this.authorName = authorName;
        this.eventType = eventType;
        this.rating = rating;
        this.comment = comment;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHostId() { return hostId; }
    public void setHostId(int hostId) { this.hostId = hostId; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}