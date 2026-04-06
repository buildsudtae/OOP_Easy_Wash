package View;

import javax.swing.*;
import java.awt.*;
import java.util.Calendar;
import Controller.CalendarController;
import Model.CalendarModel;
import attribute.user;

public class CalendarView extends JPanel {

    private JPanel pnMain, pnNorth;
    private Cell[] cell;
    private JLabel lbMonthYear;
    private JButton btnPrev, btnNext;
    private Calendar calendar;
    private CalendarController controller;
    private CalendarModel model;
    private int firstDayOfWeek;
    private int daysInMonth;
    private int selectedDay;
    private int selectedMonth;
    private int selectedYear;
    private user user;

    public CalendarView(user user) {

        setLayout(new BorderLayout());
        this.user = user;
        lbMonthYear = new JLabel("Month");
        lbMonthYear.setForeground(Color.WHITE);
        lbMonthYear.setFont(new Font("Tahoma", Font.BOLD, 20));

        btnPrev = new JButton("<");
        btnPrev.setBackground(Color.WHITE);
        btnPrev.setFont(new Font("Tahoma", Font.BOLD, 20));
        btnPrev.setForeground(Color.WHITE);
        btnPrev.setBackground(Color.decode("#4286f4"));
        btnPrev.setBorder(BorderFactory.createEmptyBorder());
        btnPrev.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnNext = new JButton(">");
        btnNext.setBackground(Color.WHITE);
        btnNext.setFont(new Font("Tahoma", Font.BOLD, 20));
        btnNext.setForeground(Color.WHITE);
        btnNext.setBackground(Color.decode("#4286f4"));
        btnNext.setBorder(BorderFactory.createEmptyBorder());
        btnNext.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel pnMonthControl = new JPanel(new FlowLayout());
        pnMonthControl.setBackground(Color.PINK);
        pnMonthControl.add(btnPrev);
        pnMonthControl.add(lbMonthYear);
        pnMonthControl.add(btnNext);
        pnMonthControl.setBackground(Color.decode("#4286f4"));

        add(pnMonthControl, BorderLayout.NORTH);

        pnMain = new JPanel(new GridLayout(7, 7));
        pnMain.setBackground(Color.decode("#4286f4"));
        cell = new Cell[49];

        for (int i = 0; i < cell.length; i++) {
            cell[i] = new Cell();
            pnMain.add(cell[i]);
        }

        calendar = Calendar.getInstance();

        add(pnMain, BorderLayout.CENTER);

        model = new CalendarModel();
        controller = new CalendarController(model, this, user);

        btnPrev.addActionListener(controller);
        btnNext.addActionListener(controller);

        updateCalendarData();
    }

    public void updateCalendarData() {
        firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        updateCalendar(calendar, firstDayOfWeek, daysInMonth);
    }

    public void updateCalendar(Calendar calendar, int firstDayOfWeek, int daysInMonth) {
        String[] daysOfWeek = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

        for (int i = 0; i < daysOfWeek.length; i++) {
            cell[i].setText(daysOfWeek[i]);
            cell[i].setForeground(Color.BLACK);
        }

        for (int i = daysOfWeek.length; i < cell.length; i++) {
            cell[i].setText("");
        }

        Calendar prevMonth = (Calendar) calendar.clone();
        prevMonth.add(Calendar.MONTH, -1);
        int prevMonthDays = prevMonth.getActualMaximum(Calendar.DAY_OF_MONTH);

        for (int i = firstDayOfWeek + daysOfWeek.length - 2; i >= daysOfWeek.length; i--) {
            cell[i].setText(String.valueOf(prevMonthDays));
            cell[i].setForeground(Color.LIGHT_GRAY);
            cell[i].removeActionListener(controller);
            prevMonthDays--;
        }

        int day = 1;
        for (int i = firstDayOfWeek + daysOfWeek.length - 1; i < cell.length && day <= daysInMonth; i++) {
            cell[i].setText(String.valueOf(day));
            cell[i].setForeground(Color.BLACK);
            cell[i].setDayValue(day);
            cell[i].removeActionListener(controller);
            cell[i].addActionListener(controller);
            day++;
        }

        day = 1;
        for (int i = firstDayOfWeek + daysOfWeek.length + daysInMonth - 1; i < cell.length; i++) {
            cell[i].setText(String.valueOf(day));
            cell[i].setForeground(Color.LIGHT_GRAY);
            cell[i].removeActionListener(controller);
            day++;
        }

        lbMonthYear.setText(calendar.getDisplayName(Calendar.MONTH, Calendar.LONG, java.util.Locale.US) + " " + calendar.get(Calendar.YEAR));
    }

    public String getSelectedDate() {
        if (selectedDay > 0) {
            return String.format("%04d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay);
        }
        return null;
    }

    public JButton getBtnPrev() {
        return btnPrev;
    }

    public JButton getBtnNext() {
        return btnNext;
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    public void setSelectedDay(int day) {
        this.selectedDay = day;
    }

    public void setSelectedMonth(int month) {
        this.selectedMonth = month;
    }

    public void setSelectedYear(int year) {
        this.selectedYear = year;
    }

    public int getSelectedDay() {
        return selectedDay;
    }

    public int getSelectedMonth() {
        return selectedMonth;
    }

    public int getSelectedYear() {
        return selectedYear;
    }

}
