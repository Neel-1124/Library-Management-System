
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
import javax.swing.table.DefaultTableModel;


public class Employee implements ActionListener{
    JFrame frame = new JFrame();
    JLabel employee = new JLabel("Employee");
    JButton add = new JButton("Add Emp");
    JButton remove = new JButton("Remove Emp");
    JButton back = new JButton("Back");
    JButton refresh = new JButton("Refresh");
    JTable table = new JTable();
    JScrollPane scrollPane = new JScrollPane();


    public Employee(){

        
        // Employee Label
        employee.setBounds(20, 20, 150, 50);
        employee.setVisible(true);
        frame.add(employee);
        employee.setFont(new Font("Arial", Font.BOLD, 24));

        // Main Table
        String[] columns = {"staff_id", "Name", "Contact"};
        String[][] data = {};
        table = new JTable(data, columns);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(90,100,400,200);
        frame.add(scrollPane);
        loadTableData();

        // Back Button
        back.setBounds(340, 320, 150, 50);
        back.setVisible(true);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        frame.add(back);

        // Refresh Button
        refresh.setBounds(90, 320, 150, 50);
        refresh.setVisible(true);
        refresh.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refresh.addActionListener(this);
        frame.add(refresh);

        //Add Button
        add.setBounds(90, 380, 150, 50);
        add.setVisible(true);
        add.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add.addActionListener(this);
        frame.add(add);

        //Remove Button
        remove.setBounds(340, 380, 150, 50);
        remove.setVisible(true);
        remove.setCursor(new Cursor(Cursor.HAND_CURSOR));
        remove.addActionListener(this);
        frame.add(remove);

        // Frame Necesseities 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void loadTableData(){
        try {
                //Creates Database Connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Librarysystem", "root", "Blueleaf1124");

                //Sends Query and collects Data
            String query = "Select * FROM staffs";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

                //Meta Data Collection
            ResultSetMetaData rsmd = rs.getMetaData();
            int colCount = rsmd.getColumnCount();

                //Extracting Headers of Columns
            String[] colNames = new String[colCount];
            for (int i = 0; i < colCount; i++){
                colNames[i] = rsmd.getColumnName(i+1);
            }


                //Empty Table to hold rows and columns
            DefaultTableModel model = new DefaultTableModel(colNames, 0);

                //Fill Data
            while(rs.next()){
                Object[] row = new Object[colCount];
                for (int i = 0; i < colCount; i++){
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
            

                //set table model
            table.setModel(model);

                //Close Connections
            rs.close();
            pst.close();
            conn.close();
        } 
        catch (Exception e) {

                // If there is a mistake, instead of crashing, it prints the error in the terminal to be debugged
            e.printStackTrace();
        }
    }

        // Action Listener for the Buttons
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==this.back){
            frame.dispose();
            new Dashboard();
        }

        if (e.getSource()==this.refresh){
            loadTableData();
        }

        if (e.getSource()==this.add){
            new AddEmp();
        }

        if (e.getSource()==this.remove){
            new RemoveEmp();
        }

    }
}
