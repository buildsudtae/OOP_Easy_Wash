package Model;

import java.util.Calendar;

public class CalendarModel {

    private Calendar calendar;

    public CalendarModel() {
        calendar = Calendar.getInstance();
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    public void nextMonth() {
        calendar.add(Calendar.MONTH, 1);
    }

    public void previousMonth() {
        calendar.add(Calendar.MONTH, -1);
    }

    public int getFirstDayOfWeek() {
        Calendar tempCalendar = (Calendar) calendar.clone();
        tempCalendar.set(Calendar.DAY_OF_MONTH, 1);
        return tempCalendar.get(Calendar.DAY_OF_WEEK);
    }

    public int getDaysInMonth() {
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    public int getCurrentMonth() {
        return calendar.get(Calendar.MONTH);
    }

    public int getCurrentYear() {
        return calendar.get(Calendar.YEAR);
    }
}
