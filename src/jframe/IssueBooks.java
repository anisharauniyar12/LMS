package jframe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class IssueBooks extends javax.swing.JFrame {

   
    public IssueBooks() {
        initComponents();
    }
 // to ftech the book details from the database and display it to book details panel
    public void getBookDetails(){
      int bookId = Integer.parseInt(txt_book_id.getText());
     
      try{
          Connection con =DBConnection.getConnection();
          PreparedStatement pst = con.prepareStatement("select * from book_details where book_id =?");
          pst.setInt(1,bookId);
          ResultSet rs = pst.executeQuery();
          
          if(rs.next()){
              id.setText(rs.getString("book_id"));
              isbn.setText(rs.getString("book_isbn"));
              book_name.setText(rs.getString("book_name"));
              author.setText(rs.getString("book_author"));
              publisher.setText(rs.getString("book_publication"));
              quantity.setText(rs.getString("book_quantity"));
              lbl_error.setText("");
          }else{
                    lbl_error.setText("Invalid Book Id!");
                   
                    id.setText("");
                   isbn.setText("");
                   book_name.setText("");
                   author.setText("");
                    publisher.setText("");
                    quantity.setText("");
                     }
      } catch (Exception e) {
          e.printStackTrace();
        }
          
    }
    
    // to ftech the student details from the database and display it to student details panel
    public void getStudentDetails(){
      int studentId = Integer.parseInt(txt_student_id.getText());
     
      try{
          Connection con =DBConnection.getConnection();
          PreparedStatement pst = con.prepareStatement("select * from student_details where student_id =?");
          pst.setInt(1,studentId);
          ResultSet rs = pst.executeQuery();
          
          if(rs.next()){
              std_id.setText(rs.getString("student_id"));
              std_name.setText(rs.getString("student_name"));
              std_gender.setText(rs.getString("gender"));
              std_course.setText(rs.getString("course"));
              std_semester.setText(rs.getString("semester"));
              std_branch.setText(rs.getString("branch"));
              lbl_student_error.setText("");
          }else{
              lbl_student_error.setText("Invalid Student Id!");
                  
              std_id.setText("");
              std_name.setText("");
              std_gender.setText("");
              std_course.setText("");
              std_semester.setText("");
              std_branch.setText("");
          }
               
      } catch (Exception e) {
          e.printStackTrace();
        }
        
    }
    //insert issue book details to database
    public boolean issuebook(){
        boolean isIssued = false;
    
        int bookId = Integer.parseInt(txt_book_id.getText());
        int studentId = Integer.parseInt(txt_student_id.getText());
        String bookName = book_name.getText();
        String studentName = std_name.getText();
        Date uIssueDate = issue_date.getDatoFecha();
        Date uDueDate = return_date.getDatoFecha();
        Long l1 = uIssueDate.getTime();
        Long l2 = uDueDate.getTime();
        java.sql.Date sIssueDate = new java.sql.Date(l1);
        java.sql.Date sDueDate = new java.sql.Date(l2);
        try{
            Connection conn= DBConnection.getConnection();
            String sql="insert into issue_book(book_id,book_name,student_id,student_name,"+"issue_date,due_date,status)values(?,?,?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1,bookId);
            pst.setString(2,bookName);
            pst.setInt(3,studentId);
            pst.setString(4,studentName);
            pst.setDate(5, sIssueDate);
            pst.setDate(6, sDueDate);
            pst.setString(7, "pending");    
            
            int rowCount = pst.executeUpdate();
            if(rowCount>0){
                isIssued = true;
            }else{
                isIssued = false;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return isIssued;
    }
    //updating book count
    public void updateBookCount(){
        int bookId = Integer.parseInt(txt_book_id.getText());
        try{
            Connection conn = DBConnection.getConnection();
            String sql = "update book_details set book_quantity= book_quantity-1 where book_id = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, bookId);
            
            int rowCount = pst.executeUpdate();
          
            if(rowCount>0){
                 JOptionPane.showMessageDialog(this, "book count updated");
                 int initialCount = Integer.parseInt(quantity.getText());
                 quantity.setText(Integer.toString(initialCount-1));
        }else{
               JOptionPane.showMessageDialog(this, "can't update book count"); 
                }
        }catch(Exception e){
                        e.printStackTrace(); 
                        }
    }
    //checking whether book already alocated or not
    public boolean isAlreadyIssued(){
        boolean isAlreadyIssued = false;
        int bookId = Integer.parseInt(txt_book_id.getText());
        int studentId = Integer.parseInt(txt_student_id.getText());
        
        try{
             Connection conn = DBConnection.getConnection();
             String sql = "select * from issue_book where book_id=? and student_id=? and status =?";
             PreparedStatement pst= conn.prepareStatement(sql);
             
             pst.setInt(1,bookId);
             pst.setInt(2,studentId);
             pst.setString(3, "pending");
             
            ResultSet rs = pst.executeQuery();
             if(rs.next()){
                 isAlreadyIssued = true;
             }else{
                 isAlreadyIssued = false;
             }
        }catch(Exception e){
                     e.printStackTrace();
                     }
        return isAlreadyIssued;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainpanel = new javax.swing.JPanel();
        book_panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        b_isbn = new javax.swing.JLabel();
        b_name = new javax.swing.JLabel();
        b_Id = new javax.swing.JLabel();
        b_quantity = new javax.swing.JLabel();
        b_author = new javax.swing.JLabel();
        id = new javax.swing.JLabel();
        book_name = new javax.swing.JLabel();
        isbn = new javax.swing.JLabel();
        quantity = new javax.swing.JLabel();
        author = new javax.swing.JLabel();
        b_publisher = new javax.swing.JLabel();
        publisher = new javax.swing.JLabel();
        lbl_error = new javax.swing.JLabel();
        student_panel = new javax.swing.JPanel();
        s_name = new javax.swing.JLabel();
        s_id = new javax.swing.JLabel();
        s_course = new javax.swing.JLabel();
        s_gender = new javax.swing.JLabel();
        s_branch = new javax.swing.JLabel();
        s_semester = new javax.swing.JLabel();
        std_id = new javax.swing.JLabel();
        std_semester = new javax.swing.JLabel();
        std_name = new javax.swing.JLabel();
        std_gender = new javax.swing.JLabel();
        std_course = new javax.swing.JLabel();
        std_branch = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lbl_student_error = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Return = new javax.swing.JLabel();
        book_id = new javax.swing.JLabel();
        student_id = new javax.swing.JLabel();
        issue = new javax.swing.JLabel();
        return_date = new rojeru_san.componentes.RSDateChooser();
        issue_date = new rojeru_san.componentes.RSDateChooser();
        rSMaterialButtonCircle6 = new rojerusan.RSMaterialButtonCircle();
        btn_issue = new rojerusan.RSMaterialButtonCircle();
        txt_student_id = new app.bolivia.swing.JCTextField();
        txt_book_id = new app.bolivia.swing.JCTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainpanel.setBackground(new java.awt.Color(255, 255, 255));
        mainpanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 0), 5), "Issued Books", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 18), new java.awt.Color(0, 153, 102))); // NOI18N
        mainpanel.setForeground(new java.awt.Color(0, 51, 51));
        mainpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        book_panel.setBackground(new java.awt.Color(0, 204, 204));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/icons8_Literature_100px_1.png"))); // NOI18N
        jLabel1.setText("Book Details");

        b_isbn.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        b_isbn.setForeground(new java.awt.Color(0, 0, 0));
        b_isbn.setText("Book ISBN:");

        b_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        b_name.setForeground(new java.awt.Color(0, 0, 0));
        b_name.setText("Book Name:");

        b_Id.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        b_Id.setForeground(new java.awt.Color(0, 0, 0));
        b_Id.setText("Book Id:");

        b_quantity.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        b_quantity.setForeground(new java.awt.Color(0, 0, 0));
        b_quantity.setText("Quantity:");

        b_author.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        b_author.setForeground(new java.awt.Color(0, 0, 0));
        b_author.setText("Author:");

        id.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        id.setForeground(new java.awt.Color(0, 0, 0));

        book_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        book_name.setForeground(new java.awt.Color(0, 0, 0));

        isbn.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        isbn.setForeground(new java.awt.Color(0, 0, 0));

        quantity.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        quantity.setForeground(new java.awt.Color(0, 0, 0));

        author.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        author.setForeground(new java.awt.Color(0, 0, 0));

        b_publisher.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        b_publisher.setForeground(new java.awt.Color(0, 0, 0));
        b_publisher.setText("Publication");

        publisher.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        publisher.setForeground(new java.awt.Color(0, 0, 0));

        lbl_error.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_error.setForeground(new java.awt.Color(102, 0, 0));

        javax.swing.GroupLayout book_panelLayout = new javax.swing.GroupLayout(book_panel);
        book_panel.setLayout(book_panelLayout);
        book_panelLayout.setHorizontalGroup(
            book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(book_panelLayout.createSequentialGroup()
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(b_Id, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(b_isbn, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(b_quantity)
                            .addComponent(b_name)
                            .addComponent(b_publisher)
                            .addComponent(b_author))
                        .addGap(27, 27, 27)
                        .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(isbn, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(quantity, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(book_name, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(author, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(publisher, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addGap(161, 161, 161)
                        .addComponent(lbl_error, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        book_panelLayout.setVerticalGroup(
            book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(book_panelLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(b_Id, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(b_isbn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(isbn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addComponent(book_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(author, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addComponent(b_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(b_author, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(book_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addComponent(publisher, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(quantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(book_panelLayout.createSequentialGroup()
                        .addComponent(b_publisher, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(b_quantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_error, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mainpanel.add(book_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 620, 420));

        student_panel.setBackground(new java.awt.Color(0, 102, 0));

        s_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        s_name.setForeground(new java.awt.Color(0, 0, 0));
        s_name.setText("Student Name:");

        s_id.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        s_id.setForeground(new java.awt.Color(0, 0, 0));
        s_id.setText("Student Id:");

        s_course.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        s_course.setForeground(new java.awt.Color(0, 0, 0));
        s_course.setText("Course:");

        s_gender.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        s_gender.setForeground(new java.awt.Color(0, 0, 0));
        s_gender.setText("Gender:");

        s_branch.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        s_branch.setForeground(new java.awt.Color(0, 0, 0));
        s_branch.setText("Branch:");

        s_semester.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        s_semester.setForeground(new java.awt.Color(0, 0, 0));
        s_semester.setText("Semester:");

        std_id.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        std_id.setForeground(new java.awt.Color(0, 0, 0));

        std_semester.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        std_semester.setForeground(new java.awt.Color(0, 0, 0));

        std_name.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        std_name.setForeground(new java.awt.Color(0, 0, 0));

        std_gender.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        std_gender.setForeground(new java.awt.Color(0, 0, 0));

        std_course.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        std_course.setForeground(new java.awt.Color(0, 0, 0));

        std_branch.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        std_branch.setForeground(new java.awt.Color(0, 0, 0));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/icons8_Student_Registration_100px_2.png"))); // NOI18N
        jLabel3.setText("Student Details");

        lbl_student_error.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lbl_student_error.setForeground(new java.awt.Color(102, 0, 0));

        javax.swing.GroupLayout student_panelLayout = new javax.swing.GroupLayout(student_panel);
        student_panel.setLayout(student_panelLayout);
        student_panelLayout.setHorizontalGroup(
            student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(student_panelLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(s_id, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(s_name)
                    .addComponent(s_gender, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(s_semester, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(s_course, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(s_branch, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, student_panelLayout.createSequentialGroup()
                        .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(std_course, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(std_id, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(317, 317, 317))
                    .addGroup(student_panelLayout.createSequentialGroup()
                        .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(std_gender, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(std_name, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 317, Short.MAX_VALUE))
                            .addComponent(std_semester, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(std_branch, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(student_panelLayout.createSequentialGroup()
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(student_panelLayout.createSequentialGroup()
                        .addGap(140, 140, 140)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(student_panelLayout.createSequentialGroup()
                        .addGap(157, 157, 157)
                        .addComponent(lbl_student_error, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        student_panelLayout.setVerticalGroup(
            student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(student_panelLayout.createSequentialGroup()
                .addComponent(jLabel3)
                .addGap(32, 32, 32)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(s_id, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(std_id, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(s_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(std_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(s_gender)
                    .addComponent(std_gender, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(s_course, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(std_course, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(s_semester, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(std_semester, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(student_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(s_branch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(std_branch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addComponent(lbl_student_error, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        mainpanel.add(student_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 470, 620, 450));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 27)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 0, 0));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/icons8_Books_52px_1.png"))); // NOI18N
        jLabel2.setText("ISSUE BOOKS");
        mainpanel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 140, 270, 60));

        Return.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        Return.setForeground(new java.awt.Color(0, 51, 51));
        Return.setText("Return Date:");
        mainpanel.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 500, 130, 30));

        book_id.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        book_id.setForeground(new java.awt.Color(0, 51, 51));
        book_id.setText("Book Id:");
        mainpanel.add(book_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 290, 100, 30));

        student_id.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        student_id.setForeground(new java.awt.Color(0, 51, 51));
        student_id.setText("Student Id:");
        mainpanel.add(student_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 360, 110, 30));

        issue.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        issue.setForeground(new java.awt.Color(0, 51, 51));
        issue.setText("Issue Date:");
        mainpanel.add(issue, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 430, 130, 30));

        return_date.setBackground(new java.awt.Color(204, 255, 255));
        return_date.setColorBackground(new java.awt.Color(0, 102, 102));
        return_date.setColorButtonHover(new java.awt.Color(0, 51, 0));
        return_date.setColorDiaActual(new java.awt.Color(0, 102, 102));
        return_date.setColorForeground(new java.awt.Color(0, 102, 102));
        return_date.setFont(new java.awt.Font("Dialog", 1, 17)); // NOI18N
        return_date.setFuente(new java.awt.Font("Tahoma", 1, 17)); // NOI18N
        return_date.setPlaceholder("Select Return Date");
        mainpanel.add(return_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 500, 320, -1));

        issue_date.setForeground(new java.awt.Color(255, 255, 255));
        issue_date.setColorBackground(new java.awt.Color(0, 102, 102));
        issue_date.setColorButtonHover(new java.awt.Color(0, 51, 0));
        issue_date.setColorDiaActual(new java.awt.Color(0, 102, 102));
        issue_date.setColorForeground(new java.awt.Color(0, 102, 102));
        issue_date.setFont(new java.awt.Font("Dialog", 1, 17)); // NOI18N
        issue_date.setFuente(new java.awt.Font("Tahoma", 1, 17)); // NOI18N
        issue_date.setPlaceholder("Select Issue Date");
        mainpanel.add(issue_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 420, 320, -1));

        rSMaterialButtonCircle6.setBackground(new java.awt.Color(102, 0, 0));
        rSMaterialButtonCircle6.setText("BACK");
        rSMaterialButtonCircle6.setFont(new java.awt.Font("Roboto Medium", 1, 20)); // NOI18N
        rSMaterialButtonCircle6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonCircle6ActionPerformed(evt);
            }
        });
        mainpanel.add(rSMaterialButtonCircle6, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 650, 200, 60));

        btn_issue.setBackground(new java.awt.Color(0, 0, 51));
        btn_issue.setForeground(new java.awt.Color(204, 255, 255));
        btn_issue.setText("Issue Book");
        btn_issue.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btn_issue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_issueActionPerformed(evt);
            }
        });
        mainpanel.add(btn_issue, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 590, 340, 60));

        txt_student_id.setBackground(new java.awt.Color(255, 255, 255));
        txt_student_id.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(153, 255, 255)));
        txt_student_id.setForeground(new java.awt.Color(0, 0, 0));
        txt_student_id.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txt_student_id.setPlaceholder("Enter Student ID");
        txt_student_id.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_student_idFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_student_idFocusLost(evt);
            }
        });
        txt_student_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_student_idActionPerformed(evt);
            }
        });
        mainpanel.add(txt_student_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 350, 320, -1));

        txt_book_id.setBackground(new java.awt.Color(255, 255, 255));
        txt_book_id.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(153, 255, 255)));
        txt_book_id.setForeground(new java.awt.Color(0, 0, 0));
        txt_book_id.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txt_book_id.setPlaceholder("Enter Book ID");
        txt_book_id.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_book_idFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_book_idFocusLost(evt);
            }
        });
        mainpanel.add(txt_book_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 290, 320, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(mainpanel, javax.swing.GroupLayout.PREFERRED_SIZE, 936, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(1367, 983));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rSMaterialButtonCircle6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle6ActionPerformed
        this.setVisible(false);
        HomePage home = new HomePage();
        home.setVisible(true);
        dispose();
    }//GEN-LAST:event_rSMaterialButtonCircle6ActionPerformed

    private void txt_student_idFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_student_idFocusGained
            
    }//GEN-LAST:event_txt_student_idFocusGained

    private void txt_student_idFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_student_idFocusLost
            if(!txt_student_id.getText().equals("")){
            getStudentDetails();
    }//GEN-LAST:event_txt_student_idFocusLost
    }
    private void txt_book_idFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_book_idFocusGained
      
    }//GEN-LAST:event_txt_book_idFocusGained

    private void txt_book_idFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_book_idFocusLost
        if(!txt_book_id.getText().equals("")){
            getBookDetails();
        }
    }//GEN-LAST:event_txt_book_idFocusLost

    private void txt_student_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_student_idActionPerformed

    }//GEN-LAST:event_txt_student_idActionPerformed

    private void btn_issueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_issueActionPerformed
        if (quantity.getText().equals("0"))  {
            JOptionPane.showMessageDialog(this, "Book is not avialable");
        }   else{
        if(isAlreadyIssued() == false){
            if(issuebook() == true){
                JOptionPane.showMessageDialog(this, "Book Successfully issued");
                updateBookCount();
            }else{
                JOptionPane.showMessageDialog(this, "Can't issue the book");
            }
    }else{
        JOptionPane.showMessageDialog(this, "this student already has this book");
 }
    }//GEN-LAST:event_btn_issueActionPerformed
    }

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
            java.util.logging.Logger.getLogger(IssueBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(IssueBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(IssueBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(IssueBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IssueBooks().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Return;
    private javax.swing.JLabel author;
    private javax.swing.JLabel b_Id;
    private javax.swing.JLabel b_author;
    private javax.swing.JLabel b_isbn;
    private javax.swing.JLabel b_name;
    private javax.swing.JLabel b_publisher;
    private javax.swing.JLabel b_quantity;
    private javax.swing.JLabel book_id;
    private javax.swing.JLabel book_name;
    private javax.swing.JPanel book_panel;
    private rojerusan.RSMaterialButtonCircle btn_issue;
    private javax.swing.JLabel id;
    private javax.swing.JLabel isbn;
    private javax.swing.JLabel issue;
    private rojeru_san.componentes.RSDateChooser issue_date;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lbl_error;
    private javax.swing.JLabel lbl_student_error;
    private javax.swing.JPanel mainpanel;
    private javax.swing.JLabel publisher;
    private javax.swing.JLabel quantity;
    private rojerusan.RSMaterialButtonCircle rSMaterialButtonCircle6;
    private rojeru_san.componentes.RSDateChooser return_date;
    private javax.swing.JLabel s_branch;
    private javax.swing.JLabel s_course;
    private javax.swing.JLabel s_gender;
    private javax.swing.JLabel s_id;
    private javax.swing.JLabel s_name;
    private javax.swing.JLabel s_semester;
    private javax.swing.JLabel std_branch;
    private javax.swing.JLabel std_course;
    private javax.swing.JLabel std_gender;
    private javax.swing.JLabel std_id;
    private javax.swing.JLabel std_name;
    private javax.swing.JLabel std_semester;
    private javax.swing.JLabel student_id;
    private javax.swing.JPanel student_panel;
    private app.bolivia.swing.JCTextField txt_book_id;
    private app.bolivia.swing.JCTextField txt_student_id;
    // End of variables declaration//GEN-END:variables
}
