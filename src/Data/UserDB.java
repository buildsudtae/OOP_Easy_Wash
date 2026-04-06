package Data;

import java.sql.*;
import java.util.Map;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import View.BookingDay;
import View.TimeBlock;
import java.awt.Component;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class UserDB {

    private static int index;

    public static void insertBookingData(Map<String, String> data, BookingDay bookingDay, String selectedServices) throws SQLException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        PreparedStatement preparedStatementBookingDetail = null;
        ResultSet generatedKeys = null;

        try {
            connection = DatabaseConnection.getConnection();

            // 1. Insert into bookingdetail
            String sqlBookingDetail = "INSERT INTO bookingdetail (date, nineHalf, nineAfterHalf, tenHalf, tenAfterHalf, elevenHalf, elevenAfterHalf, "
                    + "twelHalf, twelAfterHalf, thirdHalf, thirdAfterHalf, forthHalf, forthAfterHalf, fifthHaft, fifthAfterHalf) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            preparedStatementBookingDetail = connection.prepareStatement(sqlBookingDetail, Statement.RETURN_GENERATED_KEYS);

            // Get selected time blocks from BookingDayView
            int[] timeBlocks = new int[14];
            for (int i = 0; i < 14; i++) {
                Component component = bookingDay.getPnTimes().getComponent(i);
                if (component instanceof TimeBlock) {
                    TimeBlock timeBlock = (TimeBlock) component;
                    timeBlocks[i] = timeBlock.isSelected() ? 1 : 0;
                }
            }

            // Set values for bookingdetail
            preparedStatementBookingDetail.setString(1, String.format("%04d-%02d-%02d", bookingDay.getYear(), bookingDay.getMonth() + 1, bookingDay.getDay()));
            for (int i = 0; i < 14; i++) {
                preparedStatementBookingDetail.setInt(i + 2, timeBlocks[i]);
            }
            preparedStatementBookingDetail.executeUpdate();

            // Get generated bookingID
            generatedKeys = preparedStatementBookingDetail.getGeneratedKeys();
            int bookingID = 0;
            if (generatedKeys.next()) {
                bookingID = generatedKeys.getInt(1);
                UserDB.index = bookingID;
            }

            // 2. Insert into customerdetail
            String sqlCustomerDetail = "INSERT INTO customerdetail (bookingID, name, phone, brand, license, pickup, time, price, services) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sqlCustomerDetail);

            preparedStatement.setInt(1, bookingID); // Set bookingID
            preparedStatement.setString(2, data.get("name"));
            preparedStatement.setString(3, data.get("phone"));
            preparedStatement.setString(4, data.get("brand"));
            preparedStatement.setString(5, data.get("license"));
            preparedStatement.setString(6, data.get("pickup"));
            preparedStatement.setString(7, data.get("time"));
            preparedStatement.setString(8, data.get("price"));
            preparedStatement.setString(9, selectedServices);

            preparedStatement.executeUpdate();

        } finally {
            if (preparedStatement != null) {
                preparedStatement.close();
            }
            if (preparedStatementBookingDetail != null) {
                preparedStatementBookingDetail.close();
            }
            if (generatedKeys != null) {
                generatedKeys.close();
            }
            DatabaseConnection.closeConnection(connection);
        }
    }

    public static int[] getDateFromBookingDetail(int bookingId) throws SQLException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        int[] date = new int[3]; // [year, month, day]

        try {
            connection = DatabaseConnection.getConnection();
            String sql = "SELECT YEAR(date), MONTH(date), DAY(date) FROM bookingdetail WHERE bookingID = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, bookingId);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                date[0] = resultSet.getInt(1); // year
                date[1] = resultSet.getInt(2); // month
                date[2] = resultSet.getInt(3); // day
            }
        } finally {
            if (resultSet != null) {
                resultSet.close();
            }
            if (preparedStatement != null) {
                preparedStatement.close();
            }
            DatabaseConnection.closeConnection(connection);
        }
        return date;
    }

    public static boolean checkBookingExists(String selectedDate) throws SQLException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        boolean exists = false;

        try {
            connection = DatabaseConnection.getConnection();
            String sql = "SELECT COUNT(*) FROM bookingdetail WHERE date = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, selectedDate);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next() && resultSet.getInt(1) > 0) {
                exists = true;
            }
        } finally {
            if (resultSet != null) {
                resultSet.close();
            }
            if (preparedStatement != null) {
                preparedStatement.close();
            }
            DatabaseConnection.closeConnection(connection);
        }
        return exists;
    }

    public static ArrayList<Integer> getBookingDetails(String selectedDate) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        ArrayList<Integer> bookedTimeBlocks = new ArrayList<>(Collections.nCopies(14, 0));

        try {
            connection = DatabaseConnection.getConnection();
            String sql = "SELECT nineHalf, nineAfterHalf, tenHalf, tenAfterHalf, elevenHalf, elevenAfterHalf, "
                    + "twelHalf, twelAfterHalf, thirdHalf, thirdAfterHalf, forthHalf, forthAfterHalf, "
                    + "fifthHaft, fifthAfterHalf FROM bookingdetail WHERE DATE_FORMAT(date, '%Y-%m-%d') = ?";
            statement = connection.prepareStatement(sql);
            statement.setString(1, selectedDate);
            resultSet = statement.executeQuery();

            while (resultSet.next()) {
                for (int i = 0; i < 14; i++) {
                    bookedTimeBlocks.set(i, bookedTimeBlocks.get(i) | resultSet.getInt(i + 1));
                }
            }
        } finally {
            if (resultSet != null) {
                resultSet.close();
            }
            if (statement != null) {
                statement.close();
            }
            DatabaseConnection.closeConnection(connection);
        }

        return bookedTimeBlocks;
    }

    public static int getIndex() {
        return index;
    }

    public static void setIndex(int aIndex) {
        index = aIndex;
    }

}
