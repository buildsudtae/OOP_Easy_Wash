package View;

import Controller.ServiceMenuController;
import java.awt.*;
import javax.swing.*;
import Model.*;
import attribute.list_Service;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class ServiceView extends JFrame {

    public JPanel pnServices;
    public list_Service services;
    public ServiceMenuController serviceMenuController;
    private BookingDay bookingDay;

    public ServiceView(BookingDay bookingDay) {

        this.bookingDay = bookingDay;
        list_Service servicelist = loadFromFile();
        serviceMenuController = new ServiceMenuController(this, bookingDay);

        setTitle("Services Menu");

        pnServices = new JPanel();
        pnServices.setLayout(new GridLayout(5, 2));
        for (int i = 0; i < servicelist.getNumItem(); i++) {
            attribute.Service service = servicelist.getInfoService(i);
            JCheckBox checkBox = new JCheckBox(service.getName());
            pnServices.add(checkBox);
            checkBox.setFont(new Font("Tahoma", Font.PLAIN, 15));
            checkBox.setBackground(new Color(240, 248, 255));
            checkBox.setForeground(new Color(50, 50, 50));
        }

        pnServices.setBackground(Color.white);
        pnServices.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(25, 25, 25, 25),
                new LineBorder(new Color(200, 220, 255), 2)));
        JPanel pnCommands = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSubmit = new JButton("Submit");
        JButton btnClear = new JButton("Clear");
        btnSubmit.setBackground(new Color(65, 105, 225));
        btnSubmit.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(176, 196, 222), 1),
                new EmptyBorder(10, 20, 10, 20)));
        btnClear.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(176, 196, 222), 1),
                new EmptyBorder(10, 20, 10, 20)));
        btnSubmit.setBackground(Color.white);
        btnClear.setBackground(Color.white);
        btnSubmit.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnClear.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmit.addActionListener(serviceMenuController);
        btnClear.addActionListener(serviceMenuController);

        pnCommands.add(btnClear);
        pnCommands.add(btnSubmit);
        pnCommands.setBackground(Color.white);
        add(pnServices, BorderLayout.CENTER);
        add(pnCommands, BorderLayout.SOUTH);

        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

    }

    public void showServiceMenu() {
        setVisible(true);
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
