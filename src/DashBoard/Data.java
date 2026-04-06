package DashBoard;

public class Data {

    private String[] months = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };
    private MonthData[] totalPriceofMonth = new MonthData[12]; //store total price of each month

    public Data() {
        for (int i = 0; i < 12; i++) {
            totalPriceofMonth[i] = new MonthData();
        }

    }

    public void setPrice(int monthIndex, double price, int choice) { //choice 0 = income, 1 = expense
        if (monthIndex >= 0 & monthIndex <= 11) {
            if (choice == 0) {
                totalPriceofMonth[monthIndex].setIncome(price);
            } else if (choice == 1) {
                totalPriceofMonth[monthIndex].setExpense(price);
            }
        } else {
            throw new IllegalArgumentException("Month should be index between 0 - 11");
        }
    }

    public double getPrice(int monthIndex, int choice) {
        double price = 0;
        if (monthIndex >= 0 & monthIndex <= 11) {
            if (choice == 0) {
                price = totalPriceofMonth[monthIndex].getIncome();
            } else if (choice == 1) {
                price = totalPriceofMonth[monthIndex].getExpense();
            }
            return price;
        } else {
            throw new IllegalArgumentException("Month should be index between 0 - 11");
        }
    }

    public MonthData[] getData() {
        return totalPriceofMonth;
    }

}
