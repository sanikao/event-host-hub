package com.example.event_host_hub.model;

import java.util.Objects;

public class BookingRequest {
    private int id;
    private int hostId;
    private String clientName;
    private String clientPhone;
    private String eventDate;
    private String eventType;
    private String status = "PENDING";

    public BookingRequest() {
    }

    public BookingRequest(int id, int hostId, String clientName, String clientPhone,
                          String eventDate, String eventType, String status) {
        this.id = id;
        this.hostId = hostId;
        this.clientName = clientName;
        this.clientPhone = clientPhone;
        this.eventDate = eventDate;
        this.eventType = eventType;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHostId() { return hostId; }
    public void setHostId(int hostId) { this.hostId = hostId; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public String getClientPhone() { return clientPhone; }
    public void setClientPhone(String clientPhone) { this.clientPhone = clientPhone; }

    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Две заявки равны, если у них одинаковый id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingRequest)) return false;
        BookingRequest other = (BookingRequest) o;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "BookingRequest{id=" + id + ", hostId=" + hostId + ", client='" + clientName
                + "', date='" + eventDate + "', status='" + status + "'}";
    }
}
