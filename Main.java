package hotel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
        System.out.println("===== ADMIN LOGIN =====");

        System.out.print("Enter Username: ");
        String username = sc.next();

        System.out.print("Enter Password: ");
        String password = sc.next();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid Username or Password!");
                return;
            }

            System.out.println("Login Successful!");
        }
        catch(Exception e)
        {
        	e.printStackTrace();
        	return;
        }
        while(true)
        {
            System.out.println("\n===== HOTEL MANAGEMENT MENU =====");
            System.out.println("1. Add Room");
            System.out.println("2. View Rooms");
            System.out.println("3. Add Customer");
            System.out.println("4. View Customers");
            System.out.println("5. Add Booking");
            System.out.println("6. View Bookings");
            System.out.println("7. Generate Bill");
            System.out.println("8. View Bills");
            System.out.println("9. Update Room");
            System.out.println("10. Delete Room");
            System.out.println("11. Search Customer");
            System.out.println("12. Check Room Availability");       
            System.out.println("13. Check-In");
            System.out.println("14. Check-Out");
            System.out.println("15. Update Payment Status");
            System.out.println("16. Print Recepit");
            System.out.println("17. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Room.addRoom();
                    break;
                case 2:
                    Room.viewRooms();
                    break;
                case 3:
                    Customer.addCustomer();
                    break;
                case 4:
                    Customer.viewCustomers();
                    break;

                case 5:
                	Booking.addBooking();
                	break;
                case 6:
                	Booking.viewBookings();
                	break;
                	
                case 7:
                     Bill.generateBill();
                     break;
                case 8:
                    Bill.viewBills();
                    break;
                case 9:
                    Room.updateRoom();
                    break;
                case 10:
                    Room.deleteRoom();
                    break;
                case 11:
                    Customer.searchCustomer();
                    break;
                case 12:
                    Room.checkRoomAvailability();
                    break;
                case 13:
                	Booking.checkIn();
                	break;
                case 14:
                	Booking.checkOut();
                	break;
                case 15:
                	Bill.updatePaymentStatus();
                	break;
                case 16:
                	Bill.printReceipt();
                	break;
                case 17:
                	System.out.println("Thank You!");
                	System.exit(0);
                	break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}