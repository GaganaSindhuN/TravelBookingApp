package com.test.TravelBookingApp;

import java.sql.Date;

public class TravelInfo {
    private int id;
    private int userId;
    private String source;
    private String destination;
    private Date travelDate;

    public TravelInfo() {}

    public TravelInfo(int id, int userId, String source, String destination, Date travelDate) {
        this.id = id;
        this.userId = userId;
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
    }

    public TravelInfo(int userId, String source, String destination, Date travelDate) {
        this.userId = userId;
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(Date travelDate) {
        this.travelDate = travelDate;
    }

    @Override
    public String toString() {
        return "TravelInfo [id=" + id + ", userId=" + userId + ", source=" + source +
               ", destination=" + destination + ", travelDate=" + travelDate + "]";
    }
}
