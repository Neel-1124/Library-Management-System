import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class User implements ActionListener {
    
    JFrame frame = new JFrame();
    JLabel dashBoard = new JLabel("User Data Change");
    JButton user = new JButton("User_ID");
    JButton pass = new JButton("Password");
    JButton name = new JButton("Name");
    JButton contact = new JButton("Contact Number");

    JButton back = new JButton("Back");

    public User(){

//Frame Colour
    

// Top Text
    dashBoard.setBounds(20, 20, 150, 50);
    dashBoard.setVisible(true);
    frame.add(dashBoard);
    dashBoard.setFont(new Font("Arial", Font.BOLD, 24));

    JPanel pinkpanel = new JPanel();
    pinkpanel.setBackground(Color.pink);
    pinkpanel.setBounds(15, 5, 260, 80);
    frame.add(pinkpanel);
    
// User Management Button
    
    user.setBounds(90, 200, 150, 50);
    
    user.setContentAreaFilled(false);
    user.setFocusPainted(false);
    user.setForeground(Color.BLUE);
    user.setCursor(new Cursor(Cursor.HAND_CURSOR));
    user.addActionListener(this);
    user.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(user);

// Password Management Link
    
    pass.setBounds(90, 320, 150, 50);
    
    pass.setContentAreaFilled(false);
    pass.setFocusPainted(false);
    pass.setForeground(Color.BLUE);
    pass.setCursor(new Cursor(Cursor.HAND_CURSOR));
    pass.addActionListener(this);
    pass.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(pass);

// Name Link

    name.setBounds(330, 200, 150, 50);
    name.setContentAreaFilled(false); 
    name.setFocusPainted(false);
    name.setForeground(Color.BLUE);
    name.setCursor(new Cursor(Cursor.HAND_CURSOR));
    name.addActionListener(this);
    name.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(name);


// Contact Link
    contact.setBounds(330, 320, 150, 50);
    contact.setContentAreaFilled(false);
    contact.setFocusPainted(false);
    contact.setForeground(Color.BLUE);
    contact.setCursor(new Cursor(Cursor.HAND_CURSOR));
    contact.addActionListener(this);
    contact.setFont(new Font("Arial", Font.BOLD, 18));
    frame.add(contact);

//Back Button
    back.setBounds(220, 430, 150, 50);
    back.setVisible(true);
    back.setContentAreaFilled(false);
    back.setFocusPainted(false);
    back.setForeground(Color.BLUE);
    back.setCursor(new Cursor(Cursor.HAND_CURSOR));
    back.setFont(new Font("Arial", Font.BOLD, 18));
    back.addActionListener(this);
    frame.add(back);

    
// Frame necessities 
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(600, 600);
    frame.setLayout(null);
    frame.setVisible(true);

    }

    //Action Listeners
    public void actionPerformed(ActionEvent e){
    if (e.getSource()==this.user){
        new userchange();
    }

    else if (e.getSource()==this.pass){
        new PassChange();
    }

    else if (e.getSource()==this.name){
        new namechange();
    }

    else if (e.getSource()==this.contact){
        new contactchange(); 
    }

    else if (e.getSource() == this.back){
        frame.dispose();
        new Dashboard();
    }
}
}


