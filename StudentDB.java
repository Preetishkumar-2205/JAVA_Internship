import java.math.BigDecimal;
import java.sql.*;
import java.util.Scanner;

public class StudentDB {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String password = System.getenv("DB_PASSWORD"); // keeps password out of GitHub
        if (password == null) password = ask("MySQL password: ");

        try (Connection con = DriverManager.getConnection(URL, "root", password)) {
            while (true) {
                String c = ask("\n1.Add 2.View 3.Update 4.Delete 5.Pay fee 6.Exit: ");
                if (c.equals("6")) break;
                try {
                    switch (c) {
                        case "1":
                            run(con, "INSERT INTO students (roll, name) VALUES (?, ?)",
                                    askRoll(), ask("Name: "));
                            break;
                        case "2": view(con); break;
                        case "3":
                            int roll = askRoll();
                            run(con, "UPDATE students SET name = ? WHERE roll = ?",
                                    ask("New name: "), roll);
                            break;
                        case "4":
                            run(con, "DELETE FROM students WHERE roll = ?", askRoll());
                            break;
                        case "5": payFee(con); break;
                        default: System.out.println("Invalid choice");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number");
                }
            }
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }

    static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static int askRoll() {
        return Integer.parseInt(ask("Roll no: "));
    }

    static void run(Connection con, String sql, Object... values) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) ps.setObject(i + 1, values[i]);
            System.out.println(ps.executeUpdate() + " row(s) affected");
        }
    }

    static void view(Connection con) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students ORDER BY roll")) {
            while (rs.next()) {
                System.out.println(rs.getInt("roll") + " | " + rs.getString("name")
                        + " | " + rs.getBigDecimal("fee_paid"));
            }
        }
    }

    // Transaction: both statements succeed, or neither does
    static void payFee(Connection con) throws SQLException {
        int roll = askRoll();
        BigDecimal amount = new BigDecimal(ask("Amount: "));
        if (amount.signum() <= 0) {
            System.out.println("Amount must be positive");
            return;
        }
        con.setAutoCommit(false);
        try {
            run(con, "INSERT INTO payments (roll, amount) VALUES (?, ?)", roll, amount);
            run(con, "UPDATE students SET fee_paid = fee_paid + ? WHERE roll = ?", amount, roll);
            con.commit();
            System.out.println("Payment saved");
        } catch (SQLException e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }
}
