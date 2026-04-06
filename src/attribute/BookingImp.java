package attribute;

public class BookingImp extends Booking {

    public BookingImp(String name, String phone, String liscense, String brand, String pick, String time, Double price, String process) {
        super(name, phone, liscense, brand, pick, time, price, process);
    }

    public Booking getBookingData() {
        return this;
    }
}
