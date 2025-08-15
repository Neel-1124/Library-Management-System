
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

public class RemoveBook implements ActionListener{

    JFrame frame = new JFrame();

    JLabel rembooks = new JLabel("Remove Books");
    
    JLabel bookId = new JLabel("Book ID: ");
    JTextField bookIdtxt = new JTextField();

    JButton remove = new JButton("Remove Book");

    JButton back = new JButton("Back");

    public RemoveBook(){
    
        //Top left label
        rembooks.setBounds(20, 20, 150, 50);
        rembooks.setVisible(true);
        rembooks.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(rembooks);

        //Book Id label and textbox
        bookId.setBounds(80, 120, 120, 50);
        bookId.setVisible(true);
        frame.add(bookId);

        bookIdtxt.setBounds(80, 160, 220, 30);
        bookIdtxt.setVisible(true);
        frame.add(bookIdtxt);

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
            new Library();
        }

        if (e.getSource() == this.remove){
            //Input Extractor, trim removes blank spaces before and after
            String id = bookIdtxt.getText().trim();


            //Empty Field Checker

            if (id.isEmpty()){
                JOptionPane.showMessageDialog(null,"Please Fill the Text Box!");
                return;
            }


            try{

                //Basic Connection part
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                String query = "DELETE FROM books WHERE book_id = ?";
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