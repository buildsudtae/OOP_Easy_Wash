package Model;

import java.awt.*;
import javax.swing.*;
import View.CalendarView;
import View.DetailCustomer;
import attribute.user;

public class Main extends JFrame {

    private user user;

    public Main(user user) {
        this.user = user;
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CalendarView view = new CalendarView(user);
        add(view);

        setVisible(true);
    }

}
