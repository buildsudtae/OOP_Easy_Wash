package Controller;

import Data.UserDB;
import Model.*;
import View.*;
import Controller.*;
import DashBoard.Dashboard;
import DashBoard.test3Data;
import Data.DatabaseConnection;
import Profile.Profile;
import attribute.Booking;
import attribute.BookingImp;
import attribute.user;
import com.sun.java.accessibility.util.GUIInitializedListener;
import java.awt.Component;
import java.awt.event.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import java.sql.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DetailController implements ActionListener, MouseListener {

    private DetailCustomer view;
    private UserDB userDB;
    private boolean messageShown = false;
    private Dashboard d = Dashboard.getInstance();
    private Profile p;
    private user currentUser = user.getLoggedInUser();

    public DetailController(DetailCustomer view, Dashboard d) {

        this.view = view;
        this.d = d;
        refreshDashBoard();
    }

    public void refreshDashBoard() {

        if (d != null) {
            d.setDatas(new test3Data());
            d.refreshUI();
            d.revalidate();
            d.repaint();
            if (currentUser != null) {
                p = p.getInstance(currentUser);
                p.setTable(currentUser);
                p.revalidate();
                p.repaint();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Confirm")) {
            if (validateInput()) {
                Booking booking = getInputData();
                if (booking != null) {
                    try {
                        insertDataToMySQL(booking);
                        JOptionPane.showMessageDialog(view, "Data inserted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        view.dispose();
                        refreshDashBoard();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(view, "Error inserting data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } else if (e.getActionCommand().equals("+")) {
            if (!messageShown) {
                JOptionPane.showMessageDialog(view, "3 images of your cars", "Picture", JOptionPane.INFORMATION_MESSAGE);
                messageShown = true;
            }
            view.chooseImages();
        } else {
            view.removeSelectedFile();
        }
    }

    public boolean validateInput() {
        if (view.getTxName().getText().trim().isEmpty()
                || view.getTxPhone().getText().trim().isEmpty()
                || view.getTxLicense().getText().trim().isEmpty()
                || view.getTxBrand().getText().trim().isEmpty()
                || view.getTxPickup().getText().trim().isEmpty()
                || view.getTxTime().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please fill in all required fields.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public Booking getInputData() {
        String name = view.getTxName().getText();
        String phone = view.getTxPhone().getText();
        String license = view.getTxLicense().getText();
        String brand = view.getTxBrand().getText();
        String pickup = view.getTxPickup().getText();
        String time = view.getTxTime().getText();
        String process = view.getTxProcess().getText();
        double price = Double.parseDouble(view.getTxPrice().getText());

        return new BookingImp(name, phone, license, brand, pickup, time, price, process);
    }

    private void insertDataToMySQL(Booking booking) throws SQLException {
        String selectedServices = view.getSelectedServices();
        if (selectedServices != null && selectedServices.length() > 2) {
            selectedServices = selectedServices.substring(0, selectedServices.length() - 2);
            refreshDashBoard();
        }

        Map<String, String> data = new HashMap<>();
        data.put("name", booking.getName());
        data.put("phone", booking.getPhone());
        data.put("brand", booking.getBrand());
        data.put("license", booking.getLiscense());
        data.put("pickup", booking.getPick());
        data.put("time", booking.getTime());
        data.put("price", booking.getPrice().toString());
        data.put("process", booking.getProcess());

        UserDB.insertBookingData(data, view.getBookingday(), selectedServices);

        uploadImageToDB(UserDB.getIndex());
        refreshDashBoard();
    }

    private void uploadImageToDB(int bookindID) {
        if (view.getUploadedFiles() != null && !view.getUploadedFiles().isEmpty()) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                int count = 1;
                for (File selectedFile : view.getUploadedFiles()) {
                    try (FileInputStream fis = new FileInputStream(selectedFile)) {
                        String query = "UPDATE bookingdetail SET pic" + count + " = ? WHERE bookingID = ?";
                        try (PreparedStatement ps = conn.prepareStatement(query)) {
                            ps.setBinaryStream(1, fis, (int) selectedFile.length());
                            ps.setInt(2, bookindID);
                            ps.executeUpdate();
                        }
                    } catch (SQLException | IOException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(view, "Error uploading image " + count + ": " + ex.getMessage());
                    }
                    count++;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(view, "Database connection error: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(view, "No image selected!");
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
            view.openSelectedImage();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}
