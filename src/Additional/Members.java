package Additional;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Members extends JInternalFrame {

    private JTextArea ta;

    public Members() {
        super("Members", true, true, true, true); // Title, resizable, closable, maximizable, iconifiable
        initComponents();
    }

    private void initComponents() {
        ta = new JTextArea("Jaturapat Kitiphokin 67070002"
                + "\n" + "Krittaphass U-hom 67070017"
                + "\n" + "Nattawut Thiprat 67070053"
                + "\n" + "Nuntawat Rodjanaphun 67070088"
                + "\n" + "Nippitch Konghuayrob 67070092"
                + "\n" + "Prapatpong Dawpradabwong 67070097"
                + "\n" + "Pornpipat Lalidwipas 67070109"
                + "\n" + "Sarojphan Sritalalai 67070181"
                + "\n" + "Arwitsakorn Tangpraditchai 67070200"
                + "\n" + "Jinnawat Ladloi 67070209");
        ta.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(ta);

        // Set layout and add components
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        setSize(500, 400);
        setVisible(true);
    }
}
