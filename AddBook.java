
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

public class AddBook implements ActionListener{

    JFrame frame = new JFrame();

    JLabel addbooks = new JLabel("Add Books");
    
    JLabel bookId = new JLabel("Book ID: ");
    JTextField bookIdtxt = new JTextField();

    JLabel category = new JLabel("Category: ");
    JTextField categorytxt = new JTextField();

    JLabel name = new JLabel("Name: ");
    JTextField nametxt = new JTextField();

    JLabel author = new JLabel("Author: ");
    JTextField authortxt = new JTextField();

    JLabel qty = new JLabel("Quantity: ");
    JTextField qtytxt = new JTextField();

    JButton add = new JButton("Add Book");

    JButton back = new JButton("Back");

    public AddBook(){
    
        //Top left label
        addbooks.setBounds(20, 20, 150, 50);
        addbooks.setVisible(true);
        addbooks.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(addbooks);

        //Book Id label and textbox
        bookId.setBounds(80, 120, 120, 50);
        bookId.setVisible(true);
        frame.add(bookId);

        bookIdtxt.setBounds(80, 160, 220, 30);
        bookIdtxt.setVisible(true);
        frame.add(bookIdtxt);

        //Category label and textbox
        category.setBounds(80, 200, 150, 50);
        category.setVisible(true);
        frame.add(category);

        categorytxt.setBounds(80, 240, 220, 30);
        categorytxt.setVisible(true);
        frame.add(categorytxt);

        //Book Name 
        name.setBounds(80, 280, 150, 50);
        name.setVisible(true);
        frame.add(name);

        nametxt.setBounds(80, 320, 220, 30);
        nametxt.setVisible(true);
        frame.add(nametxt);

        //Author name
        author.setBounds(80, 360, 150, 50);
        author.setVisible(true);
        frame.add(author);

        authortxt.setBounds(80, 410, 220, 30);
        authortxt.setVisible(true);
        frame.add(authortxt);

        //Quantity
        qty.setBounds(80, 450, 150, 50);
        qty.setVisible(true);
        frame.add(qty);

        qtytxt.setBounds(80, 490, 220, 30);
        qtytxt.setVisible(true);
        frame.add(qtytxt);

        //Add button 
        add.setBounds (160, 530, 70, 30);
        add.setVisible(true);
        add.addActionListener(this);
        frame.add(add);

        //Back button
        back.setBounds(160, 570, 70, 30);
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

        if (e.getSource() == this.add){
            //Input Extractor, trim removes blank spaces before and after
            String id = bookIdtxt.getText().trim();
            String categ = categorytxt.getText().trim();
            String bookname = nametxt.getText().trim();
            String auth = authortxt.getText().trim();
            String quant = qtytxt.getText().trim();


            //Empty Field Checker

            if (id.isEmpty() || categ.isEmpty() || bookname.isEmpty() || auth.isEmpty() || quant.isEmpty()){
                JOptionPane.showMessageDialog(null,"Please Fill all the Text Boxes!");
                return;
            }

            int quantity;

            try {
                // converts get text for quant into integer and checks if its bigger than or equal to 0
                quantity = Integer.parseInt(quant);

                if(quantity < 0){
                    JOptionPane.showMessageDialog(null, "Quantity is too low.");
                    return;
                }
                
            } 
                //checks if the input is anything other than a number
            catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid Quantity");
            }

            try{
                //Basic Connection part
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                    //Checks for uniqueness of bookID (only part of the code I still need understanding in properly)
                String checkQuery = "SELECT COUNT(*) FROM books WHERE book_id = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
                checkStmt.setString(1, id);
                ResultSet rs = checkStmt.executeQuery();
                rs.next();
                int count = rs.getInt(1);


                    //Checks if ID is repeated
                if (count > 0) {
                    JOptionPane.showMessageDialog(null, "Book ID already exists! Please use a unique ID.");
                    rs.close();
                    checkStmt.close();
                    return;
                }

                String query = "Insert into books (book_id, category, name, author, qty) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(query);


                // fills the ?'s in the query part with the user filled info

                pst.setString(1, id);
                pst.setString(2, categ);
                pst.setString(3, bookname);
                pst.setString(4, auth);
                pst.setString(5, quant);

                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0){
                    JOptionPane.showMessageDialog(null, bookname + " has been added!");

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