//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import com.campus.servlet.DBConnection;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        while(true) {

            System.out.println("CAMPUS LOST & FOUND PORTAL");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Report Item");
            System.out.println("4. View All Items");
            System.out.println("5. Search Item");
            System.out.println("6. View Lost Items");
            System.out.println("7. View Found Items");
            System.out.println("8. Update Item");
            System.out.println("9. Delete Item");
            System.out.println("10. Exit");


            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                System.out.print("Enter your email: ");
                String email = sc.nextLine();

                System.out.print("Enter your password: ");
                String password = sc.nextLine();

                System.out.print("Enter your phone: ");
                String phone = sc.nextLine();

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "INSERT INTO user (name, email, password, phone) VALUES (?, ?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, password);
                    ps.setString(4, phone);

                    ps.executeUpdate();

                    System.out.println("Registration Successful!");

                    con.close();

                } catch (Exception e) {
                    System.out.println("Registration Failed!");
                    e.printStackTrace();
                }

            } else if (choice == 2) {

                System.out.print("Enter your email: ");
                String email = sc.nextLine();

                System.out.print("Enter your password: ");
                String password = sc.nextLine();

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM user  WHERE email = ? AND password = ?";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, email);
                    ps.setString(2, password);

                    var rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println("Login Successful!");
                        System.out.println("Welcome " + rs.getString("name"));
                    } else {
                        System.out.println("Invalid Email or Password!");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Login Failed!");
                    e.printStackTrace();
                }

            } else if (choice == 3) {

                System.out.print("Enter your registered email: ");
                String email = sc.nextLine();

                System.out.print("Enter item name: ");
                String itemName = sc.nextLine();

                System.out.print("Enter description: ");
                String description = sc.nextLine();

                System.out.print("Enter category: ");
                String category = sc.nextLine();

                System.out.print("Enter status (Lost/Found): ");
                String status = sc.nextLine();

                System.out.print("Enter location: ");
                String location = sc.nextLine();

                try {
                    Connection con = DBConnection.getConnection();

                    String userQuery = "SELECT user_id FROM user WHERE email = ?";
                    PreparedStatement userPs = con.prepareStatement(userQuery);
                    userPs.setString(1, email);

                    var rs = userPs.executeQuery();

                    if (rs.next()) {

                        int userId = rs.getInt("user_id");

                        String query = "INSERT INTO items (user_id, item_name, description, category, item_status, location, date_reported) VALUES (?, ?, ?, ?, ?, ?, CURDATE())";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setInt(1, userId);
                        ps.setString(2, itemName);
                        ps.setString(3, description);
                        ps.setString(4, category);
                        ps.setString(5, status);
                        ps.setString(6, location);

                        ps.executeUpdate();

                        System.out.println("Item Reported Successfully!");

                    } else {
                        System.out.println("User not found! Please register first.");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Item Reporting Failed!");
                    e.printStackTrace();
                }

            } else if (choice == 4) {

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM items";

                    PreparedStatement ps = con.prepareStatement(query);

                    var rs = ps.executeQuery();

                    System.out.println("\n--- LOST & FOUND ITEMS ---");

                    while (rs.next()) {

                        System.out.println("Item ID: " + rs.getInt("item_id"));
                        System.out.println("Item Name: " + rs.getString("item_name"));
                        System.out.println("Description: " + rs.getString("description"));
                        System.out.println("Category: " + rs.getString("category"));
                        System.out.println("Status: " + rs.getString("item_status"));
                        System.out.println("Location: " + rs.getString("location"));
                        System.out.println("-------------------------");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Unable to View Items!");
                    e.printStackTrace();
                }
            } else if (choice == 5) {

                System.out.print("Enter item name to search: ");
                String searchName = sc.nextLine();

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM items WHERE item_name LIKE ?";

                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setString(1, "%" + searchName + "%");

                    var rs = ps.executeQuery();

                    boolean found = false;

                    while (rs.next()) {
                        found = true;

                        System.out.println("Item ID: " + rs.getInt("item_id"));
                        System.out.println("Item Name: " + rs.getString("item_name"));
                        System.out.println("Description: " + rs.getString("description"));
                        System.out.println("Category: " + rs.getString("category"));
                        System.out.println("Status: " + rs.getString("item_status"));
                        System.out.println("Location: " + rs.getString("location"));
                        System.out.println("----------------------");
                    }

                    if (!found) {
                        System.out.println("Item Not Found!");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Search Failed!");
                    e.printStackTrace();
                }
            } else if (choice == 6) {

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM items WHERE item_status = 'Lost'";

                    PreparedStatement ps = con.prepareStatement(query);

                    var rs = ps.executeQuery();

                    System.out.println("--- LOST ITEMS ---");

                    while (rs.next()) {

                        System.out.println("Item ID: " + rs.getInt("item_id"));
                        System.out.println("Item Name: " + rs.getString("item_name"));
                        System.out.println("Description: " + rs.getString("description"));
                        System.out.println("Location: " + rs.getString("location"));
                        System.out.println("------------------");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Unable to View Lost Items!");
                    e.printStackTrace();
                }
            } else if (choice == 7) {

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM items WHERE item_status = 'Found'";

                    PreparedStatement ps = con.prepareStatement(query);

                    var rs = ps.executeQuery();

                    System.out.println("--- FOUND ITEMS ---");

                    while (rs.next()) {

                        System.out.println("Item ID: " + rs.getInt("item_id"));
                        System.out.println("Item Name: " + rs.getString("item_name"));
                        System.out.println("Description: " + rs.getString("description"));
                        System.out.println("Location: " + rs.getString("location"));
                        System.out.println("------------------");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Unable to View Found Items!");
                    e.printStackTrace();
                }
            } else if (choice == 8) {

                System.out.print("Enter Item ID to update: ");
                int itemId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter new item name: ");
                String itemName = sc.nextLine();

                System.out.print("Enter new description: ");
                String description = sc.nextLine();

                System.out.print("Enter new category: ");
                String category = sc.nextLine();

                System.out.print("Enter new status (Lost/Found): ");
                String status = sc.nextLine();

                System.out.print("Enter new location: ");
                String location = sc.nextLine();

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "UPDATE items SET item_name=?, description=?, category=?, item_status=?, location=? WHERE item_id=?";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, itemName);
                    ps.setString(2, description);
                    ps.setString(3, category);
                    ps.setString(4, status);
                    ps.setString(5, location);
                    ps.setInt(6, itemId);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Item Updated Successfully!");
                    } else {
                        System.out.println("Item ID Not Found!");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Update Failed!");
                    e.printStackTrace();
                }
            } else if (choice == 9) {

                System.out.print("Enter Item ID to delete: ");
                int itemId = sc.nextInt();

                try {
                    Connection con = DBConnection.getConnection();

                    String query = "DELETE FROM items WHERE item_id = ?";

                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1, itemId);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Item Deleted Successfully!");
                    } else {
                        System.out.println("Item ID Not Found!");
                    }

                    con.close();

                } catch (Exception e) {
                    System.out.println("Delete Failed!");
                    e.printStackTrace();
                }
            } else if (choice == 10) {
                System.out.println("Thank you for using Campus Lost & Found Portal!");
                break;
            } else {
                System.out.println("Invalid Choice!");
            }
        }
            sc.close();
        }
    }

