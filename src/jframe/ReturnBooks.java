package jframe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ReturnBooks extends javax.swing.JFrame {

   
    public ReturnBooks() {
        initComponents();
    }
    //fetch the issue book details from the database and display it to panel
    public void getIssueBookDetails(){
        
        int bookId = Integer.parseInt(txt_bookId.getText());
        int studentId = Integer.parseInt(txt_studentId.getText());
        
        try{
            Connection conn = DBConnection.getConnection();
            String sql = "Select*from issue_book where book_id =? and student_id = ? and status =? ";
           PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, bookId);
            pst.setInt(2, studentId);
            pst.setString(3, "pending");
            
            ResultSet rs = pst.executeQuery();
            if(rs.next()){
                
                issue_id.setText(rs.getString("id"));
                txt_book_name.setText(rs.getString("book_name"));
                student_name.setText(rs.getString("student_name"));
                issue_date.setText(rs.getString("issue_date"));
                due_date.setText(rs.getString("due_date"));
                lbl_error.setText("");
            }else{
                lbl_error.setText("No Record Found!");
                
                issue_id.setText("");
                txt_book_name.setText("");
                student_name.setText("");
                issue_date.setText("");
                due_date.setText("");
               
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    // return the book
    public boolean returnBook(){
        boolean isReturned = false;
        int bookId = Integer.parseInt(txt_bookId.getText());
        int studentId = Integer.parseInt(txt_studentId.getText());
        
        try{
            Connection conn = DBConnection.getConnection();
            String sql = "update issue_book set status= ? where student_id =? and book_id = ? and status = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "Returned");
            pst.setInt(2, studentId);
            pst.setInt(3, bookId);
            pst.setString(4, "pending");
            
            int rowCount = pst.executeUpdate();
          
            if(rowCount>0){
                isReturned = true;
            }else{
                isReturned = false;
            }
    }   catch (Exception e) {
            e.printStackTrace();
        }
        return isReturned;
    }
    //updating book count
    public void updateBookCount(){
        int bookId = Integer.parseInt(txt_bookId.getText());
        try{
            Connection conn = DBConnection.getConnection();
            String sql = "update book_details set book_quantity= book_quantity+1 where book_id = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, bookId);
            
            int rowCount = pst.executeUpdate();
          
            if(rowCount>0){
                 JOptionPane.showMessageDialog(this, "book count updated");
        }else{
               JOptionPane.showMessageDialog(this, "can't update book count"); 
                }
        }catch(Exception e){
                        e.printStackTrace(); 
                        }
    } 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainpanel = new javax.swing.JPanel();
        book_panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lbl_book_name = new javax.swing.JLabel();
        lbl_issue_id = new javax.swing.JLabel();
        lbl_due = new javax.swing.JLabel();
        lbl_author = new javax.swing.JLabel();
        issue_id = new javax.swing.JLabel();
        txt_book_name = new javax.swing.JLabel();
        quantity = new javax.swing.JLabel();
        student_name = new javax.swing.JLabel();
        lbl_error = new javax.swing.JLabel();
        due_date = new javax.swing.JLabel();
        issue_date = new javax.swing.JLabel();
        lbl_issue = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        book_id = new javax.swing.JLabel();
        student_id = new javax.swing.JLabel();
        rSMaterialButtonCircle6 = new rojerusan.RSMaterialButtonCircle();
        btn_find = new rojerusan.RSMaterialButtonCircle();
        txt_studentId = new app.bolivia.swing.JCTextField();
        txt_bookId = new app.bolivia.swing.JCTextField();
        btn_issue1 = new rojerusan.RSMaterialButtonCircle();
        jLabel3 = new javax.swing.JLabel();
        rSMaterialButtonCircle = new rojerusan.RSMaterialButtonCircle();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainpanel.setBackground(new java.awt.Color(255, 255, 255));
        mainpanel.setForeground(new java.awt.Color(0, 51, 51));
        mainpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        book_panel.setBackground(new java.awt.Color(0, 204, 204));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/icons8_Literature_100px_1.png"))); // NOI18N
        jLabel1.setText("Book Details");

        lbl_book_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_book_name.setText("Book Name:");

        lbl_issue_id.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_issue_id.setText("Issue Id:");

        lbl_due.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_due.setText("Due Date:");

        lbl_author.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_author.setText("Student Name:");

        issue_id.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        txt_book_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        quantity.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        student_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        lbl_error.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_error.setForeground(new java.awt.Color(102, 0, 0));

        due_date.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        issue_date.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        lbl_issue.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_issue.setText("Issue Date:");

        javax.swing.GroupLayout book_panelLayout = new javax.swing.GroupLayout(book_panel);
        book_panel.setLayout(book_panelLayout);
        book_panelLayout.setHorizontalGroup(
            book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(book_panelLayout.createSequentialGroup()
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(book_panelLayout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(lbl_error, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_issue_id, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_book_name)
                            .addComponent(lbl_author)
                            .addComponent(lbl_issue)
                            .addComponent(lbl_due))
                        .addGap(34, 34, 34)
                        .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(issue_id, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(book_panelLayout.createSequentialGroup()
                                    .addGap(192, 192, 192)
                                    .addComponent(quantity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(due_date, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(book_panelLayout.createSequentialGroup()
                                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txt_book_name, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(student_name, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(issue_date, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE))
                                .addGap(23, 23, 23)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        book_panelLayout.setVerticalGroup(
            book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(book_panelLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(37, 37, 37)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_issue_id, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(issue_id, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_book_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_book_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_author, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(student_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_issue, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(issue_date, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lbl_due, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(due_date, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                        .addComponent(quantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)))
                .addComponent(lbl_error, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        mainpanel.add(book_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 60, 340, 520));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 27)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 0, 0));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/icons8_Books_52px_1.png"))); // NOI18N
        jLabel2.setText("RETURN BOOKS");
        mainpanel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 50, 290, 60));

        book_id.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        book_id.setForeground(new java.awt.Color(0, 51, 51));
        book_id.setText("Book Id:");
        mainpanel.add(book_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 190, 100, 20));

        student_id.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        student_id.setForeground(new java.awt.Color(0, 51, 51));
        student_id.setText("Student Id:");
        mainpanel.add(student_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 250, 110, 30));

        rSMaterialButtonCircle6.setBackground(new java.awt.Color(102, 0, 0));
        rSMaterialButtonCircle6.setText("BACK");
        rSMaterialButtonCircle6.setFont(new java.awt.Font("Roboto Medium", 1, 20)); // NOI18N
        rSMaterialButtonCircle6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonCircle6ActionPerformed(evt);
            }
        });
        mainpanel.add(rSMaterialButtonCircle6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1220, 850, 200, 60));

        btn_find.setBackground(new java.awt.Color(153, 153, 0));
        btn_find.setForeground(new java.awt.Color(204, 255, 255));
        btn_find.setText("FIND");
        btn_find.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btn_find.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_findActionPerformed(evt);
            }
        });
        mainpanel.add(btn_find, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 330, 200, 50));

        txt_studentId.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(153, 255, 255)));
        txt_studentId.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txt_studentId.setPlaceholder("Enter Student ID");
        txt_studentId.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_studentIdFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_studentIdFocusLost(evt);
            }
        });
        txt_studentId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_studentIdActionPerformed(evt);
            }
        });
        mainpanel.add(txt_studentId, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 250, 220, -1));

        txt_bookId.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(153, 255, 255)));
        txt_bookId.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txt_bookId.setPlaceholder("Enter Book ID");
        txt_bookId.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_bookIdFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_bookIdFocusLost(evt);
            }
        });
        mainpanel.add(txt_bookId, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 180, 220, -1));

        btn_issue1.setBackground(new java.awt.Color(0, 0, 51));
        btn_issue1.setForeground(new java.awt.Color(204, 255, 255));
        btn_issue1.setText("RETURN BOOK");
        btn_issue1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btn_issue1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_issue1ActionPerformed(evt);
            }
        });
        mainpanel.add(btn_issue1, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 400, 240, 50));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/library-2.png"))); // NOI18N
        jLabel3.setText("jLabel3");
        mainpanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 460, 370));

        rSMaterialButtonCircle.setBackground(new java.awt.Color(102, 0, 0));
        rSMaterialButtonCircle.setText("BACK");
        rSMaterialButtonCircle.setFont(new java.awt.Font("Roboto Medium", 1, 20)); // NOI18N
        rSMaterialButtonCircle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonCircleActionPerformed(evt);
            }
        });
        mainpanel.add(rSMaterialButtonCircle, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 580, 100, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainpanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1298, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainpanel, javax.swing.GroupLayout.PREFERRED_SIZE, 631, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        setSize(new java.awt.Dimension(1312, 668));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rSMaterialButtonCircle6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle6ActionPerformed
        this.setVisible(false);
        HomePage home = new HomePage();
        home.setVisible(true);
        dispose();
    }//GEN-LAST:event_rSMaterialButtonCircle6ActionPerformed

    private void txt_studentIdFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_studentIdFocusGained
            
    }//GEN-LAST:event_txt_studentIdFocusGained

    private void txt_studentIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_studentIdFocusLost
            
    }//GEN-LAST:event_txt_studentIdFocusLost
    
    private void txt_bookIdFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_bookIdFocusGained
      
    }//GEN-LAST:event_txt_bookIdFocusGained

    private void txt_bookIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_bookIdFocusLost
        
        
    }//GEN-LAST:event_txt_bookIdFocusLost

    private void txt_studentIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_studentIdActionPerformed

    }//GEN-LAST:event_txt_studentIdActionPerformed

    private void btn_findActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_findActionPerformed
       getIssueBookDetails();
    }//GEN-LAST:event_btn_findActionPerformed

    private void btn_issue1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_issue1ActionPerformed
        if(returnBook()== true){
            JOptionPane.showMessageDialog(this, " Book Returned Succesfully");
            updateBookCount();
        }else{
                 JOptionPane.showMessageDialog(this, " Book Returned Failed");
        }
    }//GEN-LAST:event_btn_issue1ActionPerformed

    private void rSMaterialButtonCircleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircleActionPerformed
        this.setVisible(false);
        HomePage home = new HomePage();
        home.setVisible(true);
        dispose();
    }//GEN-LAST:event_rSMaterialButtonCircleActionPerformed

    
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
            java.util.logging.Logger.getLogger(ReturnBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReturnBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReturnBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReturnBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReturnBooks().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel book_id;
    private javax.swing.JPanel book_panel;
    private rojerusan.RSMaterialButtonCircle btn_find;
    private rojerusan.RSMaterialButtonCircle btn_issue1;
    private javax.swing.JLabel due_date;
    private javax.swing.JLabel issue_date;
    private javax.swing.JLabel issue_id;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lbl_author;
    private javax.swing.JLabel lbl_book_name;
    private javax.swing.JLabel lbl_due;
    private javax.swing.JLabel lbl_error;
    private javax.swing.JLabel lbl_issue;
    private javax.swing.JLabel lbl_issue_id;
    private javax.swing.JPanel mainpanel;
    private javax.swing.JLabel quantity;
    private rojerusan.RSMaterialButtonCircle rSMaterialButtonCircle;
    private rojerusan.RSMaterialButtonCircle rSMaterialButtonCircle6;
    private javax.swing.JLabel student_id;
    private javax.swing.JLabel student_name;
    private app.bolivia.swing.JCTextField txt_bookId;
    private javax.swing.JLabel txt_book_name;
    private app.bolivia.swing.JCTextField txt_studentId;
    // End of variables declaration//GEN-END:variables

}