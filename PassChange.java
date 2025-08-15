import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class PassChange implements ActionListener{
    JFrame frame = new JFrame();
    JLabel Users = new JLabel("User ");

    JLabel usern = new JLabel("Enter Your Username: ");
    JTextField userntxt = new JTextField();

    JLabel password = new JLabel("Enter your new password: ");
    JTextField passwordtxt = new JTextField();
    
    JLabel repassword = new JLabel("Re-enter your new password: ");
    JTextField repasswordtxt = new JTextField();

    JButton usrbutton = new JButton("Submit username");

    JButton passbutton = new JButton("Submit your password");

    JButton back = new JButton("Back");

    public PassChange(){
        //Users label
        Users.setBounds(20, 20, 150, 50);
        Users.setVisible(true);
        frame.add(Users);
        Users.setFont(new Font("Arial", Font.BOLD, 24));

        //Username 
        usern.setBounds(100, 120, 120, 50);
        usern.setVisible(true);
        frame.add(usern);
        
        
        userntxt.setBounds(100, 160, 220, 30);
        userntxt.setVisible(true);
        frame.add(userntxt);

        //User button
        usrbutton.setBounds(160, 280, 70, 30);
        usrbutton.setVisible(true);
        usrbutton.addActionListener(this);
        frame.add(usrbutton);

        //Pass
        password.setBounds(100, 120, 150, 50);
        password.setVisible(false);
        frame.add(password);

        passwordtxt.setBounds(100, 160, 220, 30);
        passwordtxt.setVisible(false);
        frame.add(passwordtxt);

        //Re enter pass
        repassword.setBounds(100, 200, 150, 50);
        repassword.setVisible(false);
        frame.add(repassword);

        repasswordtxt.setBounds(100, 240, 220, 30);
        repasswordtxt.setVisible(false);
        frame.add(repasswordtxt);

        //Pass button
        passbutton.setBounds(160, 280, 70, 30);
        passbutton.setVisible(false);
        passbutton.addActionListener(this);
        frame.add(passbutton);
        
        //Back Button
        back.setBounds(160, 320, 70, 30);
        back.setVisible(true);
        back.addActionListener(this);
        frame.add(back);

        //Frame necessities 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
        
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == this.back){
            frame.dispose();
            new Dashboard();

        if(e.getSource() == this.usrbutton){

            String user = userntxt.getText().trim();

            if(user.isEmpty()){
                JOptionPane.showMessageDialog(null, "Can not be empty!");
                return;
            }

            try {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                String query = "Select USER_ID FROM admin";
                PreparedStatement pst = conn.prepareStatement(query);
                ResultSet rs = pst.executeQuery();

                boolean found = false;

                while (rs.next()){
                    String dbUserId = rs.getString("USER_ID");
                    if (user.equals(dbUserId)){
                        found = true;
                        break;
                    }
                }

                rs.close();
                pst.close();
                conn.close();

                if (found){
                    usern.setVisible(false);
                    userntxt.setVisible(false);
                    usrbutton.setVisible(false);

                    // Show password fields
                    password.setVisible(true);
                    passwordtxt.setVisible(true);
                    repassword.setVisible(true);
                    repasswordtxt.setVisible(true);
                    passbutton.setVisible(true);
                } 
            } 
            catch (Exception ex){
                ex.printStackTrace();
            }
        }

        if (e.getSource() == this.passbutton){

            String pass = passwordtxt.getText().trim();
            String passcheck = repasswordtxt.getText().trim();
            String user = userntxt.getText().trim();

            if (!pass.equals(passcheck)) {
            JOptionPane.showMessageDialog(null, "Passwords do not match!");
            return;
            }
            

            try {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");
                
                String query = "UPDATE admin SET PASSWORD = ? WHERE USER_ID = ?";
                PreparedStatement pst = conn.prepareStatement(query);
                

                pst.setString(1, pass);
                pst.setString(2, user);

                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0){
                    JOptionPane.showMessageDialog(null,"password has been changed!");

                }
                else{
                    JOptionPane.showMessageDialog(null, "Something went wrong");
                }
                
                pst.close();
                conn.close();
            }
            catch (Exception ex){
                ex.printStackTrace();
            }
        }
    }
    }
}
