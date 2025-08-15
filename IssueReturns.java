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


public class IssueReturns implements ActionListener{
    
    JFrame frame = new JFrame();
    JLabel label = new JLabel("Issue & Returns:");
    JTable table = new JTable();
    JButton issue = new JButton("Issue");
    JButton returnbook = new JButton("Return");
    JButton back = new JButton("back");
    JScrollPane scrollPane = new JScrollPane();


        public IssueReturns() {
        
            //IssueReturns Label
        label.setBounds(20, 20, 150, 50);
        label.setVisible(true);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(label);
        
            //Main Table
        String[] columns = {"Issue_ID", "User_ID", "Book_ID", "Issue_date", "Return_date", "status"};
        String[][] data = {};
        
        table = new JTable(data, columns);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(90,100,400,200);

        frame.add(scrollPane);
        loadTableData();

            //Back Button
        back.setBounds(340, 320, 150, 50);
        back.setVisible(true);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        frame.add(back);

            //Issue Button
        issue.setBounds(90, 380, 150, 50);
        issue.setVisible(true);
        issue.setCursor(new Cursor(Cursor.HAND_CURSOR));
        issue.addActionListener(this);
        frame.add(issue);

            //Return Button
        returnbook.setBounds(340, 380, 150, 50);
        returnbook.setVisible(true);
        returnbook.setCursor(new Cursor(Cursor.HAND_CURSOR));
        returnbook.addActionListener(this);
        frame.add(returnbook);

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
            String query = "Select * FROM Issue_Returns";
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
                e.printStackTrace();
            }
        }

    public void actionPerformed (ActionEvent e){
        if(e.getSource() == this.back){
            frame.dispose();
            new Dashboard();
        }
        if(e.getSource() == this.returnbook){
            frame.dispose();
            new returnb();
        }
        if(e.getSource() == this.issue){
            frame.dispose();
            new Issues();
        }
        //if(e.get() == this.pending){}
    }
}
