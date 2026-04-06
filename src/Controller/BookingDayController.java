package Controller;

import View.*;
import attribute.user;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class BookingDayController extends BaseController {

    private BookingDay view;
    private int totalBlockTimeFromServiceView;
    private user user;

    public BookingDayController(BookingDay view, user user) {
        this.view = view;
        this.user = user;
    }

    public void setTotalBlockTimeFromServiceView(int totalBlockTime) {
        this.totalBlockTimeFromServiceView = totalBlockTime;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Services")) {

            ServiceView serviceView = new ServiceView(view);
            serviceView.showServiceMenu();
        } else if (e.getActionCommand().equals("Cancel")) {

            view.dispose();
        } else if (e.getActionCommand().equals("Next")) {

            int totalTimeBlockSelected = calculateTotalTimeBlockSelected();
            if (totalBlockTimeFromServiceView == 0) {
                showWarningMessage("Pls, you didn't selected are services.");
            } else if (totalTimeBlockSelected != totalBlockTimeFromServiceView) {
                showWarningMessage("The Block not matching with your services");
            } else if (!isTimeBlocksConsecutive()) {
                showWarningMessage("Please select consecutive time blocks.");
            } else {
                // Get selected time blocks and set SelectedTime
                ArrayList<Integer> selectedIndices = getSelectedTimeBlockIndices();
                for (int index : selectedIndices) {
                    Component component = view.pnTimes.getComponent(index);
                    if (component instanceof TimeBlock) {
                        TimeBlock timeBlock = (TimeBlock) component;
                        view.setSelectedTime(timeBlock.getText());
                    }
                }
                // Go to detail customer screen
                DetailCustomer detailCustomer = new DetailCustomer(this.view, user);
                detailCustomer.showDetailCustomer();
                view.dispose();
            }
        }
    }

    public int calculateTotalTimeBlockSelected() {
        int totalTimeBlock = 0;
        for (Component component : view.pnTimes.getComponents()) {
            if (component instanceof TimeBlock) {
                TimeBlock timeBlockComponent = (TimeBlock) component;
                if (timeBlockComponent.isSelected()) {
                    totalTimeBlock++;
                }
            }
        }
        return totalTimeBlock;
    }

    private boolean isTimeBlocksConsecutive() {
        ArrayList<Integer> selectedIndices = getSelectedTimeBlockIndices();
        if (selectedIndices.size() <= 1) {
            return true;
        }

        Collections.sort(selectedIndices);

        for (int i = 1; i < selectedIndices.size(); i++) {
            if (selectedIndices.get(i) - selectedIndices.get(i - 1) != 1) {
                return false;
            }
        }

        return true;
    }

    private ArrayList<Integer> getSelectedTimeBlockIndices() {
        ArrayList<Integer> selectedIndices = new ArrayList<>();
        for (int i = 0; i < view.pnTimes.getComponentCount(); i++) {
            Component component = view.pnTimes.getComponent(i);
            if (component instanceof TimeBlock) {
                TimeBlock timeBlock = (TimeBlock) component;
                if (timeBlock.isSelected()) {
                    selectedIndices.add(i);
                }
            }
        }
        return selectedIndices;
    }
}