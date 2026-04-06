package attribute;

public abstract class Booking {

    private int bookingId;
    private String name;
    private String phone;
    private String liscense;
    private String brand;
    private String pick;
    private String time;
    private Double price;
    private String process;

    public Booking(String name, String phone, String liscense, String brand, String pick, String time, Double price, String process) {
        this.name = name;
        this.phone = phone;
        this.liscense = liscense;
        this.brand = brand;
        this.pick = pick;
        this.price = price;
        this.time = time;
        this.process = process;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getPick() {
        return pick;
    }

    public void setPick(String pick) {
        this.pick = pick;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }

    public String getLiscense() {
        return liscense;
    }

    public void setLiscense(String liscense) {
        this.liscense = liscense;
    }

}
