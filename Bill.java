package hotel;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Bill {

    public static void generateBill() {

        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Bill ID: ");
            int billId = sc.nextInt();

            System.out.print("Enter Booking ID: ");
            int bookingId = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            String sql = "INSERT INTO bill VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, billId);
            ps.setInt(2, bookingId);
            ps.setDouble(3, amount);

            ps.executeUpdate();

            System.out.println("Bill Generated Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void viewBills() {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM bill");

            while (rs.next()) {

                System.out.println(
                        "Bill ID : " + rs.getInt("bill_id") +
                        " Booking ID : " + rs.getInt("booking_id") +
                        " Amount : " + rs.getDouble("amount"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void updatePaymentStatus() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bill ID: ");
        int billId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Payment Status (Paid/Pending): ");
        String status = sc.nextLine();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bills SET payment_status=? WHERE bill_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, billId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Payment Status Updated Successfully!");
            else
                System.out.println("Bill ID Not Found!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void printReceipt() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bill ID: ");
        int billId = sc.nextInt();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bill WHERE bill_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, billId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n==================================");
                System.out.println("      HOTEL MANAGEMENT SYSTEM");
                System.out.println("==================================");

                System.out.println("Bill ID         : " + rs.getInt("bill_id"));
                System.out.println("Booking ID         : " + rs.getInt("booking_id"));
                System.out.println("Total Amount    : ₹" + rs.getDouble("amount"));
                System.out.println("Payment Status  : " + rs.getString("payment_status"));

                System.out.println("==================================");
                System.out.println("      Thank You! Visit Again");
                System.out.println("==================================");

            } else {

                System.out.println("Bill Not Found!");

            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}