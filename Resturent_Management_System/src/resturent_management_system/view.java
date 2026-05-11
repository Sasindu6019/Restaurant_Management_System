/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package resturent_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class view extends javax.swing.JFrame {
    Connection con=null;
    Statement st=null;
    
    double income=0.00;
    String date;
    String query=null;
    String Name=null;
    int Qnt=0;
    
    int[] itemArray={0,0,0,0,0,0,0,0,0,0,0,0};
    String[] itemName={"Hoppers","Egg Hoppers","String Hoppers","Pancake","Toast Bread","Rice and Curry","Rice and Curry","Lamprais","Crab Curry","Kottu Roti","Egg Roti","Biriyani","Fried Rice"};
    
    public view() {
        initComponents();
        connection();
    }
    
     public void connection(){
     String url="jdbc:mysql://localhost:3306/restaurant_management_system";
     String user="root";
     String password="";
     
     try{
       Class.forName("com.mysql.cj.jdbc.Driver");
       con=DriverManager.getConnection(url,user,password);
     }
     catch(Exception ex){
         JOptionPane.showMessageDialog(null,"Can not Access to Database");
     }
 }
     
    public void salesItems(){
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        date= dateFormat.format(txtDate.getDate());
        
        query="select i.itemName,o.Ouantity from orders as o join items as i on o.item_id=i.id where o.dates='"+date+"'";
        try{
        st=con.createStatement();
        ResultSet result=st.executeQuery(query);
            while(result.next()){
                Name=result.getString(1);
                Qnt=result.getInt(2);

                if(Name.equals("Hoppers")){
                    itemArray[0]=itemArray[0]+Qnt;
                }
                if(Name.equals("Egg Hoppers")){
                    itemArray[1]=itemArray[1]+Qnt;
                }
                if(Name.equals("String Hoppers")){
                    itemArray[2]=itemArray[2]+Qnt;
                }
                if(Name.equals("Pancake")){
                    itemArray[3]=itemArray[3]+Qnt;
                }
                if(Name.equals("Toast Bread")){
                    itemArray[4]=itemArray[4]+Qnt;
                }
                if(Name.equals("Rice and Curry")){
                    itemArray[5]=itemArray[5]+Qnt;
                }
                if(Name.equals("Lamprais")){
                    itemArray[6]=itemArray[6]+Qnt;
                }
                if(Name.equals("Crab Curry")){
                    itemArray[7]=itemArray[7]+Qnt;
                }
                if(Name.equals("Kottu Roti")){
                    itemArray[8]=itemArray[8]+Qnt;
                }
                if(Name.equals("Egg Roti")){
                    itemArray[9]=itemArray[9]+Qnt;
                }
                if(Name.equals("Biriyani")){
                    itemArray[10]=itemArray[10]+Qnt;
                }
                if(Name.equals("Fried Rice")){
                   itemArray[11]=itemArray[11]+Qnt;
                }  
            }
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(null,ex);
        }   
    }
    
    public void dailyIncome(){
        
        query="select Sum(amount) from  payment where dates='"+date+"'";
        double re=0.00;
        try{
            st=con.createStatement();
            ResultSet result=st.executeQuery(query);
            while(result.next()){
                income=result.getDouble(1);
            }
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(null,ex);
        }
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        txtDate = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        btnFind = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        Exite = new javax.swing.JLabel();
        Back = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("Date");

        btnFind.setText("Find");
        btnFind.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFindActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        Exite.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close.png"))); // NOI18N
        Exite.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExiteMouseClicked(evt);
            }
        });

        Back.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/back.png"))); // NOI18N
        Back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BackMouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Daily Report");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(btnFind)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 502, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(Back, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(157, 157, 157)
                        .addComponent(jLabel2)
                        .addGap(169, 169, 169)
                        .addComponent(Exite)
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Back)
                    .addComponent(Exite, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2))
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnFind)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel3)
                        .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 467, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 530, 600));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 530, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BackMouseClicked
        this.setVisible(false);
        dashBoard dash = new dashBoard();
        dash.setVisible(true);
    }//GEN-LAST:event_BackMouseClicked

    private void ExiteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExiteMouseClicked
        System.exit(EXIT_ON_CLOSE);
    }//GEN-LAST:event_ExiteMouseClicked

    private void btnFindActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFindActionPerformed
        salesItems();
        dailyIncome();
        jTextArea1.setText("\t\t"+"     "+"Daily Income Report"+"\n");
        jTextArea1.setText(jTextArea1.getText()+"\t\t"+"        "+"ABC Restuarent"+"\n");
        jTextArea1.setText(jTextArea1.getText()+"\t\t"+"            "+date+"\n\n");
        jTextArea1.setText(jTextArea1.getText()+"****************************************************************************************************"+"\n\n");
        jTextArea1.setText(jTextArea1.getText()+"\t"+"Item Name"+"\t\t\t"+"         "+"Quantity"+"\n\n");
        int i;
        for( i=0;i<12;i++){
            if(itemArray[i]!=0)
            jTextArea1.setText(jTextArea1.getText()+"\t"+itemName[i]+"\t\t\t"+"              "+itemArray[i]+"\n");
        }
        jTextArea1.setText(jTextArea1.getText()+"\n\n");
        jTextArea1.setText(jTextArea1.getText()+"****************************************************************************************************"+"\n\n");
        jTextArea1.setText(jTextArea1.getText()+"Today Income : Rs "+income+"\n\n");
    }//GEN-LAST:event_btnFindActionPerformed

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
            java.util.logging.Logger.getLogger(view.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(view.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(view.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(view.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new view().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Back;
    private javax.swing.JLabel Exite;
    private javax.swing.JButton btnFind;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private com.toedter.calendar.JDateChooser txtDate;
    // End of variables declaration//GEN-END:variables
}
