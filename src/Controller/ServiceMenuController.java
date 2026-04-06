package Controller;

import Model.*;
import View.*;
import Controller.*;
import attribute.list_Service;
import java.awt.Component;
import java.awt.event.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import javax.swing.*;

public class ServiceMenuController implements ActionListener {

    private ServiceView view;
    private list_Service services;
    public static int totalBlockTimeFromServiceView = 0;
    private BookingDay bookingDay;

    public ServiceMenuController(ServiceView view, BookingDay bookingDay) {
        this.view = view;
        this.services = loadFromFile();
        this.bookingDay = bookingDay;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Clear")) {
            clearCheckBoxes();
        } else if (e.getActionCommand().equals("Submit")) {
            showSelectedServices();
            view.dispose();
        }
    }

    public attribute.Service getServiceByName(String serviceName) {
        if (services != null) {
            for (attribute.Service service : services.getAllServices()) {
                if (service.getName().trim().equalsIgnoreCase(serviceName.trim())) {
                    return service;
                }
            }
        }
        return null;
    }

    private void clearCheckBoxes() {
        for (Component component : view.pnServices.getComponents()) {
            if (component instanceof JCheckBox) {
                JCheckBox checkBox = (JCheckBox) component;
                checkBox.setSelected(false);
            }
        }
    }

    private void showSelectedServices() {
        StringBuilder selectedServices = new StringBuilder();
        int totalBlockTime = 0;
        int totalPrice = 0;
        totalBlockTimeFromServiceView = 0;

        for (Component component : view.pnServices.getComponents()) {
            if (component instanceof JCheckBox) {
                JCheckBox checkBox = (JCheckBox) component;
                if (checkBox.isSelected()) {
                    String serviceName = checkBox.getText();
                    selectedServices.append(serviceName).append(", ");

                    attribute.Service service = getServiceByName(serviceName);
                    if (service != null) {
                        totalBlockTime += service.getTime();
                        totalPrice += service.getPrice();
                    }
                }
            }
        }
        totalBlockTimeFromServiceView = totalBlockTime;
        bookingDay.controllerBooking.setTotalBlockTimeFromServiceView(totalBlockTimeFromServiceView);
        if (selectedServices.length() > 0) {
            selectedServices.delete(selectedServices.length() - 2, selectedServices.length());
        }

        bookingDay.setSelectedServices(selectedServices.toString());
        bookingDay.setTotalPrice(totalPrice);

        JOptionPane.showMessageDialog(view, "Selected Services: " + selectedServices.toString()
                + "\nTotal Block Time: " + totalBlockTime, "Selected Services", JOptionPane.INFORMATION_MESSAGE);
    }

    public list_Service loadFromFile() {
        File f = new File("Service.data");
        if (f.exists()) {
            try (ObjectInputStream oin = new ObjectInputStream(new FileInputStream(f))) {
                list_Service history = (list_Service) oin.readObject();
                return history;
            } catch (IOException | ClassNotFoundException e) {
                new list_Service();
            }
        }
        return new list_Service();
    }
}
