package New_main_gui;

import Additional.Contact_Us;
import Additional.Members;
import Additional.Note;
import java.awt.Color;
import View.CalendarView;
import Profile.Profile;
import attribute.user;
import Service_Menu.servicemenu;
import DashBoard.Dashboard;
import DashBoard.test3Data;
import Service_Menu.user_servicemenu;

public final class user_main extends javax.swing.JFrame {

    private user user;
    private Profile n = Profile.getInstance(user.getLoggedInUser());
    private user_servicemenu s;
    CalendarView cv;

    public user_main() {

    }

    public user_main(user user, Profile n) {
        this.user = user;
        this.n = n;
        this.s = new user_servicemenu();
        cv = new CalendarView(user);

        setUndecorated(true);
        initComponents();
        setBackground(new Color(0, 0, 0, 0));
        setLocationRelativeTo(null);
        if (user_menu1 != null) {
            user_menu1.initMoving(this);
        }
        user_menu1.setMain(this);

        jLayeredPane2.add(n);
        jLayeredPane2.add(cv);
        jLayeredPane2.add(s);

        n.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        cv.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        s.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        showPanel(n);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new New_main_gui.PanelBorder();
        jLayeredPane2 = new javax.swing.JLayeredPane();
        user_menu1 = new component.user_menu();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jLayeredPane2Layout = new javax.swing.GroupLayout(jLayeredPane2);
        jLayeredPane2.setLayout(jLayeredPane2Layout);
        jLayeredPane2Layout.setHorizontalGroup(
            jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1065, Short.MAX_VALUE)
        );
        jLayeredPane2Layout.setVerticalGroup(
            jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(user_menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLayeredPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLayeredPane2)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(user_menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jMenu1.setText("Additional");
        jMenu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu1ActionPerformed(evt);
            }
        });

        jMenuItem1.setText("Note");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem1);

        jMenuItem2.setText("Members");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem2);

        jMenuItem3.setText("Contact us");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem3);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        Note noteFrame = new Note();
        jLayeredPane2.add(noteFrame, javax.swing.JLayeredPane.DEFAULT_LAYER);
        noteFrame.setVisible(true);
        try {
            noteFrame.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        Members member = new Members();
        jLayeredPane2.add(member, javax.swing.JLayeredPane.DEFAULT_LAYER);
        member.setVisible(true);
        try {
            member.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        Contact_Us cs = new Contact_Us();
        jLayeredPane2.add(cs, javax.swing.JLayeredPane.DEFAULT_LAYER);
        cs.setVisible(true);
        try {
            cs.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu1ActionPerformed

    }//GEN-LAST:event_jMenu1ActionPerformed
    public void showPanel(javax.swing.JPanel panel) {
        n.setVisible(false);
        cv.setVisible(false);
        s.setVisible(false);
        panel.setVisible(true);
    }

    public void refresh() {
        if (user != null) {
            n = n.getInstance(user);
            n.setTable(user);
            n.revalidate();
            n.repaint();
            System.out.println("rees");
        }

    }

    public user_servicemenu getS() {
        return s;
    }

    public void setS(user_servicemenu s) {
        this.s = s;
    }

    public CalendarView getCv() {
        return cv;
    }

    public void setCv(CalendarView cv) {
        this.cv = cv;
    }

    public Profile getN() {
        return n;
    }

    public void setN(Profile n) {
        this.n = n;
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {

            attribute.user tempUser = new attribute.user();
            tempUser.setUsername("TestUser");
            new user_main(tempUser, Profile.getInstance(tempUser)).setVisible(true);
        });
    }

    public void disposeFrame() {
        this.dispose();
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane jLayeredPane2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private New_main_gui.PanelBorder panelBorder1;
    private component.user_menu user_menu1;
    // End of variables declaration//GEN-END:variables
}
