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

public final class main extends javax.swing.JFrame {

    private user user;
    private Service_Menu.servicemenu s;
    private Dashboard t = Dashboard.getInstance();
    CalendarView cv;
    private Profile n = Profile.getInstance(user.getLoggedInUser());

    public main(user user, Dashboard t, Profile n) {
        this.user = user;
        this.n = n;
        this.s = new Service_Menu.servicemenu();
        this.t = t;
        cv = new CalendarView(user);

        setUndecorated(true);
        initComponents();
        setBackground(new Color(0, 0, 0, 0));
        setLocationRelativeTo(null);
        if (menu1 != null) {
            menu1.initMoving(this);
        }
        menu1.setMain(this);

        jLayeredPane2.add(n);
        jLayeredPane2.add(cv);
        jLayeredPane2.add(s);
        jLayeredPane2.add(t);

        n.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        cv.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        s.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        t.setBounds(0, 0, jLayeredPane2.getWidth(), jLayeredPane2.getHeight());
        showPanel(n);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();
        panelBorder1 = new New_main_gui.PanelBorder();
        menu1 = new component.Menu();
        jLayeredPane2 = new javax.swing.JLayeredPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();

        jMenu2.setText("File");
        jMenuBar2.add(jMenu2);

        jMenu3.setText("Edit");
        jMenuBar2.add(jMenu3);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jLayeredPane2Layout = new javax.swing.GroupLayout(jLayeredPane2);
        jLayeredPane2.setLayout(jLayeredPane2Layout);
        jLayeredPane2Layout.setHorizontalGroup(
            jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1065, Short.MAX_VALUE)
        );
        jLayeredPane2Layout.setVerticalGroup(
            jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 816, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLayeredPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu1, javax.swing.GroupLayout.DEFAULT_SIZE, 816, Short.MAX_VALUE)
            .addComponent(jLayeredPane2)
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

    private void jMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu1ActionPerformed

    }//GEN-LAST:event_jMenu1ActionPerformed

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

    public void showPanel(javax.swing.JPanel panel) {
        n.setVisible(false);
        cv.setVisible(false);
        s.setVisible(false);
        t.setVisible(false);
        panel.setVisible(true);
    }

    public void refresh() {
        if (t != null) {
            t.setDatas(new test3Data());
            t.refreshUI();
            t.revalidate();
            t.repaint();
            if (user != null) {
                n = n.getInstance(user);
                n.setTable(user);
                n.revalidate();
                n.repaint();

            }
        }
    }

    public servicemenu getS() {
        return s;
    }

    public void setS(servicemenu s) {
        this.s = s;
    }

    public Dashboard getT() {
        return t;
    }

    public void setT(Dashboard t) {
        this.t = t;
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
            new main(tempUser, Dashboard.getInstance(), Profile.getInstance(tempUser)).setVisible(true);
        });
    }

    public void disposeFrame() {
        this.dispose();
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane jLayeredPane2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private component.Menu menu1;
    private New_main_gui.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
