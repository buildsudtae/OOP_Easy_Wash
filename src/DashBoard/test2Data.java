package DashBoard;

public class test2Data {

    private int id;
    private transient String Date;
    private transient String Name;
    private transient String phone;
    private transient String license;
    private transient String brand;
    private transient double income;
    private transient double expense;
    private transient String Month;
    private transient String service;
    private transient String timeServiceSchedule;

    public test2Data() {
        this.id = 0;
        this.Date = "";
        this.Name = "";
        this.income = 0;
        this.expense = 0;
    }

    public test2Data(int id, String Date, String Name, double income, double expense) {
        this.id = id;
        this.Date = Date;
        this.Name = Name;
        this.income = income;
        this.expense = expense;
    }

    public test2Data(int id, String Month, double income, double expense) {
        this.id = id;
        this.Month = Month;
        this.income = income;
        this.expense = expense;
    }

    public test2Data(int id, String Date, String Name, double income, double expense, String Month, String service) {
        this.id = id;
        this.Date = Date;
        this.Name = Name;
        this.income = income;
        this.expense = expense;
        this.Month = Month;
        this.service = service;
    }

    public test2Data(int id, String Date, String Name, String phone, String license, String brand, double income, double expense, String Month, String service, String timeServiceSchedule) {
        this.id = id;
        this.Date = Date;
        this.Name = Name;
        this.phone = phone;
        this.license = license;
        this.brand = brand;
        this.income = income;
        this.expense = expense;
        this.Month = Month;
        this.service = service;
        this.timeServiceSchedule = timeServiceSchedule;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public double getIncome() {
        return income;
    }

    public void addIncome(double income) {
        this.income += income;
    }

    public double getExpense() {
        return expense;
    }

    public void addExpense(double expense) {
        this.expense += expense;
    }

    public String getMonth() {
        return Month;
    }

    public void setMonth(String Month) {
        this.Month = Month;
    }

    public double getProfit() {
        return this.income - this.expense;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getTimeServiceSchedule() {
        return timeServiceSchedule;
    }

    public void setTimeServiceSchedule(String timeServiceSchedule) {
        this.timeServiceSchedule = timeServiceSchedule;
    }

    @Override
    public String toString() {
        return "test2Data{" + "id=" + id + ", Date=" + Date + ", Name=" + Name + ", phone=" + phone + ", license=" + license + ", brand=" + brand + ", income=" + income + ", expense=" + expense + ", Month=" + Month + ", service=" + service + ", timeServiceSchedule=" + timeServiceSchedule + '}';
    }

}
