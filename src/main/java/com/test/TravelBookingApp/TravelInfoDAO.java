package com.test.TravelBookingApp;

import java.util.List;

public interface TravelInfoDAO {
    // Add new travel info
    TravelInfo addTravelInfo(TravelInfo travelInfo);

    // Update travel info
    TravelInfo updateTravelInfo(TravelInfo travelInfo);

    // Delete travel info by ID
    void deleteTravelInfo(int id);

    // Get all travel info
    List<TravelInfo> getAllTravelInfo();
}
