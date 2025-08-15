import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Dashboard implements ActionListener {
    
    JFrame frame = new JFrame();
    JLabel dashBoard = new JLabel("Dashboard: ");
    JButton Lib = new JButton("Library");
    JButton emp = new JButton("Employees");
    JButton user = new JButton("User Profile");
    JButton books = new JButton("Issue/Return");


    public Dashboard(){

//Frame Colour
    

// Dashboard Text
    dashBoard.setBounds(20, 20, 150, 50);
    dashBoard.setVisible(true);
    frame.add(dashBoard);
    dashBoard.setFont(new Font("Arial", Font.BOLD, 24));

    JPanel pinkpanel = new JPanel();
    pinkpanel.setBackground(Color.pink);
    pinkpanel.setBounds(15, 5, 260, 80);
    frame.add(pinkpanel);
    
// Library Management Button
    
    Lib.setBounds(90, 200, 150, 50);
    
    Lib.setContentAreaFilled(false);
    Lib.setFocusPainted(false);
    Lib.setForeground(Color.BLUE);
    Lib.setCursor(new Cursor(Cursor.HAND_CURSOR));
    Lib.addActionListener(this);
    Lib.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(Lib);

// Employee Management Link
    
    emp.setBounds(90, 320, 150, 50);
    
    emp.setContentAreaFilled(false);
    emp.setFocusPainted(false);
    emp.setForeground(Color.BLUE);
    emp.setCursor(new Cursor(Cursor.HAND_CURSOR));
    emp.addActionListener(this);
    emp.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(emp);

// User Link

    user.setBounds(330, 200, 150, 50);
    user.setContentAreaFilled(false); 
    user.setFocusPainted(false);
    user.setForeground(Color.BLUE);
    user.setCursor(new Cursor(Cursor.HAND_CURSOR));
    user.addActionListener(this);
    user.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(user);


// Books Link

    books.setBounds(330, 320, 150, 50);
    books.setContentAreaFilled(false);
    books.setFocusPainted(false);
    books.setForeground(Color.BLUE);
    books.setCursor(new Cursor(Cursor.HAND_CURSOR));
    books.addActionListener(this);
    books.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(books);

    
// Frame necessities 
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(600, 600);
    frame.setLayout(null);
    frame.setVisible(true);

    }

    //Action Listeners
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==this.Lib){
            frame.dispose();
            new Library();
        }

        else if (e.getSource()==this.emp){
            frame.dispose();
            new Employee();
        }

        else if (e.getSource()==this.user){
            frame.dispose();
            new User();
        }
        else if (e.getSource()==this.books){
            frame.dispose();
            new IssueReturns();
        }
    }
}
