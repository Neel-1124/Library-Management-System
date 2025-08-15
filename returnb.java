
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class returnb implements ActionListener{

    JFrame frame = new JFrame();
    
    JLabel label = new JLabel("Return books");

    JLabel Issue_ID = new JLabel("Issue_ID");
    JTextField Issue_IDtxt = new JTextField();

    JLabel User_ID = new JLabel("Enter User ID: ");
    JTextField User_IDtxt = new JTextField();

    JButton remove = new JButton("Remove");

    JButton back = new JButton("Back");


    public returnb(){

        //Top left label
        label.setBounds(20, 20, 150, 50);
        label.setVisible(true);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(label);

        //Book Id label and textbox
        Issue_ID.setBounds(80, 120, 120, 50);
        Issue_ID.setVisible(true);
        frame.add(Issue_ID);

        Issue_IDtxt.setBounds(80, 160, 220, 30);
        Issue_IDtxt.setVisible(true);
        frame.add(Issue_IDtxt);

        //Remove button 
        remove.setBounds (160, 200, 150, 50);
        remove.setVisible(true);
        remove.addActionListener(this);
        frame.add(remove);

        //Back button
        back.setBounds(160, 290, 150, 50);
        back.setVisible(true);
        back.addActionListener(this);
        frame.add(back);
        
        // Frame necessities 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if (e.getSource() == this.back){
            frame.dispose();
            new IssueReturns();
        }

        if (e.getSource() == this.remove){
            String id = Issue_IDtxt.getText().trim();

            //Empty Field Checker

            if (id.isEmpty()){
                JOptionPane.showMessageDialog(null,"Please Fill the Text Box!");
                return;
            }


            try{

                //Basic Connection part
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                String query = "DELETE FROM Issue_Returns WHERE Issue_ID = ?";
                PreparedStatement pst = conn.prepareStatement(query);


                // fills the ?'s in the query part with the user filled info

                pst.setString(1, id);
                
                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0){
                    JOptionPane.showMessageDialog(null, id  + " has been removed!");

                }
                else{
                    JOptionPane.showMessageDialog(null, "Something went wrong");
                }
            }

            catch (Exception ex){
                ex.printStackTrace();
            }
        }
    }
}
