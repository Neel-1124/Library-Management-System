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

public class AddEmp implements ActionListener{
    
    JFrame frame = new JFrame();
    JLabel add = new JLabel("Add");
    JTextField staffId = new JTextField();
    JTextField name = new JTextField();
    JTextField contact = new JTextField();
    JLabel stafftxt = new JLabel("Staff ID:");
    JLabel nametxt = new JLabel("Name: ");
    JLabel contacttxt = new JLabel("Contact info:");
    JButton addButton = new JButton("Add");
    JButton back = new JButton("Back");

    public AddEmp(){
        
        //Add Employee label
        add.setBounds(20, 20, 150, 50);
        add.setVisible(true);
        frame.add(add);
        add.setFont(new Font("Arial", Font.BOLD, 24));

        //StaffID
        stafftxt.setBounds(80, 120, 120, 50);
        stafftxt.setVisible(true);
        frame.add(stafftxt);
        
        staffId.setBounds(80, 160, 220, 30);
        staffId.setVisible(true);
        frame.add(staffId);

        //Name

        nametxt.setBounds(80, 200, 150, 50);
        nametxt.setVisible(true);
        frame.add(nametxt);

        name.setBounds(80, 240, 220, 30);
        name.setVisible(true);
        frame.add(name);

        //Contact

        contacttxt.setBounds(80, 280, 150, 50);
        contacttxt.setVisible(true);
        frame.add(contacttxt);

        contact.setBounds(80, 320, 220, 30);
        contact.setVisible(true);
        frame.add(contact);

        //Check if there is a simple way to add a Digit Filter and a Limit for the number of digits

        //Add button
        addButton.setBounds(160, 360, 70, 30);
        addButton.setVisible(true);
        addButton.addActionListener(this);
        frame.add(addButton);

        //Back Button
        back.setBounds(160, 400, 70, 30);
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
        if (e.getSource() == this.addButton) {

            //Input Extractor, trim removes blank spaces before and after
    String id = staffId.getText().trim();
    String empName = name.getText().trim();
    String empContact = contact.getText().trim();

            

            //Empty Field Checker

    if (id.isEmpty() || empName.isEmpty() || empContact.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Can not be empty!");
        return;
    }
            //Basic Connection part
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

        String checkQuery = "SELECT COUNT(*) FROM staffs WHERE staff_id = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, id);
        ResultSet rs = checkStmt.executeQuery();
        rs.next();
        int count = rs.getInt(1);


                    //Checks if ID is repeated
        if (count > 0) {
            JOptionPane.showMessageDialog(null, "Staff ID already exists! Please use a unique ID.");
            rs.close();
            checkStmt.close();
            return;
        }



        String query = "INSERT INTO staffs (staff_id, name, contact) VALUES (?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(query);

            // fills the ?'s in the query part with the user filled info
        pst.setString(1, id);
        pst.setString(2, empName);
        pst.setString(3, empContact);

        int rowsAffected = pst.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Employee added Successfully");
            JOptionPane.showMessageDialog(null, empName + " has been added!");
        } else {
            System.out.println("Failed to add Employee");
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }

        pst.close();
        conn.close();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
        }
    }
}


// LEFTOVER, NEEDS A LOT MORE POPUPS THAT HELP USER KNOW WHEN TASK FAILS OR IS COMPLETED