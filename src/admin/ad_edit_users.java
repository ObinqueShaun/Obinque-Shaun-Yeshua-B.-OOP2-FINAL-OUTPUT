/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin;

import config.config;
import java.awt.Color;
import start.confirm_logout;
import users.usersProfile;
import start.edit_account;
import start.edit_profile;

/**
 *
 * @author User
 */
public class ad_edit_users extends javax.swing.JFrame {

    /**
     * Creates new form ad_edit_users
     */
    public ad_edit_users() {
        initComponents();

        uTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "Username", "First Name", "Middle Name", "Last Name", "Role", "Status"
            }
        ) {
            public boolean isCellEditable(int row, int column) {
                return column != 0;
            }
        });

        loadUsers("", "All Users");
        tableClickListener();

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                loadUsers(jTextField1.getText(), role_filter.getSelectedItem().toString());
            }
        });
    }
    
    Color logout_color = new Color(192, 57, 43);
    Color logout_color2 = new Color(255,76,48);
    Color users_color = new Color(255,255,255);
    Color users_color2 = new Color(204,204,204);
    Color icon_color = new Color(0,181,204);
    Color icon_color2 = new Color(3,138,255);
    Color back_color = new Color(204,51,0);
    
    private int selectedUserId = -1;
    
    public void loadUsers(String keyword, String role) {
    config con = new config();

    String sql = "SELECT u_id, u_name, f_name, m_name, l_name, role, account_status "
               + "FROM tbl_accounts WHERE 1=1";

    // 🔍 Search filter
    if (keyword != null && !keyword.isEmpty()) {
        sql += " AND (u_id LIKE '%" + keyword + "%' "
             + "OR u_name LIKE '%" + keyword + "%')";
    }

    // 👤 Role filter
    if (role != null && !role.equals("All Users")) {
        sql += " AND role = '" + role + "'";
    }

    sql += " ORDER BY u_id ASC";

    con.displayData(sql, uTable);
}
    
    private void tableClickListener() {
    uTable.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int row = uTable.getSelectedRow();

            if (row >= 0) {
                selectedUserId = Integer.parseInt(
                        uTable.getValueAt(row, 0).toString()
                );
                System.out.println("Selected ID: " + selectedUserId);
            }
        }
    });
}
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        home = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        edit_btn = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        logout = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        ad_profile = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        appointment = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        user = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        add_btn = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        ad_back = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        uTable = new javax.swing.JTable();
        delete = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        update = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        search = new javax.swing.JPanel();
        search_enter = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        banning = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        refresh = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        role_filter = new javax.swing.JComboBox<>();
        role_switch = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));
        jPanel2.setLayout(null);

        home.setBackground(new java.awt.Color(255, 255, 255));
        home.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                homeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                homeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                homeMouseExited(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("HOME");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout homeLayout = new javax.swing.GroupLayout(home);
        home.setLayout(homeLayout);
        homeLayout.setHorizontalGroup(
            homeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(homeLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );
        homeLayout.setVerticalGroup(
            homeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(homeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.add(home);
        home.setBounds(0, 70, 190, 52);

        jPanel4.setBackground(new java.awt.Color(8, 97, 150));
        jPanel4.setLayout(null);

        edit_btn.setBackground(new java.awt.Color(204, 204, 204));
        edit_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                edit_btnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                edit_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                edit_btnMouseExited(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("EDIT USERS");

        javax.swing.GroupLayout edit_btnLayout = new javax.swing.GroupLayout(edit_btn);
        edit_btn.setLayout(edit_btnLayout);
        edit_btnLayout.setHorizontalGroup(
            edit_btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(edit_btnLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );
        edit_btnLayout.setVerticalGroup(
            edit_btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(edit_btnLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(edit_btn);
        edit_btn.setBounds(0, 150, 190, 52);

        logout.setBackground(new java.awt.Color(255, 76, 48));
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutMouseExited(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("LOGOUT");

        javax.swing.GroupLayout logoutLayout = new javax.swing.GroupLayout(logout);
        logout.setLayout(logoutLayout);
        logoutLayout.setHorizontalGroup(
            logoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, logoutLayout.createSequentialGroup()
                .addContainerGap(48, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
        );
        logoutLayout.setVerticalGroup(
            logoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(logoutLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(logout);
        logout.setBounds(0, 450, 190, 52);

        ad_profile.setBackground(new java.awt.Color(255, 255, 255));
        ad_profile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ad_profileMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ad_profileMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ad_profileMouseExited(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("YOUR PROFILE");

        javax.swing.GroupLayout ad_profileLayout = new javax.swing.GroupLayout(ad_profile);
        ad_profile.setLayout(ad_profileLayout);
        ad_profileLayout.setHorizontalGroup(
            ad_profileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ad_profileLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel13)
                .addContainerGap(28, Short.MAX_VALUE))
        );
        ad_profileLayout.setVerticalGroup(
            ad_profileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ad_profileLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(ad_profile);
        ad_profile.setBounds(0, 400, 190, 52);

        appointment.setBackground(new java.awt.Color(255, 255, 255));
        appointment.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                appointmentMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                appointmentMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                appointmentMouseExited(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("APPOINTMENTS");

        javax.swing.GroupLayout appointmentLayout = new javax.swing.GroupLayout(appointment);
        appointment.setLayout(appointmentLayout);
        appointmentLayout.setHorizontalGroup(
            appointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
        );
        appointmentLayout.setVerticalGroup(
            appointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(appointmentLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(appointment);
        appointment.setBounds(0, 200, 190, 52);

        user.setBackground(new java.awt.Color(255, 255, 255));
        user.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                userMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                userMouseExited(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ALL USERS");

        javax.swing.GroupLayout userLayout = new javax.swing.GroupLayout(user);
        user.setLayout(userLayout);
        userLayout.setHorizontalGroup(
            userLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(47, Short.MAX_VALUE))
        );
        userLayout.setVerticalGroup(
            userLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(user);
        user.setBounds(0, 100, 190, 52);

        add_btn.setBackground(new java.awt.Color(255, 255, 255));
        add_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                add_btnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                add_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                add_btnMouseExited(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("ADD");

        javax.swing.GroupLayout add_btnLayout = new javax.swing.GroupLayout(add_btn);
        add_btn.setLayout(add_btnLayout);
        add_btnLayout.setHorizontalGroup(
            add_btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(add_btnLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(47, Short.MAX_VALUE))
        );
        add_btnLayout.setVerticalGroup(
            add_btnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(add_btnLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(add_btn);
        add_btn.setBounds(0, 50, 190, 52);

        jPanel2.add(jPanel4);
        jPanel4.setBounds(0, 70, 190, 500);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/profile.png"))); // NOI18N
        jPanel2.add(jLabel8);
        jLabel8.setBounds(10, 10, 50, 50);

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 570));

        jPanel3.setBackground(new java.awt.Color(51, 153, 255));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("EDIT USERS' INFORMATION");

        ad_back.setBackground(new java.awt.Color(204, 51, 0));
        ad_back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ad_backMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ad_backMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ad_backMouseExited(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("< BACK");

        javax.swing.GroupLayout ad_backLayout = new javax.swing.GroupLayout(ad_back);
        ad_back.setLayout(ad_backLayout);
        ad_backLayout.setHorizontalGroup(
            ad_backLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ad_backLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        ad_backLayout.setVerticalGroup(
            ad_backLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ad_backLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 381, Short.MAX_VALUE)
                .addComponent(ad_back, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(ad_back, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 0, 930, 70));

        uTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(uTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 850, 310));

        delete.setBackground(new java.awt.Color(255, 76, 48));
        delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                deleteMouseClicked(evt);
            }
        });
        delete.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("DELETE");
        delete.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 100, 40));

        jPanel1.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 490, 160, 60));

        update.setBackground(new java.awt.Color(46, 204, 113));
        update.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                updateMouseClicked(evt);
            }
        });
        update.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("UPDATE");
        update.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 100, 40));

        jPanel1.add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 490, 160, 60));

        search.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        search_enter.setBackground(new java.awt.Color(204, 204, 204));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search-client.png"))); // NOI18N

        javax.swing.GroupLayout search_enterLayout = new javax.swing.GroupLayout(search_enter);
        search_enter.setLayout(search_enterLayout);
        search_enterLayout.setHorizontalGroup(
            search_enterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(search_enterLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        search_enterLayout.setVerticalGroup(
            search_enterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, search_enterLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel11))
        );

        search.add(search_enter, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 0, 70, 50));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        search.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 390, 30));

        jPanel1.add(search, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, 480, 50));

        banning.setBackground(new java.awt.Color(255, 255, 51));
        banning.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                banningMouseClicked(evt);
            }
        });
        banning.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("ACCOUNT STATUS");
        banning.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 160, 40));

        jPanel1.add(banning, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 490, 160, 60));

        refresh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                refreshMouseClicked(evt);
            }
        });
        refresh.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/refresh.png"))); // NOI18N
        refresh.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel1.add(refresh, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 80, 70, 70));

        role_filter.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        role_filter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Users", "User", "Doctor", "Nurse", "Admin" }));
        role_filter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                role_filterMouseClicked(evt);
            }
        });
        role_filter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                role_filterActionPerformed(evt);
            }
        });
        jPanel1.add(role_filter, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 100, 110, 30));

        role_switch.setBackground(new java.awt.Color(51, 153, 255));
        role_switch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                role_switchMouseClicked(evt);
            }
        });
        role_switch.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("ROLE SWITCH");
        role_switch.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 160, 40));

        jPanel1.add(role_switch, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 490, 160, 60));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void homeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeMouseClicked
        adminDashboard ad = new adminDashboard();
        ad.setVisible(true);
        ad.pack();
        ad.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_homeMouseClicked

    private void homeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeMouseEntered
        home.setBackground(users_color2);
    }//GEN-LAST:event_homeMouseEntered

    private void homeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeMouseExited
        home.setBackground(users_color);
    }//GEN-LAST:event_homeMouseExited

    private void userMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userMouseClicked
        new ad_user().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_userMouseClicked

    private void userMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userMouseEntered
        user.setBackground(users_color);
    }//GEN-LAST:event_userMouseEntered

    private void userMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userMouseExited
        user.setBackground(users_color2);
    }//GEN-LAST:event_userMouseExited

    private void edit_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_edit_btnMouseEntered
        edit_btn.setBackground(users_color);
    }//GEN-LAST:event_edit_btnMouseEntered

    private void edit_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_edit_btnMouseExited
        edit_btn.setBackground(users_color2);
    }//GEN-LAST:event_edit_btnMouseExited

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        new confirm_logout(this).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_logoutMouseClicked

    private void logoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseEntered
        logout.setBackground(logout_color);
    }//GEN-LAST:event_logoutMouseEntered

    private void logoutMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseExited
        logout.setBackground(logout_color2);
    }//GEN-LAST:event_logoutMouseExited

    private void ad_profileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ad_profileMouseClicked
        new usersProfile(config.Session.userId, this).setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_ad_profileMouseClicked

    private void ad_profileMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ad_profileMouseEntered
        ad_profile.setBackground(users_color2);
    }//GEN-LAST:event_ad_profileMouseEntered

    private void ad_profileMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ad_profileMouseExited
        ad_profile.setBackground(users_color);
    }//GEN-LAST:event_ad_profileMouseExited

    private void ad_backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ad_backMouseClicked
        new ad_edit().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ad_backMouseClicked

    private void ad_backMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ad_backMouseEntered
        ad_back.setBackground(logout_color2);
    }//GEN-LAST:event_ad_backMouseEntered

    private void ad_backMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ad_backMouseExited
        ad_back.setBackground(back_color);
    }//GEN-LAST:event_ad_backMouseExited

    private void appointmentMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_appointmentMouseClicked
        new ad_appointments().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_appointmentMouseClicked

    private void appointmentMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_appointmentMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_appointmentMouseEntered

    private void appointmentMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_appointmentMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_appointmentMouseExited

    private void updateMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_updateMouseClicked
        int row = uTable.getSelectedRow();

        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select a user first.");
            return;
        }

        selectedUserId = Integer.parseInt(uTable.getValueAt(row, 0).toString());

        String[] options = {"Edit Profile", "Edit Account", "Cancel"};

        int choice = javax.swing.JOptionPane.showOptionDialog(
                this,
                "What do you want to update?",
                "Select Update Type",
                javax.swing.JOptionPane.DEFAULT_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            ad_edit_profile ep = new ad_edit_profile(selectedUserId, this);
            ep.setVisible(true);
            this.setVisible(false);
        } 
        else if (choice == 1) {
            edit_account ea = new edit_account(selectedUserId, this);
            ea.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_updateMouseClicked

    private void deleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deleteMouseClicked
        if (selectedUserId == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select a user first.");
            return;
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Delete this user?",
                "Confirm",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {

            try (java.sql.Connection conn = config.connectDB();
                 java.sql.PreparedStatement ps =
                         conn.prepareStatement("DELETE FROM tbl_accounts WHERE u_id=?")) {

                ps.setInt(1, selectedUserId);
                ps.executeUpdate();

                javax.swing.JOptionPane.showMessageDialog(this, "User deleted.");

                selectedUserId = -1;
                loadUsers("", "All Users");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_deleteMouseClicked

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
            String keyword = jTextField1.getText();
            String role = role_filter.getSelectedItem().toString();
            loadUsers(keyword, role);
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void edit_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_edit_btnMouseClicked
        new ad_edit_users().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_edit_btnMouseClicked

    private void add_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_add_btnMouseClicked
        new add_user_dashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_add_btnMouseClicked

    private void add_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_add_btnMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_add_btnMouseEntered

    private void add_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_add_btnMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_add_btnMouseExited

    private void banningMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_banningMouseClicked
        if (selectedUserId == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Select a user first.");
        return;
    }

    try (java.sql.Connection conn = config.connectDB()) {

        // 🔹 Get current status
        String checkSql = "SELECT account_status FROM tbl_accounts WHERE u_id=?";
        java.sql.PreparedStatement checkPs = conn.prepareStatement(checkSql);
        checkPs.setInt(1, selectedUserId);
        java.sql.ResultSet rs = checkPs.executeQuery();

        if (rs.next()) {
            String currentStatus = rs.getString("account_status");

            String newStatus;
            String actionText;

            // 🔁 Toggle logic
            if ("Active".equalsIgnoreCase(currentStatus)) {
                newStatus = "Inactive"; // Ban
                actionText = "ban";
            } else {
                newStatus = "Active"; // Unban
                actionText = "unban";
            }

            int confirm = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to " + actionText + " this user?",
                    "Confirm",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirm != javax.swing.JOptionPane.YES_OPTION) return;

            // 🔹 Update status
            String updateSql = "UPDATE tbl_accounts SET account_status=? WHERE u_id=?";
            java.sql.PreparedStatement ps = conn.prepareStatement(updateSql);
            ps.setString(1, newStatus);
            ps.setInt(2, selectedUserId);
            ps.executeUpdate();

            javax.swing.JOptionPane.showMessageDialog(this,
                    "User successfully " + (actionText.equals("ban") ? "banned." : "unbanned."));

            // 🔄 Refresh table after change
            loadUsers("", "All Users");

            selectedUserId = -1;
        }

    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_banningMouseClicked

    private void refreshMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_refreshMouseClicked
        loadUsers("", "All Users");
        role_filter.setSelectedIndex(0);
        selectedUserId = -1; // reset selection

        javax.swing.JOptionPane.showMessageDialog(this, "Table refreshed.");
    }//GEN-LAST:event_refreshMouseClicked

    private void role_filterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_role_filterMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_role_filterMouseClicked

    private void role_filterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_role_filterActionPerformed
        String selectedRole = role_filter.getSelectedItem().toString();
        String keyword = jTextField1.getText();

        loadUsers(keyword, selectedRole);
    }//GEN-LAST:event_role_filterActionPerformed

    private void role_switchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_role_switchMouseClicked
         if (selectedUserId == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Select a user first.");
        return;
    }

    String[] roles = {"User", "Doctor", "Nurse", "Admin"};

    try (java.sql.Connection conn = config.connectDB()) {

        // 🔍 Get current role
        String checkSql = "SELECT role FROM tbl_accounts WHERE u_id=?";
        java.sql.PreparedStatement checkPs = conn.prepareStatement(checkSql);
        checkPs.setInt(1, selectedUserId);
        java.sql.ResultSet rs = checkPs.executeQuery();

        if (rs.next()) {
            String currentRole = rs.getString("role");

            while (true) { // 🔁 LOOP until valid selection or cancel

                String selectedRole = (String) javax.swing.JOptionPane.showInputDialog(
                        this,
                        "Select new role:",
                        "Role Switch",
                        javax.swing.JOptionPane.QUESTION_MESSAGE,
                        null,
                        roles,
                        roles[0]
                );

                // ❌ Cancel pressed
                if (selectedRole == null) return;

                // ⚠️ Same role → show message BUT DO NOT EXIT
                if (currentRole.equalsIgnoreCase(selectedRole)) {
                    javax.swing.JOptionPane.showMessageDialog(
                            this,
                            "This account is already assigned to the role: " + currentRole
                    );
                    continue; // 🔁 go back to role selection dialog
                }

                // ✅ Confirm change
                int confirm = javax.swing.JOptionPane.showConfirmDialog(
                        this,
                        "Change role from " + currentRole + " to " + selectedRole + "?",
                        "Confirm Role Change",
                        javax.swing.JOptionPane.YES_NO_OPTION
                );

                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    continue; // 🔁 go back again instead of exiting
                }

                // 🔄 Update role
                String updateSql = "UPDATE tbl_accounts SET role=? WHERE u_id=?";
                java.sql.PreparedStatement ps = conn.prepareStatement(updateSql);
                ps.setString(1, selectedRole);
                ps.setInt(2, selectedUserId);
                ps.executeUpdate();

                javax.swing.JOptionPane.showMessageDialog(this, "Role updated successfully!");

                loadUsers("", "All Users");
                selectedUserId = -1;

                break; // ✅ exit loop after success
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_role_switchMouseClicked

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
            java.util.logging.Logger.getLogger(ad_edit_users.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ad_edit_users.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ad_edit_users.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ad_edit_users.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ad_edit_users().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel ad_back;
    private javax.swing.JPanel ad_profile;
    private javax.swing.JPanel add_btn;
    private javax.swing.JPanel appointment;
    private javax.swing.JPanel banning;
    private javax.swing.JPanel delete;
    private javax.swing.JPanel edit_btn;
    private javax.swing.JPanel home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel refresh;
    private javax.swing.JComboBox<String> role_filter;
    private javax.swing.JPanel role_switch;
    private javax.swing.JPanel search;
    private javax.swing.JPanel search_enter;
    private javax.swing.JTable uTable;
    private javax.swing.JPanel update;
    private javax.swing.JPanel user;
    // End of variables declaration//GEN-END:variables
}
