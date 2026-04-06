package Additional;

import java.io.*;
import javax.swing.*;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class Note extends JInternalFrame {

    private JTextArea textArea;

    public Note() {
        super("Note", true, true, true, true);
        initComponents();
        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                if (!confirmAndSaveNote()) {
                    setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
                } else {
                    dispose();
                }
            }
        });
    }

    private void initComponents() {
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> openNote());

        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> saveNote());

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        menuBar.add(fileMenu);

        setJMenuBar(menuBar);

        // Set layout and add components
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        setSize(500, 400);
        setVisible(true);
    }

    private boolean confirmAndSaveNote() {
        int option = JOptionPane.showConfirmDialog(this, "Do you want to save file?", "Save", JOptionPane.YES_NO_CANCEL_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            return saveNote();
        } else if (option == JOptionPane.CANCEL_OPTION) {
            return false;
        }
        return true;
    }

    private boolean saveNote() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(this, "File saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                return true;
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "An error occurred while saving the file.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return false;
    }

    private void openNote() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                textArea.read(reader, null);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "There was an error opening the file.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
