package Controller;

import Data.UserDB;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.sql.*;
import Model.CalendarModel;
import View.*;
import attribute.user;

public class CalendarController implements ActionListener {

    private CalendarModel model;
    private CalendarView view;
    private BookingDay currentBookingDay;
    private user user;

    public CalendarController(CalendarModel model, CalendarView view, user user) {
        this.model = model;
        this.view = view;
        this.user = user;
        updateView();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("<")) {
            model.previousMonth();
        } else if (e.getActionCommand().equals(">")) {
            model.nextMonth();
        } else if (e.getSource() instanceof Cell) {
            Cell clickedCell = (Cell) e.getSource();
            if (clickedCell.getDayValue() > 0) {
                if (currentBookingDay == null) {
                    view.setSelectedDay(clickedCell.getDayValue());
                    view.setSelectedMonth(model.getCurrentMonth());
                    view.setSelectedYear(model.getCurrentYear());

                    String selectedDate = view.getSelectedDate();

                    try {
                        boolean bookingExists = UserDB.checkBookingExists(selectedDate);

                        currentBookingDay = new BookingDay(view.getSelectedDay(), view.getSelectedMonth(), view.getSelectedYear(), user);
                        currentBookingDay.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                setCurrentBookingDayNull();
                            }
                        });

                        if (bookingExists) {
                            ArrayList<Integer> timeBlockIndices = UserDB.getBookingDetails(selectedDate);
                            currentBookingDay.setBookingDetails(timeBlockIndices);

                        }

                        currentBookingDay.showBookingDay();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(view, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
        updateView();
    }

    private void updateView() {
        Calendar calendar = model.getCalendar();
        int firstDayOfWeek = model.getFirstDayOfWeek();
        int daysInMonth = model.getDaysInMonth();
        view.updateCalendar(calendar, firstDayOfWeek, daysInMonth);
    }

    public void setCurrentBookingDayNull() {
        currentBookingDay = null;
    }
}
