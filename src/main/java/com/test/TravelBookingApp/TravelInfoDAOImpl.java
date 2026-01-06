package com.test.TravelBookingApp;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TravelInfoDAOImpl implements TravelInfoDAO {

    @Override
    public TravelInfo addTravelInfo(TravelInfo travelInfo) {
        String sql = "INSERT INTO travel_info (user_id, source, destination, travel_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, travelInfo.getUserId());
            ps.setString(2, travelInfo.getSource());
            ps.setString(3, travelInfo.getDestination());
            ps.setDate(4, travelInfo.getTravelDate());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        travelInfo.setId(rs.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return travelInfo;
    }

    @Override
    public TravelInfo updateTravelInfo(TravelInfo travelInfo) {
        String sql = "UPDATE travel_info SET user_id=?, source=?, destination=?, travel_date=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, travelInfo.getUserId());
            ps.setString(2, travelInfo.getSource());
            ps.setString(3, travelInfo.getDestination());
            ps.setDate(4, travelInfo.getTravelDate());
            ps.setInt(5, travelInfo.getId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                return travelInfo;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteTravelInfo(int id) {
        String sql = "DELETE FROM travel_info WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<TravelInfo> getAllTravelInfo() {
        List<TravelInfo> list = new ArrayList<>();
        String sql = "SELECT * FROM travel_info";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TravelInfo travelInfo = new TravelInfo(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDate("travel_date")
                );
                list.add(travelInfo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
