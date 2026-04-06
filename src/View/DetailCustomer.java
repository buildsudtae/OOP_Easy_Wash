package View;

import Controller.*;
import View.*;
import java.awt.*;
import javax.swing.*;
import Model.*;
import attribute.user;
import java.io.File;
import java.io.IOException;
import java.util.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

public class DetailCustomer extends JFrame {

    private BookingDay bookingday;
    private JTextField txName, txPhone, txLicense, txBrand, txPickup, txTime, txPrice, txProcess;
    private JButton btnAddPic, btnConfirm, delpic;
    private JPanel pnServicesBox, uploadPanel, uploadPanel2;
    private JLabel username, phone, car, license, date, time, carpic, pic;
    private DetailController detailController;
    private int day;
    private int month;
    private int year;
    private String SelectedTime;
    private String SelectedServices;
    private DefaultListModel<String> fileListModel;
    private JList<String> fileList;
    private ArrayList<File> uploadedFiles;
    private user user;
    private DashBoard.Dashboard d;

    public DetailCustomer(BookingDay bookingday, user user) {
        this.d = DashBoard.Dashboard.getInstance();
        detailController = new DetailController(this, d);
        this.user = user;
        this.bookingday = bookingday;
        this.day = bookingday.getDay();
        this.month = bookingday.getMonth();
        this.year = bookingday.getYear();
        this.SelectedServices = bookingday.getSelectedServices();
        this.SelectedTime = bookingday.getSelectedTime();

        setTitle("Booking Details : " + bookingday.getDay());

        JPanel pnDetail = new JPanel(new BorderLayout());
        pnDetail.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txName = new JTextField(user.getUsername());
        txName.setPreferredSize(new Dimension(100, 25));
        txPhone = new JTextField(user.getPhonenumber());
        txPhone.setPreferredSize(new Dimension(100, 25));
        txLicense = new JTextField();
        txLicense.setPreferredSize(new Dimension(100, 25));
        txBrand = new JTextField();
        txBrand.setPreferredSize(new Dimension(100, 25));
        txPickup = new JTextField();
        txPickup.setPreferredSize(new Dimension(100, 25));
        txTime = new JTextField();
        txTime.setPreferredSize(new Dimension(100, 25));
        txPrice = new JTextField("0");
        txPrice.setPreferredSize(new Dimension(100, 25));
        txProcess = new JTextField("");
        btnAddPic = new JButton("+");
        btnAddPic.setBackground(Color.WHITE);
        btnConfirm = new JButton("Confirm");
        btnConfirm.setBackground(Color.WHITE);
        username = new JLabel("Username : ");
        phone = new JLabel("Phone Number : ");
        car = new JLabel("Car brand : ");
        car.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        license = new JLabel("Car License : ");
        date = new JLabel("Pickup Date(yyyy-mm-dd) : ");
        time = new JLabel("Time(00:00) : ");
        carpic = new JLabel("Upload your car picture");
        username.setFont(new Font("Tahoma", Font.PLAIN, 15));
        phone.setFont(new Font("Tahoma", Font.PLAIN, 15));
        car.setFont(new Font("Tahoma", Font.PLAIN, 15));
        license.setFont(new Font("Tahoma", Font.PLAIN, 15));
        date.setFont(new Font("Tahoma", Font.PLAIN, 15));
        time.setFont(new Font("Tahoma", Font.PLAIN, 15));
        carpic.setFont(new Font("Tahoma", Font.PLAIN, 15));

        txPrice.setEditable(false);
        txProcess.setEditable(false);
        txPrice.setBackground(Color.white);
        txProcess.setBackground(Color.white);

        btnAddPic.addActionListener(detailController);
        btnConfirm.addActionListener(detailController);

        JPanel pnInfo = new JPanel(new GridLayout(5, 1));
        pnInfo.setBorder(BorderFactory.createTitledBorder("Customer Information"));

        JPanel pnName = new JPanel(new FlowLayout());
        pnName.add(username);
        pnName.add(txName);
        JPanel pnPhone = new JPanel(new FlowLayout());
        pnPhone.add(phone);
        pnPhone.add(txPhone);
        JPanel pnCarRowL = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnCarRowL.add(car);
        pnCarRowL.add(txBrand);
        JPanel pnCarRowR = new JPanel(new FlowLayout());
        pnCarRowR.add(license);
        pnCarRowR.add(txLicense);
        JPanel pnCarInfo = new JPanel(new GridLayout(1, 2));
        pnCarInfo.add(pnCarRowL);
        pnCarInfo.add(pnCarRowR);
        JPanel pnDateRowL = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnDateRowL.add(date);
        pnDateRowL.add(txPickup);
        JPanel pnDateRowR = new JPanel(new FlowLayout());
        pnDateRowR.add(time);
        pnDateRowR.add(txTime);
        JPanel pnDateInfo = new JPanel(new GridLayout(1, 2));
        pnDateInfo.add(pnDateRowL);
        pnDateInfo.add(pnDateRowR);
        JPanel pnPicRowL = new JPanel(new FlowLayout());
        pnPicRowL.add(btnAddPic);
        pnPicRowL.add(carpic);
        JPanel pnPicInfo = new JPanel(new GridLayout(1, 2));
        pnPicInfo.add(pnPicRowL);

        JPanel pnServices = new JPanel(new BorderLayout());
        JLabel txServices = new JLabel("Services :");
        txServices.setFont(new Font("Tahoma", Font.PLAIN, 15));
        pnServicesBox = new JPanel(new GridLayout(5, 2));
        displaySelectedServices();
        JPanel pnSummary = new JPanel(new GridLayout(2, 1));
        JLabel lbPrice = new JLabel("Final Price:");
        lbPrice.setFont(new Font("Tahoma", Font.PLAIN, 15));
        JLabel lbProcess = new JLabel("Time Process:");
        lbProcess.setFont(new Font("Tahoma", Font.PLAIN, 15));
        JPanel pnPrice = new JPanel(new BorderLayout());
        pnPrice.add(lbPrice, BorderLayout.NORTH);
        pnPrice.add(txPrice, BorderLayout.CENTER);
        JPanel pnProcess = new JPanel(new BorderLayout());
        pnProcess.add(lbProcess, BorderLayout.NORTH);
        pnProcess.add(txProcess, BorderLayout.CENTER);

        JPanel pnCommand = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnCommand.add(btnConfirm);

        pnInfo.add(pnName);
        pnInfo.add(pnPhone);
        pnInfo.add(pnCarInfo);
        pnInfo.add(pnDateInfo);
        pnInfo.add(pnPicInfo);

        pnSummary.add(pnPrice);
        pnSummary.add(pnProcess);

        JPanel pnDivide = new JPanel(new GridLayout(1, 3));
        pnServices.add(txServices, BorderLayout.NORTH);

        delpic = new JButton("delete picture");
        delpic.setBackground(Color.WHITE);
        delpic.addActionListener(detailController);
        uploadedFiles = new ArrayList<>();
        fileListModel = new DefaultListModel<>();
        fileList = new JList<>(fileListModel);
        fileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fileList.addMouseListener(detailController);
        pic = new JLabel("* Picture :");

        uploadPanel2 = new JPanel(new BorderLayout());
        uploadPanel = new JPanel();
        uploadPanel.add(pic);
        uploadPanel.add(delpic);
        JScrollPane scrollPane = new JScrollPane(fileList);
        scrollPane.setPreferredSize(new Dimension(200, 100));

        uploadPanel2.add(uploadPanel, BorderLayout.NORTH);
        uploadPanel2.add(scrollPane, BorderLayout.CENTER);

        pnDivide.add(pnServicesBox);
        pnDivide.add(pnSummary);
        pnDivide.add(uploadPanel2);

        pnServices.add(pnDivide, BorderLayout.CENTER);

        pnDetail.add(pnInfo, BorderLayout.NORTH);
        pnDetail.add(pnServices, BorderLayout.CENTER);
        pnDetail.add(pnCommand, BorderLayout.SOUTH);

        add(pnDetail);

        calculateProcessTime();
        updatePrice();

        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void displaySelectedServices() {
        String services = bookingday.getSelectedServices();
        if (services != null && !services.isEmpty()) {
            String[] serviceList = services.split(", ");
            for (String service : serviceList) {
                JLabel serviceLabel = new JLabel("• " + service);
                pnServicesBox.add(serviceLabel);
            }
        }
    }

    public void updatePrice() {
        txPrice.setText(String.valueOf(bookingday.getTotalPrice()));
    }

    private void calculateProcessTime() {
        String selectedTime = bookingday.getSelectedTime();
        if (selectedTime != null && !selectedTime.isEmpty()) {
            String[] timeBlocks = selectedTime.split(",");
            int totalBlockTime = timeBlocks.length - 1;
            String startTime = timeBlocks[0].substring(0, 5);

            if (totalBlockTime > 0) {
                String endTime = calculateEndTime(startTime, totalBlockTime);
                txProcess.setText(startTime + "-" + endTime);
            } else {
                txProcess.setText("");
            }
        } else {
            txProcess.setText("");
        }
    }

    private String calculateEndTime(String startTime, int totalBlockTime) {
        String[] timeParts = startTime.split(":");
        int startHour = Integer.parseInt(timeParts[0]);
        int startMinute = Integer.parseInt(timeParts[1]);

        int totalMinutes = (startHour * 60) + startMinute + (totalBlockTime * 30);
        int endHour = totalMinutes / 60;
        int endMinute = totalMinutes % 60;

        return String.format("%02d:%02d", endHour, endMinute);
    }

    public void chooseImages() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Image");
        fileChooser.setFileFilter(new FileNameExtensionFilter("JPG & PNG Images", "jpg", "png", "jpeg"));
        fileChooser.setMultiSelectionEnabled(true);

        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File[] selectedFiles = fileChooser.getSelectedFiles();
            for (File file : selectedFiles) {
                if (!uploadedFiles.contains(file)) {
                    uploadedFiles.add(file);
                    fileListModel.addElement(file.getName());
                }
            }
        }
    }

    public void removeSelectedFile() {
        int selectedIndex = fileList.getSelectedIndex();
        if (selectedIndex != -1 && selectedIndex < uploadedFiles.size()) {
            uploadedFiles.remove(selectedIndex);
            fileListModel.remove(selectedIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a file to remove!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void openSelectedImage() {
        int selectedIndex = fileList.getSelectedIndex();
        if (selectedIndex != -1 && selectedIndex < uploadedFiles.size()) {
            File file = uploadedFiles.get(selectedIndex);
            try {
                Desktop.getDesktop().open(file);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Cannot open file!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public String getFileListText() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < fileListModel.size(); i++) {
            text.append(fileListModel.get(i)).append("\n");
        }
        return text.toString();
    }

    public void showDetailCustomer() {
        setVisible(true);
    }

    public BookingDay getBookingday() {
        return bookingday;
    }

    public void setBookingday(BookingDay bookingday) {
        this.bookingday = bookingday;
    }

    public JTextField getTxName() {
        return txName;
    }

    public void setTxName(JTextField txName) {
        this.txName = txName;
    }

    public JTextField getTxPhone() {
        return txPhone;
    }

    public void setTxPhone(JTextField txPhone) {
        this.txPhone = txPhone;
    }

    public JTextField getTxLicense() {
        return txLicense;
    }

    public void setTxLicense(JTextField txLicense) {
        this.txLicense = txLicense;
    }

    public JTextField getTxBrand() {
        return txBrand;
    }

    public void setTxBrand(JTextField txBrand) {
        this.txBrand = txBrand;
    }

    public JTextField getTxPickup() {
        return txPickup;
    }

    public void setTxPickup(JTextField txPickup) {
        this.txPickup = txPickup;
    }

    public JTextField getTxTime() {
        return txTime;
    }

    public void setTxTime(JTextField txTime) {
        this.txTime = txTime;
    }

    public JTextField getTxPrice() {
        return txPrice;
    }

    public void setTxPrice(JTextField txPrice) {
        this.txPrice = txPrice;
    }

    public JTextField getTxProcess() {
        return txProcess;
    }

    public void setTxProcess(JTextField txProcess) {
        this.txProcess = txProcess;
    }

    public JButton getBtnAddPic() {
        return btnAddPic;
    }

    public void setBtnAddPic(JButton btnAddPic) {
        this.btnAddPic = btnAddPic;
    }

    public JButton getBtnConfirm() {
        return btnConfirm;
    }

    public void setBtnConfirm(JButton btnConfirm) {
        this.btnConfirm = btnConfirm;
    }

    public JPanel getPnServicesBox() {
        return pnServicesBox;
    }

    public void setPnServicesBox(JPanel pnServicesBox) {
        this.pnServicesBox = pnServicesBox;
    }

    public DetailController getDetailController() {
        return detailController;
    }

    public void setDetailController(DetailController detailController) {
        this.detailController = detailController;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getSelectedTime() {
        return SelectedTime;
    }

    public void setSelectedTime(String SelectedTime) {
        this.SelectedTime = SelectedTime;
    }

    public String getSelectedServices() {
        return SelectedServices;
    }

    public void setSelectedServices(String SelectedServices) {
        this.SelectedServices = SelectedServices;
    }

    public JButton getDelpic() {
        return delpic;
    }

    public void setDelpic(JButton delpic) {
        this.delpic = delpic;
    }

    public JPanel getUploadPanel() {
        return uploadPanel;
    }

    public void setUploadPanel(JPanel uploadPanel) {
        this.uploadPanel = uploadPanel;
    }

    public JPanel getUploadPanel2() {
        return uploadPanel2;
    }

    public void setUploadPanel2(JPanel uploadPanel2) {
        this.uploadPanel2 = uploadPanel2;
    }

    public DefaultListModel<String> getFileListModel() {
        return fileListModel;
    }

    public void setFileListModel(DefaultListModel<String> fileListModel) {
        this.fileListModel = fileListModel;
    }

    public JList<String> getFileList() {
        return fileList;
    }

    public void setFileList(JList<String> fileList) {
        this.fileList = fileList;
    }

    public ArrayList<File> getUploadedFiles() {
        return uploadedFiles;
    }

    public void setUploadedFiles(ArrayList<File> uploadedFiles) {
        this.uploadedFiles = uploadedFiles;
    }

}
