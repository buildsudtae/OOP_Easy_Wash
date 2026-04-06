package View;

import java.awt.*;
import javax.swing.*;

public class Cell extends JButton {

    private int dayValue;

    public Cell() {
        setPreferredSize(new Dimension(150, 90));
        setToolTipText("Click to add your service");
        setBackground(Color.WHITE);
        setHorizontalAlignment(JLabel.CENTER);
        setFont(new Font("Tahoma", Font.BOLD, 16));
        setBorder(BorderFactory.createLineBorder(Color.decode("#4286f4")));
    }

    public void setDayValue(int dayValue) {
        this.dayValue = dayValue;
    }

    public int getDayValue() {
        return dayValue;
    }

}
