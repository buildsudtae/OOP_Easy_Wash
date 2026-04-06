package DashBoard;

public class MonthData {

    private double income;
    private double expense;

    public MonthData() {
        this.income = 0;
        this.expense = 0;
    }

    public MonthData(double income, double expense) {
        this.income = income;
        this.expense = expense;
    }

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        this.income += income;
    }

    public double getExpense() {
        return expense;
    }

    public void setExpense(double expense) {
        this.expense += expense;
    }

    public double getTotal() {
        return income - expense;
    }

    @Override
    public String toString() {
        return "{" + "income= " + income + ", expense= " + expense + ", total= " + getTotal() + '}';
    }

}
