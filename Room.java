package hotel;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Room {

    public static void addRoom() {

        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Room ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Room Type: ");
            String type = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Status (Available/Booked): ");
            String status = sc.nextLine();

            String sql = "INSERT INTO room VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, type);
            ps.setDouble(3, price);
            ps.setString(4, status);

            ps.executeUpdate();

            System.out.println("Room Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


public static void viewRooms() {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM room";

        java.sql.Statement st = con.createStatement();
        java.sql.ResultSet rs = st.executeQuery(sql);

        System.out.println("\n----- ROOM DETAILS -----");

        while (rs.next()) {
            System.out.println(
                    "Room ID: " + rs.getInt("room_id") +
                    " | Type: " + rs.getString("room_type") +
                    " | Price: " + rs.getDouble("price") +
                    " | Status: " + rs.getString("status"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void deleteRoom() {

    try {

        Connection con = DBConnection.getConnection();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room ID : ");

        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM room WHERE room_id=?");

        ps.setInt(1, id);

        ps.executeUpdate();

        System.out.println("Room Deleted Successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public static void updateRoom() {
    try {
        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Room Type: ");
        String type = sc.nextLine();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter New Status: ");
        String status = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE room SET room_type=?, price=?, status=? WHERE room_id=?");

        ps.setString(1, type);
        ps.setDouble(2, price);
        ps.setString(3, status);
        ps.setInt(4, id);

        ps.executeUpdate();

        System.out.println("Room Updated Successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public static void checkRoomAvailability() {

    try {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM room WHERE status='Available'");

        System.out.println("----- Available Rooms -----");

        while (rs.next()) {
            System.out.println(
                "Room ID : " + rs.getInt("room_id") +
                " | Type : " + rs.getString("room_type") +
                " | Price : " + rs.getDouble("price") +
                " | Status : " + rs.getString("status")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}