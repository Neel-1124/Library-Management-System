
import java.awt.Cursor;
import java.awt.Font;
import java.awt.TextField;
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

public class namechange implements ActionListener{

    JLabel label = new JLabel("Name Change");
    
    JLabel adminid = new JLabel("Enter ADMIN ID");
    TextField adminidtxt = new TextField();

    JLabel name = new JLabel();
    TextField nametxt = new TextField();
    
    JButton change = new JButton("Change");

    JButton back = new JButton("Back");

    JFrame frame = new JFrame();

    public namechange(){

        //Top Label
        label.setBounds(20, 20, 150, 50);
        label.setVisible(true);
        frame.add(label);
        label.setFont(new Font("Arial", Font.BOLD, 24));

        //Contact
        adminid.setBounds(100, 120, 120, 50);
        adminid.setVisible(true);
        frame.add(adminid);
        
        
        adminidtxt.setBounds(100, 170, 220, 30);
        adminidtxt.setVisible(true);
        frame.add(adminidtxt);

        //Contact
        name.setBounds(100, 200, 120, 50);
        name.setVisible(true);
        frame.add(name);
        
        
        nametxt.setBounds(100, 250, 220, 30);
        nametxt.setVisible(true);
        frame.add(nametxt);

        //User button
        change.setBounds(160, 290, 150, 50);
        change.setVisible(true);
        change.addActionListener(this);
        frame.add(change);

        //Back Button
        back.setBounds(160, 350, 150, 50);
        back.setVisible(true);
        back.setCursor (new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        frame.add(back);

        // Frame necessities 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == this.back){
            frame.dispose();
            new Dashboard();

        if (e.getSource() == this.change){

            String admin = adminidtxt.getText().trim();
            String name = nametxt.getText().trim();

            if(admin.isEmpty() | name.isEmpty()){
                JOptionPane.showMessageDialog(null, "Can not be empty!");
                return;
            }

            try {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                String query = "UPDATE admin SET NAME = ? WHERE ADMIN_ID = ?";
                PreparedStatement pst = conn.prepareStatement(query);
                ResultSet rs = pst.executeQuery();

                pst.setString(1, name);
                pst.setString(2, admin);

                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0){
                    JOptionPane.showMessageDialog(null,"Contact has been changed!");

                }
                else{
                    JOptionPane.showMessageDialog(null, "Something went wrong");
                }
                
                pst.close();
                conn.close();

                
            } 
            catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
}