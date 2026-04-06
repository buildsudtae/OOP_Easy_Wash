package Data;

import attribute.user;
import com.mysql.cj.MysqlType;
import com.mysql.cj.jdbc.Blob;
import java.awt.image.VolatileImage;
import java.io.FileOutputStream;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Data {

    private user user;

    public Data(user user) {
        this.user = user;
    }

    public static boolean registerUser(String name, String username, String password, String phonenumber) {
        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            return false;
        }

        String query = "INSERT INTO customer (name, username, password,phonenumber) VALUES (?, ?, ?,?)";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, username);
            pstmt.setString(3, password);
            pstmt.setString(4, phonenumber);

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("Error inserting data: " + e.getMessage());
            return false;
        }
    }

    public static boolean loginUser(user user, String username, String password) {
        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            return false;
        }

        String query = "SELECT * FROM customer WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                user.setUsername(rs.getString("username"));
                user.setSurname(rs.getString("name"));
                user.setPhonenumber(rs.getString("phonenumber"));
                user.setPassword(password);
                if (rs.getBlob("propic") != null) {
                    Blob img = (Blob) rs.getBlob("propic");
                    byte[] n = img.getBytes(1, (int) img.length());
                    ImageIcon icon = new ImageIcon(n);
                    user.setPic(icon);
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return false;
    }

    public static boolean isUsername(String username) {
        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            System.err.println("Failed to connect to the database!");
            return false;
        }
        String query = "SELECT username FROM customer WHERE username = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "This username is already taken.", "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                } else {
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
            return false;
        }
    }
}
