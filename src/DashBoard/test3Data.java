package DashBoard;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class test3Data {

    private test2Data data;
    private ArrayList<test2Data> arrayList = new ArrayList<>();
    private ArrayList<freq> arrayListFreq = new ArrayList<>();

    private String timeserviceschedule;

    private freq freqs;

    public test3Data() {
        addData();
    }

    public void addData() {

        // show time available
        Map<String, String> timeSlots = new LinkedHashMap<>();

        timeSlots.put("nineHalf", "09:00 - 09:30");
        timeSlots.put("nineAfterHalf", "09:30 - 10:00");
        timeSlots.put("tenHalf", "10:00 - 10:30");
        timeSlots.put("tenAfterHalf", "10:30 - 11:00");
        timeSlots.put("elevenHalf", "11:00 - 11:30");
        timeSlots.put("elevenAfterHalf", "11:30 - 12:00");
        timeSlots.put("twelHalf", "12:00 - 12:30");
        timeSlots.put("twelAfterHalf", "12:30 - 13:00");
        timeSlots.put("thirdHalf", "13:00 - 13:30");
        timeSlots.put("thirdAfterHalf", "13:30 - 14:00");
        timeSlots.put("forthHalf", "14:00 - 14:30");
        timeSlots.put("forthAfterHalf", "14:30 - 15:00");
        timeSlots.put("fifthHaft", "15:00 - 15:30");
        timeSlots.put("fifthAfterHalf", "15:30 - 16:00");

        String query = "SELECT b.*, c.*, DATE_FORMAT(c.pickup, '%M') AS month_name "
                + "FROM bookingdetail b "
                + "JOIN bookingdata.customerdetail c ON b.bookingID = c.bookingID";

        try (Connection connection = test.getConnection(); Statement statement = connection.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                ArrayList<String> availableTimes = new ArrayList<>();

                for (String column : timeSlots.keySet()) {
                    if (resultSet.getInt(column) == 1) {
                        availableTimes.add(timeSlots.get(column));
                    }
                }

                if (!availableTimes.isEmpty()) {
                    String startTime = availableTimes.getFirst().split(" - ")[0];
                    String endTime = availableTimes.getLast().split(" - ")[1];
                    timeserviceschedule = startTime + " - " + endTime;
                }

                String name = resultSet.getString("name");
                String date = resultSet.getString("pickup");
                String monthName = resultSet.getString("month_name");
                int id = resultSet.getInt("bookingID");
                double income = resultSet.getDouble("price");
                String service = resultSet.getString("services");

                String phonenoTSub = resultSet.getString("phone");
                String phone = phonenoTSub;
                String license = resultSet.getString("license");
                String brand = resultSet.getString("brand");

                test2Data data = new test2Data(id, date, name, phone, license, brand, income, 0, monthName, service, timeserviceschedule);

                arrayList.add(data);
            }

        } catch (SQLException ex) {
            Logger.getLogger(test3Data.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void addDataFreq() {
        String query = "SELECT \n"
                + "    DATE(DATE) AS Date, \n"
                + "    COUNT(*) AS CountDate\n"
                + "FROM \n"
                + "    monthly_data\n"
                + "GROUP BY \n"
                + "    DATE(DATE)  \n"
                + "ORDER BY \n"
                + "    Date;";

        try (Connection connection = test.getConnection(); Statement statement = connection.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {

                String datewithouttime = resultSet.getString("Date");
                int frequency = resultSet.getInt("CountDate");

                freqs = new freq(datewithouttime, frequency);

                arrayListFreq.add(freqs);
                System.out.println(freqs.toString());
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public ArrayList<test2Data> getDataList() {
        return arrayList;
    }

    public ArrayList<freq> getDataListFreq() {
        return arrayListFreq;
    }

    public static void main(String[] args) {

        new test3Data();
    }
}
