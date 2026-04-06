package View;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import Model.*;
import Controller.*;
import attribute.list_Service;
import attribute.user;
import java.util.ArrayList;

public class BookingDay extends JFrame {

    // Instance Variables
    public list_Service services;
    public JPanel pnTimes;
    private ArrayList<JComboBox<String>> serviceCBox;
    private TimeBlock timeBlock0, timeBlock1, timeBlock2, timeBlock3,
            timeBlock4, timeBlock5, timeBlock6, timeBlock7, timeBlock8,
            timeBlock9, timeBlock10, timeBlock11, timeBlock12, timeBlock13;
    private TimeBlock[] timeBlock;
    private int day;
    private int month;
    private int year;
    private int totalPrice;
    private String SelectedTime;
    private String SelectedServices;
    private user user;

    public BookingDayController controllerBooking;

    public BookingDay(int day, int month, int year, user user) {
        this.day = day;
        this.month = month;
        this.year = year;
        SelectedTime = "";
        SelectedServices = "";
        controllerBooking = new BookingDayController(this, user);

        setTitle("Booking Day: " + day);

        setupUI();
    }

    private void setupUI() {
        JPanel pnMain = new JPanel(new BorderLayout());
        JPanel pnMenu = new JPanel(new BorderLayout());
        JPanel pnWest = new JPanel(new FlowLayout());
        JPanel pnEast = new JPanel(new FlowLayout());
        JPanel pnSouth = new JPanel(new FlowLayout());

        JButton btnServices = new JButton("Services");
        btnServices.setPreferredSize(new Dimension(50, 50));
        btnServices.setToolTipText("Click to select your service");
        btnServices.setBackground(Color.WHITE);
        btnServices.setFont(new Font("Arial", Font.BOLD, 16));
        btnServices.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        pnMenu.add(btnServices);

        pnTimes = new JPanel(new GridLayout(3, 4));

        initializeTimeBlocks();
        addTimeBlocksToPanel();

        JButton btnNext = new JButton("Next");
        JButton btnCancel = new JButton("Cancel");

        btnNext.addActionListener(controllerBooking);
        btnCancel.addActionListener(controllerBooking);

        pnSouth.add(btnCancel);
        pnSouth.add(btnNext);

        pnMain.add(pnMenu, BorderLayout.NORTH);
        pnMain.add(pnWest, BorderLayout.WEST);
        pnMain.add(pnEast, BorderLayout.EAST);
        pnMain.add(pnSouth, BorderLayout.SOUTH);
        pnMain.add(pnTimes, BorderLayout.CENTER);

        add(pnMain);

        btnServices.addActionListener(controllerBooking);
        btnCancel.addActionListener(controllerBooking);
        updateTimes();

        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initializeTimeBlocks() {
        timeBlock0 = new TimeBlock();
        timeBlock1 = new TimeBlock();
        timeBlock2 = new TimeBlock();
        timeBlock3 = new TimeBlock();
        timeBlock4 = new TimeBlock();
        timeBlock5 = new TimeBlock();
        timeBlock6 = new TimeBlock();
        timeBlock7 = new TimeBlock();
        timeBlock8 = new TimeBlock();
        timeBlock9 = new TimeBlock();
        timeBlock10 = new TimeBlock();
        timeBlock11 = new TimeBlock();
        timeBlock12 = new TimeBlock();
        timeBlock13 = new TimeBlock();
    }

    private void addTimeBlocksToPanel() {
        pnTimes.add(timeBlock0);
        pnTimes.add(timeBlock1);
        pnTimes.add(timeBlock2);
        pnTimes.add(timeBlock3);
        pnTimes.add(timeBlock4);
        pnTimes.add(timeBlock5);
        pnTimes.add(timeBlock6);
        pnTimes.add(timeBlock7);
        pnTimes.add(timeBlock8);
        pnTimes.add(timeBlock9);
        pnTimes.add(timeBlock10);
        pnTimes.add(timeBlock11);
        pnTimes.add(timeBlock12);
        pnTimes.add(timeBlock13);
    }

    public void updateTimes() {
        String[] timesEachBlock = {
            "09:00-09:30", "09:30-10:00",
            "10:00-10:30", "10:30-11:00",
            "11:00-11:30", "11:30-12:00",
            "12:00-12:30", "12:30-13:00",
            "13:00-13:30", "13:30-14:00",
            "14:00-14:30", "14:30-15:00",
            "15:00-15:30", "15:30-16:00",
            "16:00-16:30"
        };

        TimeBlock[] timeBlock = {
            timeBlock0, timeBlock1, timeBlock2, timeBlock3, timeBlock4, timeBlock5, timeBlock6,
            timeBlock7, timeBlock8, timeBlock9, timeBlock10, timeBlock11, timeBlock12, timeBlock13
        };

        for (int i = 0; i < timeBlock.length; i++) {
            timeBlock[i].setText(timesEachBlock[i]);
            timeBlock[i].setForeground(Color.BLACK);
        }
    }

    public void setBookingDetails(ArrayList<Integer> timeBlockIndices) {
        if (timeBlockIndices != null) {
            for (int i = 0; i < timeBlockIndices.size(); i++) {
                if (i >= 0 && i < 14) {
                    if (timeBlockIndices.get(i) == 1) {
                        if (i < pnTimes.getComponentCount()) {
                            Component component = pnTimes.getComponent(i);
                            if (component instanceof TimeBlock) {
                                TimeBlock timeBlock = (TimeBlock) component;
                                timeBlock.setVisible(false);
                            }
                        }
                    }
                }
            }
        }
        updateTimes();
    }

    public void showBookingDay() {
        setVisible(true);
    }

    public JPanel getPnTimes() {
        return pnTimes;
    }

    public void setPnTimes(JPanel pnTimes) {
        this.pnTimes = pnTimes;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public void setSelectedTime(String selectedTime) {
        SelectedTime += selectedTime + ", ";
    }

    public String getSelectedTime() {
        return SelectedTime;
    }

    public String getSelectedServices() {
        return SelectedServices;
    }

    public void setSelectedServices(String SelectedServices) {
        this.SelectedServices += SelectedServices + ", ";
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

}
