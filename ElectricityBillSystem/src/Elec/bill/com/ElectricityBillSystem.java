package Elec.bill.com;

import java.sql.*;
import java.util.Scanner;

public class ElectricityBillSystem {
  static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Electricity Bill System ---");
            System.out.println("1 Add Customer");
            System.out.println("2 Generate Bill");
            System.out.println("3 View Bills");
            System.out.println("4 Pay Bill");
            System.out.println("5 Exit");
            System.out.print("Enter choice: ");
            
            choice = sc.nextInt(); 
            sc.nextLine(); 

            switch (choice) {
                case 1: addCustomer();
                break;
                case 2: generateBill(); 
                break;
                case 3: viewBills();
                break;
                case 4: payBill(); 
                break;
                case 5: System.out.println("Exiting.."); 
                break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/electricity_system", "root", "");
    }

    static void addCustomer() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Meter No: ");
            String mNo = sc.next();
            System.out.print("Enter Customer's Name: ");
            String name = sc.next();

            String sql = "INSERT INTO customers (meter_no, name) VALUES (?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, mNo);
            pst.setString(2, name);
            
            pst.executeUpdate();
            System.out.println("Customer Added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void generateBill() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Meter No: ");
            String mNo = sc.next();
            System.out.print("Enter Units: ");
            int units = sc.nextInt();

            double amount = units * 10.0; 
            System.out.println("Bill Amount: ₹" + amount);

            String sql = "INSERT INTO bills (meter_no, units, amount, status) VALUES (?, ?, ?, 'Unpaid')";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, mNo);
            pst.setInt(2, units);
            pst.setDouble(3, amount);
            
            pst.executeUpdate();
            System.out.println("Bill Saved.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void viewBills() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Meter No: ");
            String mNo = sc.next();

            String sql = "SELECT * FROM bills WHERE meter_no=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, mNo);
            
            ResultSet rs = pst.executeQuery();
            System.out.println("\n--- Bill Details ---");
            while (rs.next()) {
                System.out.println("Bill ID: "+rs.getInt("bill_id")+" | Units: "+rs.getInt("units")+" | Amount: ₹"+rs.getDouble("amount")+" | Status: "+rs.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void payBill() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Bill ID: ");
            int id = sc.nextInt();

            String sql="UPDATE bills SET status='Paid' WHERE bill_id=?";
            PreparedStatement pst=conn.prepareStatement(sql);
            pst.setInt(1, id);
            
            int rows=pst.executeUpdate();
            System.out.println(rows > 0 ? "Bill Paid." : "Bill ID not found.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}