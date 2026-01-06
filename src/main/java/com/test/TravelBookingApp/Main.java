package com.test.TravelBookingApp;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAOImpl userDao = new UserDAOImpl();
        TravelInfoDAOImpl travelDao = new TravelInfoDAOImpl();

        while (true) {
            System.out.println("\n=== Travel Booking App Menu ===");
            System.out.println("1. Add User");
            System.out.println("2. List Users");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Add Travel Info");
            System.out.println("6. List Travel Info");
            System.out.println("7. Update Travel Info");
            System.out.println("8. Delete Travel Info");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    User newUser = new User(name, email, phone);
                    userDao.addUser(newUser);
                    System.out.println("User added: " + newUser);
                    break;

                case 2:
                    List<User> users = userDao.getAllUsers();
                    System.out.println("=== Users List ===");
                    for (User u : users) {
                        System.out.println(u);
                    }
                    break;

                case 3:
                    System.out.print("Enter User ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = sc.nextLine();
                    System.out.print("Enter new phone: ");
                    String newPhone = sc.nextLine();
                    User updateUser = new User(updateId, newName, newEmail, newPhone);
                    userDao.updateUser(updateUser);
                    System.out.println("User updated: " + updateUser);
                    break;

                case 4:
                    System.out.print("Enter User ID to delete: ");
                    int deleteId = sc.nextInt();
                    userDao.deleteUser(deleteId);
                    System.out.println("User deleted with ID: " + deleteId);
                    break;

                case 5:
                    System.out.print("Enter User ID for booking: ");
                    int userId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter source: ");
                    String source = sc.nextLine();
                    System.out.print("Enter destination: ");
                    String destination = sc.nextLine();
                    System.out.print("Enter travel date (YYYY-MM-DD): ");
                    String dateStr = sc.nextLine();
                    Date travelDate = Date.valueOf(dateStr);
                    TravelInfo travel = new TravelInfo(userId, source, destination, travelDate);
                    travelDao.addTravelInfo(travel);
                    System.out.println("Travel info added: " + travel);
                    break;

                case 6:
                    List<TravelInfo> travels = travelDao.getAllTravelInfo();
                    System.out.println("=== Travel Info List ===");
                    for (TravelInfo t : travels) {
                        System.out.println(t);
                    }
                    break;

                case 7:
                    System.out.print("Enter Travel Info ID to update: ");
                    int travelId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new User ID: ");
                    int tUserId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new source: ");
                    String tSource = sc.nextLine();
                    System.out.print("Enter new destination: ");
                    String tDestination = sc.nextLine();
                    System.out.print("Enter new travel date (YYYY-MM-DD): ");
                    String tDateStr = sc.nextLine();
                    Date tTravelDate = Date.valueOf(tDateStr);
                    TravelInfo updateTravel = new TravelInfo(travelId, tUserId, tSource, tDestination, tTravelDate);
                    travelDao.updateTravelInfo(updateTravel);
                    System.out.println("Travel info updated: " + updateTravel);
                    break;

                case 8:
                    System.out.print("Enter Travel Info ID to delete: ");
                    int delTravelId = sc.nextInt();
                    travelDao.deleteTravelInfo(delTravelId);
                    System.out.println("Travel info deleted with ID: " + delTravelId);
                    break;

                case 9:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }
}
