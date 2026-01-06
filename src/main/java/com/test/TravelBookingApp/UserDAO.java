package com.test.TravelBookingApp;

import java.util.List;

public interface UserDAO {
    // Add a new user
    User addUser(User user);

    // Update an existing user
    User updateUser(User user);

    // Delete a user by ID
    void deleteUser(int id);

    // Get all users
    List<User> getAllUsers();
}
