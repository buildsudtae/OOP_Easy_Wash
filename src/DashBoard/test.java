package DashBoard;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class test {

    private static final String URL = "jdbc:mysql://localhost:3306/bookingdata";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    private test2Data data;

    public static Connection getConnection() {

        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println(e);
        }
        return connection;
    }

    public void readDataBase() {

        String query = "SELECT * FROM monthly_data";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("Name") + " " + rs.getString("Surname");
                String Date = rs.getString("DATE");
                Double income = rs.getDouble("Income");
                Double expense = rs.getDouble("Expense");

            }
        } catch (SQLException e) {
            System.out.println(e);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(test.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
