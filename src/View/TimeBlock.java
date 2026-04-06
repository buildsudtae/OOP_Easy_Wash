package View;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.*;

public class TimeBlock extends JCheckBox {

    public String timeRange;
    public boolean blockStatus;

    public TimeBlock() {
        this.timeRange = "";
        this.blockStatus = true;

        setPreferredSize(new Dimension(150, 90));
        setToolTipText("Click to add your service");
        setBackground(Color.WHITE);
        setHorizontalAlignment(JLabel.CENTER);
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));

    }

    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
    }

    public void setTime(String time) {
        this.timeRange = time;
    }

    public String getTime() {
        return timeRange;
    }

    public void emtpyStatus() {
        this.blockStatus = true;
    }

    public void busyStatus() {
        this.blockStatus = false;
    }

    public boolean getStatus() {
        return blockStatus;
    }

}
