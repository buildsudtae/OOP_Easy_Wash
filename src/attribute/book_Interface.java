package attribute;

interface book_Interface {

    public abstract void create_Book(int id, int serviceId, String image, String date);

    public abstract void cancel(int bookid);
}
