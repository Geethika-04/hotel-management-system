package hotel;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Customer {

    public static void addCustomer() {

        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            String sql = "INSERT INTO customer VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, phone);
            ps.setString(4, address);

            ps.executeUpdate();

            System.out.println("Customer Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void viewCustomers() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customer";

            java.sql.Statement st = con.createStatement();
            java.sql.ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----- CUSTOMER DETAILS -----");

            while (rs.next()) {
                System.out.println(
                    "Customer ID: " + rs.getInt("customer_id") +
                    " | Name: " + rs.getString("name") +
                    " | Phone: " + rs.getString("phone") +
                    " | Address: " + rs.getString("address")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void searchCustomer() {

        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM customer WHERE customer_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Customer ID : " + rs.getInt("customer_id"));
                System.out.println("Name        : " + rs.getString("name"));
                System.out.println("Phone       : " + rs.getString("phone"));
                System.out.println("Address     : " + rs.getString("address"));
            } else {
                System.out.println("Customer Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}