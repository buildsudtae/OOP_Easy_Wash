package attribute;

import DashBoard.Dashboard;
import javax.swing.JOptionPane;
import Data.Data;
import Profile.Profile;
import javax.swing.ImageIcon;
import login_main.MainLogin;

public class user implements ID {

    private String username;
    private String surname;
    private String password;
    private String conpass;
    private Data data;
    private String phonenumber;
    private ImageIcon pic;
    private static user loggedInUser;
    private ID idHandler; 

    public user() {
        this("", "", "", "", "", null, null);
    }
    

    public user(String username, String password) {
        this(username, "", password, "", "", null, null);

    }

    public user(String username, String surname, String password, String conpass, String phonenumber) {
        this(username, surname, password, conpass, phonenumber, null, null);

    }
    

    public user(String username, String surname, String password, String conpass, String phonenumber, ImageIcon pic) {
        this(username, surname, password, conpass, phonenumber, pic, null);
        loggedInUser = this;
    }
    
    public user(String username, String surname, String password, String conpass, String phonenumber, ImageIcon pic, ID idHandler) {
        this.username = username;
        this.surname = surname;
        this.password = password;
        this.conpass = conpass;
        this.phonenumber = phonenumber;
        this.idHandler = idHandler;
    }
    
    public user(ID idHandler) {
        this("", "", "", "", "", null, idHandler);
    }

    public static user getLoggedInUser() {
        return loggedInUser;
    }

    @Override
    public void register(String username, String surname, String password, String conpass, String phonenumber) {
        if (username.equals("") || username.length() <= 6) {
            JOptionPane.showMessageDialog(null, "username must than 6 letter.", "", JOptionPane.DEFAULT_OPTION);
        } else if (surname.equals("") || surname.length() <= 6) {
            JOptionPane.showMessageDialog(null, "surname must than 6 letter.", "", JOptionPane.DEFAULT_OPTION);
        } else if (phonenumber.equals("") || phonenumber.length() != 10) {
            JOptionPane.showMessageDialog(null, "phone should be 10 letter.", "", JOptionPane.DEFAULT_OPTION);
        } else {
            if (this.password.equals(conpass)) {
                boolean regis = Data.registerUser(surname, username, password, phonenumber);
                if (regis == true) {
                    if (!username.contains("admin")) {
                        New_main_gui.user_main mainWindow = new New_main_gui.user_main(this, Profile.getInstance(this));
                        mainWindow.setVisible(true);
                    } else {
                        New_main_gui.main mainWindow = new New_main_gui.main(this, Dashboard.getInstance(), Profile.getInstance(this));
                        mainWindow.setVisible(true);
                    }
                    MainLogin.closeWindow();
                }
            } else {
                JOptionPane.showMessageDialog(null, "confirm is invaild", "", JOptionPane.DEFAULT_OPTION);
            }
        }
    }

    @Override
    public void login(String username, String password) {
        boolean log = Data.loginUser(this, username, password);

        if (log) {
            loggedInUser = this;
            if (!username.contains("admin")) {
                New_main_gui.user_main mainWindow = new New_main_gui.user_main(this, Profile.getInstance(user.getLoggedInUser()));
                mainWindow.setVisible(true);
            } else {
                New_main_gui.main mainWindow = new New_main_gui.main(this, Dashboard.getInstance(), Profile.getInstance(user.getLoggedInUser()));
                mainWindow.setVisible(true);
            }
            MainLogin.closeWindow();
        } else {
            JOptionPane.showMessageDialog(null, "Login failed!", "", JOptionPane.DEFAULT_OPTION);
        }
    }

    public String getConpass() {
        return conpass;
    }

    public void setConpass(String conpass) {
        this.conpass = conpass;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public ImageIcon getPic() {
        return pic;
    }

    public void setPic(ImageIcon pic) {
        this.pic = pic;
    }

}
