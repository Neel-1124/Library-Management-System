import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Library implements ActionListener{
    
    JTextField searchField = new JTextField();
    JFrame frame = new JFrame();
    JTable table = new JTable();
    JLabel library = new JLabel("Library");
    JButton refresh = new JButton("Refresh");
    JButton back = new JButton("Back");
    JButton add = new JButton("Add");
    JButton remove = new JButton("Remove");
    JScrollPane scrollPane = new JScrollPane(table);

    public Library(){
        //Library Text
        library.setBounds(20, 20, 150, 50);
        library.setVisible(true);
        frame.add(library);
        library.setFont(new Font("Arial", Font.BOLD, 24));



        //Table

        String[] columns = {"BookID", "Category", "Name", "Author", "Qty"};
        String[][] data = {
            {"101", "Fiction", "House of Leaves", "Mark Z Danielewski", "5"},
            {"102", "Science", "Cosmos", "Carl Sagan", "20"}};
        table = new JTable(data, columns);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(90,100,400,200);
        frame.add(scrollPane);
        
        loadTableData();

        //Add Button
        add.setBounds(90, 320, 150, 50);
        add.setVisible(true);
        add.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add.addActionListener(this);
        frame.add(add);

        //Remove Button
        remove.setBounds(340, 320, 150, 50);
        remove.setVisible(true);
        remove.setCursor(new Cursor(Cursor.HAND_CURSOR));
        remove.addActionListener(this);
        frame.add(remove);

        //Refresh Button
        refresh.setBounds(90, 400, 150, 50);
        refresh.setVisible(true);
        refresh.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refresh.addActionListener(this);
        frame.add(refresh);

        //Back Button
        back.setBounds(340, 400, 150, 50);
        back.setVisible(true);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        frame.add(back);


        //Frame Necessities

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);

        
    }

    //SQL Data linker with Books Table

    public void loadTableData(){
        try {
                // Creates connection with the database
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                //Sends query and collects Data
            String query = "SELECT * FROM Books";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

                //Collects Meta Data
            ResultSetMetaData rsmd = rs.getMetaData();
            int colCount = rsmd.getColumnCount();

                // Extracting the actual header of the column
            String[] colNames = new String[colCount];
            for (int i = 0; i < colCount; i++){
                colNames[i] = rsmd.getColumnName(i + 1);
            }

                //Makes an Empty table to hold the rows and coloumns
            DefaultTableModel model = new DefaultTableModel(colNames, 0);

                // Fill data
            while (rs.next()) {
                Object[] row = new Object[colCount];
                for (int i = 0; i < colCount; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }

                // Set table model
            table.setModel(model);

                // Close connections
            rs.close();
            pst.close();
            conn.close();

        } catch (Exception e) {

            // If there is a mistake, instead of crashing, it prints the error in the terminal to be debugged
            e.printStackTrace();
        }
    }


    //Action Listener

    public void actionPerformed(ActionEvent e){
        if (e.getSource()==this.refresh){
            loadTableData();
            System.out.println("Refreshed");
        }

        if (e.getSource()==this.back){
            frame.dispose();
            new Dashboard();

        }

        if (e.getSource()==this.add){
            frame.dispose();
            new AddBook();
        }

        if (e.getSource()==this.remove){
            System.out.println("Remove Button");
        }
    }
}
