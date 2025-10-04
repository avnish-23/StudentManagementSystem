import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final String url = "jdbc:mysql://localhost:3306/student";
    private static final String username = "root";
    private static final String password = "data@base123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Scanner sc = new Scanner(System.in);
            Connection connection = DriverManager.getConnection(url, username, password);
            while (true) {
                System.out.println("======MENU=======");
                System.out.println("1.Add Data ");
                System.out.println("2.Show Data ");
                System.out.println("3.Delete Data ");
                System.out.println("4.Update Data ");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1 -> addData(connection, sc);
                    case 2 -> showData(connection);
                    case 3 -> deleteData(connection, sc);
                    case 4 -> updateData(connection, sc);
                    case 5 -> {
                        System.out.println("Exiting program...");
                        connection.close();
                        System.exit(0);
                    }
                    default -> System.out.println("Wrong choice");


                }

            }


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    // Add Data
    static void addData(Connection connection, Scanner sc) {
        String query = "INSERT INTO user (name, email,gender,date_of_birth) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(query)) {

            while (true) {

                System.out.println("Enter user name ( For Stop enter exit):");
                String name = sc.nextLine();
                if (name.equalsIgnoreCase("exit")) {
                    break;
                }
                ps.setString(1, name);

                System.out.println("Enter e-mail id : ");
                ps.setString(2, sc.nextLine());
                System.out.println("Enter gender (Male/Female/Other): ");
                String gender;
                while (true) {
                    gender = sc.nextLine();
                    if (gender.equalsIgnoreCase("Male") ||
                            gender.equalsIgnoreCase("Female") ||
                            gender.equalsIgnoreCase("Other")) {
                        break;
                    } else {
                        System.out.println("Invalid input! Please enter Male, Female, or Other.");
                    }
                }

                ps.setString(3, gender);
                System.out.println("Enter date_of_birth (YYYY-MM-DD)");
                String date_of_birth = sc.nextLine();
                ps.setDate(4, java.sql.Date.valueOf(date_of_birth));

                int rowAffected = ps.executeUpdate();
                if (rowAffected > 0) {
                    System.out.println("Data insert Successfully !");
                } else {
                    System.out.println("Data not Affected");
                }


            }


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }


    // show  All data
    static void showData(Connection connection) {
        String query = "SELECT * FROM user";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            System.out.println("==User Table ==");


            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String gender = rs.getString("gender");
                    String date_of_birth = rs.getString("date_of_birth");
                    System.out.println("ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Email: " + email);
                    System.out.println("Gender: " + gender);
                    System.out.println("Date of birth: " + date_of_birth);

                }

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    // Delete Data from user
    static void deleteData(Connection connection, Scanner sc) {
        String query = "DELETE  FROM user WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            System.out.println("Enter user Id to delete ");
            int id = sc.nextInt();
            sc.nextLine();
            ps.setInt(1, id);
            int rowAffected = ps.executeUpdate();
            if (rowAffected > 0) {
                System.out.println("Data Deleted Successfully !");
            } else {
                System.out.println("NO user Found with id: " + id);
            }


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    // update Data
    static void updateData(Connection connection, Scanner sc) {
        String query = "UPDATE user SET name = ?, email = ?, gender= ?, date_of_birth=? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            System.out.print("Enter user id to update: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter new name:");
            String name = sc.nextLine();
            System.out.println("Enter new email:");
            String email = sc.nextLine();
            System.out.println("Enter gender (Male/Female/Other):  ");
            String gender;
            while (true) {
                gender = sc.nextLine();
                if (gender.equalsIgnoreCase("Male") ||
                        gender.equalsIgnoreCase("Female") ||
                        gender.equalsIgnoreCase("Other")) {
                    break;
                } else {
                    System.out.println("Invalid input! Please enter Male, Female, or Other.");
                }
            }
            System.out.println("Enter new date of birth");
            String date_of_birth = sc.nextLine();

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, gender);
            ps.setDate(4, java.sql.Date.valueOf(date_of_birth));
            ps.setInt(5, id);
            int rowAffected = ps.executeUpdate();
            if (rowAffected > 0) {
                System.out.println("Data updated Successfully !");
            } else {
                System.out.println("NO user Found with id: " + id);
            }


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


}