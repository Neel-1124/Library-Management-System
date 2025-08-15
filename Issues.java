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
public class Issues implements ActionListener {
    

    JFrame frame = new JFrame();

    JLabel label = new JLabel("Issueing");
    
    JLabel Issue_ID = new JLabel("Enter Issue_ID:");
    JTextField Issue_IDtxt = new JTextField();

    JLabel User_ID = new JLabel("Enter the user's ID:");
    JTextField User_IDtxt = new JTextField();

    JLabel BookId = new JLabel("Book ID: ");
    JTextField BookIdtxt = new JTextField();

    JLabel IDate = new JLabel("Issue Date: ");
    JTextField IDatetxt = new JTextField();

    JLabel RDate = new JLabel("Return Date: ");
    JTextField RDatetxt = new JTextField();

    JLabel status = new JLabel("Status: ");
    JTextField statustxt = new JTextField();

    JButton add = new JButton("Add Book");

    JButton back = new JButton("Back");


    public Issues(){

        //Top left label
        label.setBounds(20, 20, 150, 50);
        label.setVisible(true);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(label);

        //Issue ID
        Issue_ID.setBounds(80, 120, 120, 50);
        Issue_ID.setVisible(true);
        frame.add(Issue_ID);

        Issue_IDtxt.setBounds(80, 160, 220, 30);
        Issue_IDtxt.setVisible(true);
        frame.add(Issue_IDtxt);

        //User ID
        User_ID.setBounds(80, 200, 150, 50);
        User_ID.setVisible(true);
        frame.add(User_ID);

        User_IDtxt.setBounds(80, 240, 220, 30);
        User_IDtxt.setVisible(true);
        frame.add(User_IDtxt);

        //Book ID
        BookId.setBounds(80, 280, 150, 50);
        BookId.setVisible(true);
        frame.add(BookId);

        BookIdtxt.setBounds(80, 320, 220, 30);
        BookIdtxt.setVisible(true);
        frame.add(BookIdtxt);
        
        //Issue Date
        IDate.setBounds(80, 360, 150, 50);
        IDate.setVisible(true);
        frame.add(IDate);

        IDatetxt.setBounds(80, 410, 220, 30);
        IDatetxt.setVisible(true);
        frame.add(IDatetxt);

        //Return Date
        RDate.setBounds(80, 450, 150, 50);
        RDate.setVisible(true);
        frame.add(RDate);

        RDatetxt.setBounds(80, 490, 220, 30);
        RDatetxt.setVisible(true);
        frame.add(RDatetxt);

        //Status
        status.setBounds(80, 530, 150, 50);
        status.setVisible(true);
        frame.add(status);

        statustxt.setBounds(80, 570, 220, 30);
        statustxt.setVisible(true);
        frame.add(statustxt);

        //Add button 
        add.setBounds (160, 610, 70, 30);
        add.setVisible(true);
        add.addActionListener(this);
        frame.add(add);

        //Back button
        back.setBounds(160, 640, 70, 30);
        back.setVisible(true);
        back.addActionListener(this);
        frame.add(back);

        // Frame Necesseities 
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

        if (e.getSource() == this.add){
            //Input Extractor, trim removes blank spaces before and after
            String issueid = Issue_IDtxt.getText().trim();
            String bookid = BookIdtxt.getText().trim();
            String userid = User_IDtxt.getText().trim();
            String issuedate = IDatetxt.getText().trim();
            String retdate = RDatetxt.getText().trim();
            String status = statustxt.getText().trim();
            

            //Empty Field Checker

            if (issueid.isEmpty() || bookid.isEmpty() || userid.isEmpty() || issuedate.isEmpty() || retdate.isEmpty() || status.isEmpty()){
                JOptionPane.showMessageDialog(null,"Please Fill all the Text Boxes!");
                return;
            }

            try{
                //Basic Connection part
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                    //Checks for uniqueness of Issue ID (only part of the code I still need understanding in properly)
                String checkQuery = "SELECT COUNT(*) FROM issue_returns WHERE Issue_ID = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
                checkStmt.setString(1, issueid);
                ResultSet rs = checkStmt.executeQuery();
                rs.next();
                int count = rs.getInt(1);


                    //Checks if ID is repeated
                if (count > 0) {
                    JOptionPane.showMessageDialog(null, "Issue ID already exists! Please use a unique ID.");
                    rs.close();
                    checkStmt.close();
                    return;
                }
                      
                String query = "Insert into issue_returns (Issue_ID, User_ID, Book_ID, Issue_date, Return_date, status) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(query);


                // fills the ?'s in the query part with the user filled info

                pst.setString(1, issueid);
                pst.setString(2, bookid);
                pst.setString(3, userid);
                pst.setString(4, issuedate);
                pst.setString(5, retdate);
                pst.setString(6, status);

                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0){
                    JOptionPane.showMessageDialog(null, "issue id: "+ issueid + "for bookid: " + bookid + " has been added!");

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
