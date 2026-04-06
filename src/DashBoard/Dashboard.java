package DashBoard;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

public class Dashboard extends JPanel {

    private JButton resultButton, logButton, queueButton;
    private JLabel alreadyAccountLabel, allprofitlabel, allincomelable, allloselabel;
    private JPanel mainPanel, barchartPanel, linechartPanel, showAllBudgetPanel, jPanelMain;
    private static Dashboard instance;

    private CardLayout card;

    private test2Data data;
    private test3Data datas;

    private int totalPriceLabel;
    private int totalIncomeLabel;
    private int totalLosePriceLabel;

    private DefaultTableModel model;
    private JComboBox<Integer> yearBox, monthBox;

    private JLabel showDate;

    private test2Data obs;

    public Dashboard() {

        SwingUtilities.invokeLater(() -> {
            refreshUI();
        });

        jPanelMain = new JPanel();
        jPanelMain.setLayout(new BorderLayout());
        resultButton = new JButton("Result");
        logButton = new JButton("Log");
        queueButton = new JButton("Queue");

        showAllBudgetPanel = new JPanel();
        showAllBudgetPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        //  ----add show information -------------------------------------
        showAllBudgetPanel.removeAll();
        showAllBudgetPanel.add(createBudgetPanel("Total Profit", setAllProfitLabel() + "", new Color(19, 56, 92)));
        showAllBudgetPanel.add(createBudgetPanel("Total Income", setIncomeLabel() + "", new Color(61, 115, 34)));
        showAllBudgetPanel.add(createBudgetPanel("Total Lose", setAllLoseLabel() + "", new Color(158, 37, 28)));
        showAllBudgetPanel.revalidate();
        showAllBudgetPanel.repaint();
        //  --------------------------------------------------------------
        JPanel panelButton = new JPanel();
        panelButton.add(resultButton);
        panelButton.add(logButton);
        panelButton.add(queueButton);

        resultButton.addActionListener(new resultButtonHandler());
        logButton.addActionListener(new logButtonHandler());
        queueButton.addActionListener(new queueButtonHandler());

        card = new CardLayout();
        mainPanel = new JPanel(card);

        barchartPanel = new JPanel();
        barchartPanel.setLayout(new BorderLayout());
        barchartPanel.setPreferredSize(new Dimension(800, 600));

        linechartPanel = new JPanel();
        linechartPanel.setLayout(new BorderLayout());
        JPanel panelAllChart = new JPanel();

        panelAllChart.setLayout(new GridLayout(1, 2));
        panelAllChart.add(barchartPanel);

        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.add(showAllBudgetPanel, BorderLayout.NORTH);
        mainContent.add(panelAllChart, BorderLayout.CENTER);
        //  mainContent.add(panelButton, BorderLayout.SOUTH);

        mainPanel.add(mainContent, "Main1");
        card.show(mainPanel, "Main1");

        showBarChart();
        //showLineChart();

        //  ---------------log------------------------
        JPanel secondMainPanel = new JPanel(card);
        mainPanel.add(secondMainPanel, "Main2");

        String[] columnNames = {"ID", "Name", "Service", "Price", "Pickup Time", "Car"};
        Object[][] dataTable = setTable();
        JTable table = new JTable(dataTable, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);

        secondMainPanel.add(scrollPane);

        //  ---------------queue------------------------
        JPanel thirdMainPanel = new JPanel(card);
        thirdMainPanel.setBackground(Color.white);

        mainPanel.add(thirdMainPanel, "Main3");

        JPanel headPanel = new JPanel();

        JScrollPane scrollPanes = new JScrollPane(sendServiceSchedule());

        scrollPanes.getVerticalScrollBar().setUnitIncrement(30);
        scrollPanes.getVerticalScrollBar().setBlockIncrement(60);

        scrollPanes.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPanes.setBorder(null);

        thirdMainPanel.add(scrollPanes);

        //  -------
        jPanelMain.add(mainPanel, BorderLayout.CENTER);
        jPanelMain.add(panelButton, BorderLayout.SOUTH);

        jPanelMain.setSize(1200, 850);
        this.setLayout(new BorderLayout());
        this.add(jPanelMain, BorderLayout.CENTER);

        this.setSize(1200, 850);
    }

    public void showBarChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        datas = new test3Data();

        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        ArrayList<test2Data> a = datas.getDataList();

        for (int i = 0; i < months.length; i++) {
            // Ensure getMonth() is not null
            dataset.setValue(0, "Income", months[i]);
            dataset.setValue(0, "Expense", months[i]);
        }

        for (int i = 0; i < a.size(); i++) {
            dataset.addValue(a.get(i).getIncome(), "Income", a.get(i).getMonth());
            dataset.addValue(a.get(i).getExpense(), "Expense", a.get(i).getMonth());
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Income and Expense", "Monthly", "Amount", dataset,
                PlotOrientation.VERTICAL, false, true, false
        );

        CategoryPlot categoryPlot = chart.getCategoryPlot();
        categoryPlot.setBackgroundPaint(Color.WHITE);

