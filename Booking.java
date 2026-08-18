package hotel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Booking {

    public static void addBooking() {

        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Booking ID: ");
            int bookingId = sc.nextInt();

            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();

            System.out.print("Enter Room ID: ");
            int roomId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
            String checkIn = sc.nextLine();

            System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
            String checkOut = sc.nextLine();

            String sql = "INSERT INTO booking VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ps.setInt(2, customerId);
            ps.setInt(3, roomId);
            ps.setString(4, checkIn);
            ps.setString(5, checkOut);
            ps.executeUpdate();
            PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE room SET status='Booked' WHERE room_id=?");

            ps2.setInt(1, roomId);
            ps2.executeUpdate();

            System.out.println("Booking Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void viewBookings() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM booking";

            java.sql.Statement st = con.createStatement();
            java.sql.ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----- BOOKING DETAILS -----");

            while (rs.next()) {

                System.out.println(
                    "Booking ID: " + rs.getInt("booking_id") +
                    " | Customer ID: " + rs.getInt("customer_id") +
                    " | Room ID: " + rs.getInt("room_id") +
                    " | Check-In: " + rs.getDate("check_in") +
                    " | Check-Out: " + rs.getDate("check_out")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void checkIn() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bookings SET checkin_date = CURDATE() WHERE booking_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Check-In Successful!");
            } else {
                System.out.println("Booking ID Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void checkOut() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bookings SET checkout_date = CURDATE() WHERE booking_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                String updateRoom = "UPDATE rooms r JOIN bookings b ON r.room_no = b.room_no "
                        + "SET r.status='Available' WHERE b.booking_id=?";

                PreparedStatement ps2 = con.prepareStatement(updateRoom);
                ps2.setInt(1, bookingId);
                ps2.executeUpdate();

                System.out.println("Check-Out Successful!");
            } else {
                System.out.println("Booking ID Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
