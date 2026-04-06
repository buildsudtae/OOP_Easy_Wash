package Additional;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Contact_Us extends JInternalFrame {

    private JTextArea ta;

    public Contact_Us() {
        super("Contact us", true, true, true, true);
        initComponents();
    }

    private void initComponents() {
        ta = new JTextArea("4 Soi Phraya Suren 13, Bang Chan Subdistrict, " + "\n" + "Khlong Sam Wa District, Bangkok 10510");
        ta.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(ta);

        // Set layout and add components
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        setSize(500, 400);
        setVisible(true);
    }
}
