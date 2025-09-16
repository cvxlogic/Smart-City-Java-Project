import java.sql.*;
import java.util.Scanner;

public class SmartCityApp {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection();
                Scanner sc = new Scanner(System.in)) {

            if (con == null) {
                System.out.println("❌ Connection failed");
                return;
            }

            boolean running = true;

            while (running) {
                System.out.println("\n===== Smart City Guide =====");
                System.out.println("1. Hotels");
                System.out.println("2. Hospitals");
                System.out.println("3. Restaurants");
                System.out.println("4. Transport");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                Statement stmt = con.createStatement();
                ResultSet rs;

                switch (choice) {
                    case 1:
                        System.out.println("\n🏨 Hotels in Smart City:");
                        rs = stmt.executeQuery("SELECT name, location, type FROM hotels");
                        while (rs.next()) {
                            Hotel h = new Hotel(rs.getString("name"),
                                    rs.getString("location"),
                                    rs.getString("type"));
                            h.display();
                        }
                        break;

                    case 2:
                        System.out.println("\n🏥 Hospitals in Smart City:");
                        rs = stmt.executeQuery("SELECT name, location, emergencyNo FROM hospitals");
                        while (rs.next()) {
                            Hospital h = new Hospital(rs.getString("name"),
                                    rs.getString("location"),
                                    rs.getString("emergencyNo"));
                            h.display();
                        }
                        break;

                    case 3:
                        System.out.println("\n🍽 Restaurants in Smart City:");
                        rs = stmt.executeQuery("SELECT name, location, foodType FROM restaurants");
                        while (rs.next()) {
                            Restaurant r = new Restaurant(rs.getString("name"),
                                    rs.getString("location"),
                                    rs.getString("foodType"));
                            r.display();
                        }
                        break;

                    case 4:
                        System.out.println("\n🚌 Transport in Smart City:");
                        rs = stmt.executeQuery("SELECT name, location, type FROM transport");
                        while (rs.next()) {
                            Transport t = new Transport(rs.getString("name"),
                                    rs.getString("location"),
                                    rs.getString("type"));
                            t.display();
                        }
                        break;

                    case 5:
                        running = false;
                        System.out.println("Exiting... 👋");
                        break;

                    default:
                        System.out.println("❌ Invalid choice! Try again.");
                        break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
