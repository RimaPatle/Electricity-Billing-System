package electricity.bill.system;

import com.mysql.cj.protocol.Resultset;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class deposit_details extends JFrame implements ActionListener {
    Choice searchMeterCh,monthch;
    JTable table;
    JButton search,print,close;
    deposit_details()
    {
        super("Deposits Details");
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
            Resultset resultset= (Resultset) c.statement.executeQuery("select * from bill");
            while(((ResultSet) resultset).next())
            {
                searchMeterCh.add(((ResultSet) resultset).getString("meter_no"));

            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        JLabel SearchMonth=new JLabel("      Search month");
        SearchMonth.setBounds(400,20,100,20);
        add(SearchMonth);
        monthch=new Choice();
        monthch.add("January");
        monthch.add("Febraury");
        monthch.add("March");
        monthch.add("April");
        monthch.add("May");
        monthch.add("June");
        monthch.add("July");
        monthch.add("August");
        monthch.add("September");
        monthch.add("October");
        monthch.add("November");
        monthch.add("December");
        monthch.setBounds(520,20,150,20);
        add(monthch);

        table=new JTable();
        try{
            database c=new database();
            Resultset resultset = (Resultset) c.statement.executeQuery("select * from bill");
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
            String query_search="select * from bill where meter_no ='"+searchMeterCh.getSelectedItem()+"'and month='"+monthch.getSelectedItem()+"'";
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
        new deposit_details();
    }

}
