package electricity.bill.system;
import com.mysql.cj.protocol.Resultset;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class customerdetails extends JFrame implements ActionListener {
    Choice searchMeterCh,searchNameCh;
    JTable table;
    JButton search,print,close;
    customerdetails ()
    {
        super("Customer Details");
        getContentPane().setBackground(new Color(192,186,254));
        setSize(700,500);
        setLocation(400,200);
        setLayout(null);
        setVisible(true);
         JLabel searchMeter=new JLabel("Search meter Number");
         searchMeter.setBounds(20,20,150,20);
         add(searchMeter);

         searchMeterCh=new Choice();
         searchMeterCh.setBounds(180,20,150,20);
         add(searchMeterCh);

         try{
             database c=new database();
             Resultset resultset= (Resultset) c.statement.executeQuery("select * from new_customer");
             while(((ResultSet) resultset).next())
             {
                 searchMeterCh.add(((ResultSet) resultset).getString("meterno"));

             }
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
        JLabel SearchName=new JLabel("     Search name");
        SearchName.setBounds(400,20,100,20);
        add(SearchName);
        searchNameCh=new Choice();
        searchNameCh.setBounds(520,20,150,20);
        add(searchNameCh);
        try{
            database c=new database();
            Resultset resultset= (Resultset) c.statement.executeQuery("select * from new_customer");
            while(((ResultSet) resultset).next())
            {
                searchNameCh.add(((ResultSet) resultset).getString("name"));

            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        table=new JTable();
        try{
             database c=new database();
             Resultset resultset = (Resultset) c.statement.executeQuery("select * from New_customer");
             table.setModel(DbUtils.resultSetToTableModel((ResultSet) resultset));
        }
        catch(Exception e){
            e.printStackTrace();
        }
       JScrollPane scrollPane=new JScrollPane(table);
        scrollPane.setBounds(0,100,700,500);
        scrollPane.setBackground(Color.white);
        add(scrollPane);
        setVisible(true);

        search=new JButton("Search");
        search.setBackground(Color.white);
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);
        setVisible(true);

        print=new JButton("Print");
        print.setBackground(Color.white);
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);
        setVisible(true);

        close=new JButton("Close");
        close.setBackground(Color.white);
        close.setBounds(600,70,80,20);
        close.addActionListener(this);
        add(close);
        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search)
        {
            String query_search="select * from new_customer where meterno ='"+searchMeterCh.getSelectedItem()+"'and name='"+searchNameCh.getSelectedItem()+"'";
            try{
                database c=new database();
                Resultset resultset= (Resultset) c.statement.executeQuery(query_search);
                table.setModel(DbUtils.resultSetToTableModel((ResultSet) resultset));

            }
            catch(Exception E)
            {
                E.printStackTrace();
            }
        }
        else if(e.getSource()==print){
            try{
                table.print();
            }
            catch(Exception E){
                E.printStackTrace();
            }

        }
        else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new customerdetails();
    }
}
