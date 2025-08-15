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
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login implements ActionListener {
    
    JLabel login = new JLabel( "Login");
    JLabel Username = new JLabel( "Username: ");
    JLabel Password = new JLabel( "Password: ");
    JFrame frame = new JFrame();
    JButton button = new JButton("Login");
    JTextField Usern = new JTextField();
    JPasswordField Pass = new JPasswordField();

    public Login(){


        button.setBounds(240,220, 150,50);
        button.setFocusable(false);
        button.setHorizontalAlignment(JButton.CENTER);
        button.addActionListener(this);
        frame.add(button);
        
        Username.setBounds(170, 70, 250, 30);
        Username.setVisible(true);
        frame.add(Username);


        Password.setBounds(170, 140, 250, 30);
        Password.setVisible(true);
        frame.add(Password);

        login.setBounds(300, 10, 250, 30);
        login.setVisible(true);
        frame.add(login);
        
        Usern.setBounds(170, 100, 300, 30);
        Usern.setVisible(true);
        frame.add(Usern);

        Pass.setBounds(170, 170, 300, 30);
        Pass.setVisible(true);
        frame.add(Pass);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
        
    }
    //SQL Linker
    public boolean authenticate(String NAME, String PASSWORD) {
        boolean isValid = false;

        try {
            // Connect to database
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/LibrarySystem", "root", "Blueleaf1124");

            // Prepare SQL query securely
            String query = "SELECT * FROM Admin WHERE NAME = ? AND PASSWORD = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, NAME);
            pst.setString(2, PASSWORD);

            ResultSet rs = pst.executeQuery();

            // If there's a match, return true
            if (rs.next()) {
                isValid = true;
            }

            rs.close();
            pst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isValid;
    }

    // Button Action Handler
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            String username = Usern.getText();
            String password = new String(Pass.getPassword());
            
            if (authenticate(username, password)) {
                JOptionPane.showMessageDialog(null, "Login Successful");
                frame.dispose();
                new Dashboard(); // Open your Dashboard
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password");
            }
        }
    }    
        
        
    
}
