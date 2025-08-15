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


public class RemoveEmp implements ActionListener{
    JFrame frame = new JFrame();
    JLabel remove = new JLabel("Remove Employee");
    JLabel stafftxt = new JLabel("Staff ID:");
    JTextField staffId = new JTextField();
    JButton removeButton = new JButton("Remove");
    JButton back = new JButton("Back");

    public RemoveEmp(){
        
        //Add Employee label
        remove.setBounds(20, 20, 150, 50);
        remove.setVisible(true);
        frame.add(remove);
        remove.setFont(new Font("Arial", Font.BOLD, 24));

        //StaffID
        stafftxt.setBounds(80, 120, 120, 50);
        stafftxt.setVisible(true);
        frame.add(stafftxt);
        
        staffId.setBounds(80, 160, 220, 30);
        staffId.setVisible(true);
        frame.add(staffId);

        //Remove button
        removeButton.setBounds(140, 220, 90, 30);
        removeButton.setVisible(true);
        frame.add(removeButton);
        removeButton.addActionListener(this);

        //Back Button
        back.setBounds(140, 260, 70, 30);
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
        if (e.getSource() == this.back){
            frame.dispose();
            new Employee();
        }

        if (e.getSource() == this.removeButton) {

            //Input Extractor, trim removes blank spaces before and after
    String id = staffId.getText().trim();

            //Empty Field Checker
    if (id.isEmpty()) {
        System.out.println("Please Enter a proper ID");
        return;
    }
            //Basic Connection part
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

        String query = "DELETE FROM staffs WHERE staff_id = ?";
        PreparedStatement pst = conn.prepareStatement(query);

        pst.setString(1, id);

        int rowsAffected = pst.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Employee removed Successfully");
            JOptionPane.showMessageDialog(null, id + " has been removed!");
        } else {
            System.out.println("Failed to remove Employee");
        }

        pst.close();
        conn.close();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
        }
    }
}


