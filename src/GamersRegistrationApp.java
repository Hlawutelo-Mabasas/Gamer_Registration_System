import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class GamersRegistrationApp extends javax.swing.JFrame {

    private ArrayList<Gamer> gamerArrList = new ArrayList<Gamer>();

    private final BigDecimal AMATEUR_FEE = new BigDecimal("250.00");
    private final BigDecimal PROFESSIONAL_FEE = new BigDecimal("500.00");

    private final DecimalFormat moneyFormat = new DecimalFormat("0.00");

    public GamersRegistrationApp() {
        initComponents();

        populateAge();
        populateRank();
        populateCategory();

        radAmateur.setSelected(true);
        setAmateurState();

        taGamer.setEditable(false);
    }

    private void populateAge() {
        cmboAge.removeAllItems();
        cmboAge.addItem("select age");

        for (int i = 10; i <= 80; i++) {
            cmboAge.addItem(String.valueOf(i));
        }
    }

    private void populateRank() {
        cmboRank.removeAllItems();

        for (int i = 0; i <= 99; i++) {
            cmboRank.addItem(String.valueOf(i));
        }
    }

    private void populateCategory() {
        cmboCategory.removeAllItems();
        cmboCategory.addItem("1");
        cmboCategory.addItem("2");
        cmboCategory.addItem("3");
    }

    private void setAmateurState() {
        txtRegisteredYrs.setText("");
        txtRegisteredYrs.setEnabled(false);

        cmboRank.setEnabled(false);
        cmboCategory.setEnabled(true);
    }

    private void setProfessionalState() {
        txtRegisteredYrs.setEnabled(true);

        cmboRank.setEnabled(true);
        cmboCategory.setEnabled(false);
    }

    private String formatMoney(BigDecimal amount) {
        return "R " + moneyFormat.format(amount);
    }

    private BigDecimal getAmateurDisplayedFee(AmGamer am) {
        if (am.getCategory() == 1 && am.getAge() < 16) {
            return new BigDecimal("150.00");
        } else if (am.getCategory() == 1 && am.getAge() >= 16) {
            return new BigDecimal("175.00");
        } else if (am.getCategory() == 2) {
            return new BigDecimal("200.00");
        } else {
            return new BigDecimal("250.00");
        }
    }

    private void displaySingleAmateur(AmGamer am) {
        BigDecimal discount = am.calculateDiscount(AMATEUR_FEE);
        BigDecimal displayFee = getAmateurDisplayedFee(am);

        String output = "";
        output += "Display Gamers\n\n";
        output += String.format("%-12s %-12s %-20s %-10s %-18s %-12s%n",
                "Code", "ID number", "Name", "Category", "Registration fee", "Discount");

        output += String.format("%-12s %-12s %-20s %-10d %-18s %-12s%n",
                am.getCode(),
                am.getId(),
                am.getName(),
                am.getCategory(),
                formatMoney(displayFee),
                formatMoney(discount));

        taGamer.setText(output);
    }

    private void displaySingleProfessional(ProGamer pro) {
        BigDecimal discount = pro.calculateDiscount(PROFESSIONAL_FEE);

        String output = "";
        output += "Display Gamers\n\n";
        output += String.format("%-10s %-12s %-20s %-8s %-8s %-18s %-12s%n",
                "Code", "ID number", "Name", "Years", "Rank", "Registration fee", "Discount");

        output += String.format("%-10s %-12s %-20s %-8d %-8d %-18s %-12s%n",
                pro.getCode(),
                pro.getId(),
                pro.getName(),
                pro.getRegisteredYears(),
                pro.getRank(),
                formatMoney(PROFESSIONAL_FEE.subtract(discount)),
                formatMoney(discount));

        taGamer.setText(output);
    }

    private void clearControls() {
        txtID.setText("");
        txtName.setText("");
        txtRegisteredYrs.setText("");
        cmboAge.setSelectedIndex(0);
        cmboRank.setSelectedIndex(0);
        cmboCategory.setSelectedIndex(0);

        radAmateur.setSelected(true);
        setAmateurState();

        txtID.requestFocus();
    }

    private void displayAllGamers() {
        String output = "";

        output += "Professional gamers\n";
        output += String.format("%-10s %-12s %-20s %-8s %-8s %-18s %-12s%n",
                "Code", "ID number", "Name", "Years", "Rank", "Registration fee", "Discount");

        for (Gamer gamer : gamerArrList) {
            if (gamer instanceof ProGamer) {
                ProGamer pro = (ProGamer) gamer;
                BigDecimal discount = pro.calculateDiscount(PROFESSIONAL_FEE);

                output += String.format("%-10s %-12s %-20s %-8d %-8d %-18s %-12s%n",
                        pro.getCode(),
                        pro.getId(),
                        pro.getName(),
                        pro.getRegisteredYears(),
                        pro.getRank(),
                        formatMoney(PROFESSIONAL_FEE.subtract(discount)),
                        formatMoney(discount));
            }
        }

        output += "\n";
        output += "Amateur gamers\n";
        output += String.format("%-12s %-12s %-20s %-10s %-18s %-12s%n",
                "Code", "ID number", "Name", "Category", "Registration fee", "Discount");

        for (Gamer gamer : gamerArrList) {
            if (gamer instanceof AmGamer) {
                AmGamer am = (AmGamer) gamer;
                BigDecimal discount = am.calculateDiscount(AMATEUR_FEE);
                BigDecimal displayFee = getAmateurDisplayedFee(am);

                output += String.format("%-12s %-12s %-20s %-10d %-18s %-12s%n",
                        am.getCode(),
                        am.getId(),
                        am.getName(),
                        am.getCategory(),
                        formatMoney(displayFee),
                        formatMoney(discount));
            }
        }

        taGamer.setText(output);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        btngrpStatus = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        txtRegisteredYrs = new javax.swing.JTextField();
        cmboAge = new javax.swing.JComboBox<>();
        cmboRank = new javax.swing.JComboBox<>();
        cmboCategory = new javax.swing.JComboBox<>();
        pnlStatus = new javax.swing.JPanel();
        radAmateur = new javax.swing.JRadioButton();
        radProfessional = new javax.swing.JRadioButton();
        btnRegisterGamer = new javax.swing.JButton();
        btnViewAll = new javax.swing.JButton();
        scrGamer = new javax.swing.JScrollPane();
        taGamer = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("YourStudentNumber_Gamers_RegistrationApp"));

        jLabel1.setText("Gamer ID-number:");

        jLabel2.setText("Gamer name:");

        jLabel3.setText("Gamer age:");

        jLabel4.setText("Registered years:");

        jLabel5.setText("Rank:");

        jLabel6.setText("Category:");

        txtRegisteredYrs.setEnabled(false);

        cmboAge.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "select age" }));

        cmboRank.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "0" }));
        cmboRank.setEnabled(false);

        cmboCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1" }));

        pnlStatus.setBorder(javax.swing.BorderFactory.createTitledBorder("Gamer status"));

        btngrpStatus.add(radAmateur);
        radAmateur.setSelected(true);
        radAmateur.setText("Amateur");
        radAmateur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radAmateurActionPerformed(evt);
            }
        });

        btngrpStatus.add(radProfessional);
        radProfessional.setText("Professional");
        radProfessional.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radProfessionalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlStatusLayout = new javax.swing.GroupLayout(pnlStatus);
        pnlStatus.setLayout(pnlStatusLayout);
        pnlStatusLayout.setHorizontalGroup(
            pnlStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStatusLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radAmateur, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(radProfessional, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        pnlStatusLayout.setVerticalGroup(
            pnlStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStatusLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(radAmateur)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(radProfessional)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        btnRegisterGamer.setText("Register Gamer");
        btnRegisterGamer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterGamerActionPerformed(evt);
            }
        });

        btnViewAll.setText("View All");
        btnViewAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewAllActionPerformed(evt);
            }
        });

        taGamer.setEditable(false);
        taGamer.setColumns(20);
        taGamer.setRows(5);
        scrGamer.setViewportView(taGamer);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(scrGamer)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtID)
                            .addComponent(txtName)
                            .addComponent(txtRegisteredYrs)
                            .addComponent(cmboAge, 0, 258, Short.MAX_VALUE)
                            .addComponent(cmboRank, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmboCategory, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(pnlStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRegisterGamer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnViewAll, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmboAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRegisteredYrs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmboRank, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmboCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                        .addComponent(scrGamer, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(pnlStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRegisterGamer, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)
                        .addComponent(btnViewAll, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(103, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void radAmateurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radAmateurActionPerformed
        setAmateurState();
    }//GEN-LAST:event_radAmateurActionPerformed

    private void radProfessionalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radProfessionalActionPerformed
        setProfessionalState();
    }//GEN-LAST:event_radProfessionalActionPerformed

    private void btnRegisterGamerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterGamerActionPerformed
        try {
            String id = txtID.getText().trim();
            String name = txtName.getText().trim();

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter ID number and name.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (cmboAge.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this,
                        "Please select age.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int age = Integer.parseInt(cmboAge.getSelectedItem().toString());

            Gamer gamer;

            if (radProfessional.isSelected()) {
                String yearsText = txtRegisteredYrs.getText().trim();

                if (yearsText.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter registered years.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int registeredYears = Integer.parseInt(yearsText);
                int rank = Integer.parseInt(cmboRank.getSelectedItem().toString());

                gamer = new ProGamer(id, name, age, rank, registeredYears);
                gamerArrList.add(gamer);
                displaySingleProfessional((ProGamer) gamer);

            } else {
                int category = Integer.parseInt(cmboCategory.getSelectedItem().toString());

                gamer = new AmGamer(id, name, age, category);
                gamerArrList.add(gamer);
                displaySingleAmateur((AmGamer) gamer);
            }

            clearControls();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        displayAllGamers();
    }//GEN-LAST:event_btnViewAllActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GamersRegistrationApp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GamersRegistrationApp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GamersRegistrationApp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GamersRegistrationApp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GamersRegistrationApp().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegisterGamer;
    private javax.swing.JButton btnViewAll;
    private javax.swing.ButtonGroup btngrpStatus;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmboAge;
    private javax.swing.JComboBox<String> cmboCategory;
    private javax.swing.JComboBox<String> cmboRank;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel pnlStatus;
    private javax.swing.JRadioButton radAmateur;
    private javax.swing.JRadioButton radProfessional;
    private javax.swing.JScrollPane scrGamer;
    private javax.swing.JTextArea taGamer;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtRegisteredYrs;
    // End of variables declaration//GEN-END:variables
}
