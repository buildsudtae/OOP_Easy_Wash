package DashBoard;

public class freq {

    private String date;
    private int frequency;

    public freq(String date, int frequency) {
        this.date = date;
        this.frequency = frequency;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    @Override
    public String toString() {
        return "freq{" + "date=" + date + ", frequency=" + frequency + '}';
    }

}