        BarRenderer renderer = (BarRenderer) categoryPlot.getRenderer();

        Color incomColor = new Color(107, 230, 255);
        Color expenseColor = new Color(34, 82, 92);

        renderer.setSeriesPaint(0, incomColor);
        renderer.setSeriesPaint(1, expenseColor);
        renderer.setMaximumBarWidth(0.01);
        renderer.setItemMargin(0.05);

        ChartPanel barChartPanel = new ChartPanel(chart);
        barchartPanel.removeAll();
        barchartPanel.add(barChartPanel, BorderLayout.CENTER);
        barchartPanel.validate();
    }

    public void showLineChart() { // test

        TimeSeries series = new TimeSeries("Frequency");

        test3Data data = new test3Data();

        ArrayList<freq> datas = data.getDataListFreq();

        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            //----------------

            for (freq d : datas) {
                series.addOrUpdate(new org.jfree.data.time.Day(dateFormat.parse(d.getDate())), d.getFrequency());

            }

            //----------------
        } catch (ParseException e) {
            System.out.println(e);
        }

        TimeSeriesCollection dataset = new TimeSeriesCollection(series);

        JFreeChart chart = ChartFactory.createTimeSeriesChart(
                "Frequency",
                "Time",
                "Number of Visits",
                dataset,
                false,
                true,
                false
        );

        XYPlot plot = chart.getXYPlot();

        plot.setBackgroundPaint(Color.WHITE);
        plot.setDomainGridlinePaint(Color.LIGHT_GRAY);
        plot.setRangeGridlinePaint(Color.LIGHT_GRAY);
        ChartPanel lineChartPanel = new ChartPanel(chart);

        lineChartPanel.removeAll();
        linechartPanel.add(lineChartPanel, BorderLayout.CENTER);
        linechartPanel.validate();

    }

    public Object[][] setTable() {
        test3Data data = new test3Data();

        ArrayList<test2Data> datas = data.getDataList();

        Object[][] dataTable = {};

        for (test2Data d : datas) {

            Object[] newRow = {d.getId(), d.getName(), d.getService(), d.getIncome(), d.getDate(), d.getBrand() + " " + d.getLicense()};

            dataTable = Arrays.copyOf(dataTable, dataTable.length + 1);
            dataTable[dataTable.length - 1] = newRow;
        }
        return dataTable;
    }

    public class resultButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            card.show(mainPanel, "Main1");
        }
    }

    public class logButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            card.show(mainPanel, "Main2");

        }
    }

    public class queueButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            card.show(mainPanel, "Main3");
        }
    }

    public static String setAllProfitLabel() {

        double price = 0;

        test3Data data = new test3Data();

        ArrayList<test2Data> datas = data.getDataList();

        for (test2Data d : datas) {
            price += d.getProfit();

        }

        if (price >= 1000) {
            price /= 1000;
            return price + "K";
        }

        return price + "";
    }

    public static String setAllLoseLabel() {

        test3Data data = new test3Data();

        ArrayList<test2Data> datas = data.getDataList();

        double price = 0;

        for (test2Data d : datas) {
            price += d.getExpense();
        }

        if (price >= 1000) {
            price /= 1000;
            return price + "K";

        }
        return price + "";

    }

    public static String setIncomeLabel() {

        test3Data data = new test3Data();

        ArrayList<test2Data> datas = data.getDataList();

        double price = 0;
        for (test2Data d : datas) {
            price += d.getIncome();
        }

        if (price >= 1000) {
            price /= 1000;
            return price + "K";
        }
        return price + "";

    }

    private JPanel createBudgetPanel(String title, String value, Color textColor) {

        JPanel panel = new JPanel(new GridLayout(2, 1, 0, -50));
        panel.setPreferredSize(new Dimension(250, 100));
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(textColor);

        panel.add(titleLabel);
        panel.add(valueLabel);

        return panel;
    }

    private JPanel createSchedulePanel(String date, String time, String service, boolean isChoice, Color color) {

        JLabel datelabel = new JLabel();

        if (isChoice) { //create new group ( new datelabel)

            datelabel = new JLabel(changeDate(date), JLabel.LEFT);
            datelabel.setFont(new Font("Arial", Font.BOLD, 14));
            datelabel.setBorder(new EmptyBorder(10, 0, 10, 0));

        }

        JPanel panel = new JPanel(new BorderLayout());

        JPanel schedAllPanel = new JPanel(new GridLayout(0, 1, 0, 0));

        JPanel schePanel = new JPanel(new FlowLayout(FlowLayout.LEADING, 7, 0));
        JPanel boxColor = new JPanel();

        boxColor.setPreferredSize(new Dimension(5, 30));
        boxColor.setBackground(color);

        JLabel timeLabel = new JLabel(time);

        timeLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        JLabel serviceLabel = new JLabel(service, JLabel.LEFT);

        schePanel.add(timeLabel);
        schePanel.add(boxColor);
        schePanel.add(serviceLabel);

        schePanel.setBackground(Color.WHITE);

        schedAllPanel.add(schePanel);
        schedAllPanel.setBackground(Color.WHITE);

        panel.add(datelabel, BorderLayout.NORTH);
        panel.add(schedAllPanel, BorderLayout.CENTER);

        panel.setBackground(Color.WHITE);

        return panel;
    }

    private JPanel sendServiceSchedule() {

        test3Data data = new test3Data();

        ArrayList<test2Data> datas = data.getDataList();

        datas.sort(Comparator.comparing(e -> e.getDate()));

        String date;
        String prevDate = null;

        Color prevColor = null;

        JPanel containerPanel = new JPanel();
        containerPanel.setLayout(new BoxLayout(containerPanel, BoxLayout.Y_AXIS));

        for (test2Data d : datas) {
            date = d.getDate();
            String time = d.getTimeServiceSchedule();
            String service = d.getService();
            String name = d.getName();
            JPanel schedulePanel = new JPanel();
            if (prevDate == null || !date.equals(prevDate)) {

                prevColor = new Color(
                        (int) (Math.random() * 256),
                        (int) (Math.random() * 256),
                        (int) (Math.random() * 256));
                schedulePanel = createSchedulePanel(date, time, name + " : " + service, true, prevColor);
            } else {
                schedulePanel = createSchedulePanel(date, time, name + " : " + service, false, prevColor);
            }

            schedulePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, schedulePanel.getPreferredSize().height));
            schedulePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            containerPanel.add(schedulePanel);

            prevDate = date;
        }

        return containerPanel;
    }

    public static String changeDate(String inputDate) {

        String formattedDate = "";
        String day = "";

        try {
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-M-d");

            LocalDate date = LocalDate.parse(inputDate, inputFormatter);

            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("EEEE, MMMM, yyyy", Locale.ENGLISH);
            formattedDate = date.format(outputFormatter);

            DateTimeFormatter days = DateTimeFormatter.ofPattern("dd");
            day = date.format(days);

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + inputDate);
        }
        return day + " " + formattedDate;
    }

    public static Dashboard getInstance() {
        if (instance == null) {
            instance = new Dashboard();
        }
        return instance;
    }

    public void setDatas(test3Data data) {
        this.datas = data;
        this.datas.addData();
        refreshUI();
    }

    public void refreshUI() {
        // Update budget panels

        String a = setAllProfitLabel();

        showAllBudgetPanel.removeAll();

        showAllBudgetPanel.add(createBudgetPanel("Total Profit", a + "", new Color(19, 56, 92)));
        showAllBudgetPanel.add(createBudgetPanel("Total Income", setIncomeLabel() + "", new Color(61, 115, 34)));
        showAllBudgetPanel.add(createBudgetPanel("Total Lose", setAllLoseLabel() + "", new Color(158, 37, 28)));

        showAllBudgetPanel.revalidate();
        showAllBudgetPanel.repaint();
        showAllBudgetPanel.getParent().revalidate();
        showAllBudgetPanel.getParent().repaint();

        // Update bar chart
        showBarChart();

        // Update line chart
        showLineChart();

        // Update log table
        JPanel logMainPanel = (JPanel) mainPanel.getComponent(1);
        if (logMainPanel != null && logMainPanel.getComponentCount() > 0) {
            JScrollPane scrollPane = (JScrollPane) logMainPanel.getComponent(0);
            if (scrollPane != null && scrollPane.getViewport().getView() instanceof JTable) {
                JTable table = (JTable) scrollPane.getViewport().getView();
                Object[][] newDataTable = setTable();
                DefaultTableModel newModel = new DefaultTableModel(newDataTable, new String[]{"ID", "Name", "Service", "Price", "Pickup Time", "Car"});
                table.setModel(newModel);
                table.revalidate();
                table.repaint();
            }
        }

        JPanel queueMainPanel = (JPanel) mainPanel.getComponent(2); // Get secondMainPanel

        if (queueMainPanel == null || queueMainPanel.getComponentCount() == 0) {
            System.out.println("queueMainPanel is empty or null.");
            return;
        }

        Component firstComponent = queueMainPanel.getComponent(0);
        if (!(firstComponent instanceof JScrollPane scrollPane)) {
            System.out.println("First component is not a JScrollPane.");
            return;
        }

        if (!(scrollPane.getViewport().getView() instanceof JPanel)) {
            System.out.println("Viewport view is not a JPanel.");
            return;
        }

        // Replace with new schedule panel
        JPanel newSchedulePanel = sendServiceSchedule();
        SwingUtilities.invokeLater(() -> {
            scrollPane.setViewportView(newSchedulePanel);
            scrollPane.revalidate();
            scrollPane.repaint();

            if (scrollPane.getParent() != null) {
                scrollPane.getParent().revalidate();
                scrollPane.getParent().repaint();
            }

            if (mainPanel.getParent() != null) {
                mainPanel.getParent().revalidate();
                mainPanel.getParent().repaint();
            }
        });

    }

    public static void main(String[] args) {
        JPanel panel = new Dashboard();
        javax.swing.JFrame frame = new javax.swing.JFrame();
        frame.add(panel);
        frame.setSize(1200, 850);
        frame.setVisible(true);
    }
}
