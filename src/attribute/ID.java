package attribute;

interface ID {

    public abstract void register(String username, String surname, String password, String conpass, String phonenumber);

    public abstract void login(String username, String password);
}