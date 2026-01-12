package electricity.bill.system;

import com.mysql.cj.protocol.ColumnDefinition;
import com.mysql.cj.protocol.Resultset;
import com.mysql.cj.protocol.ResultsetRows;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.net.URI;
import java.sql.SQLException;

public class pay_bill extends JFrame implements ActionListener {
    String meter;
    Choice monthch;

    JButton pay,back;
    pay_bill(String meter)
    {
        this.meter=meter;
 setSize(900,600);
 setLocation(300,150);
 setLayout(null);

 JLabel heading =new JLabel("Pay Bill");
 heading.setFont(new Font("Tahoma",Font.BOLD,24));
 heading.setBounds(120,5,400,30);
 add(heading);

 JLabel meterNumber=new JLabel("Meter Number");
 meterNumber.setBounds(35,80,200,20);
 add(meterNumber);

 JLabel meterNumberText=new JLabel("");
 meterNumberText.setBounds(300,80,200,20);
 add(meterNumberText);

        JLabel name=new JLabel("Name");
        name.setBounds(35,140,200,20);
        add(name);

        JLabel nameText=new JLabel("");
        nameText.setBounds(300,140,200,20);
        add(nameText);

        JLabel month=new JLabel("Month");
        month.setBounds(35,200,200,20);
        add(month);

        monthch=new Choice();
        monthch.add("January");
        monthch.add("February");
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
        monthch.setBounds(300,200,150,20);
        add(monthch);

        JLabel unit=new JLabel("Unit");
        unit.setBounds(35,260,200,20);
        add(unit);

        JLabel unitText=new JLabel("");
        unitText.setBounds(300,260,200,20);
        add(unitText);

        JLabel totalBill=new JLabel("Total Bill");
        totalBill.setBounds(35,320,200,20);
        add(totalBill);

        JLabel totalBillText=new JLabel("");
        totalBillText.setBounds(300,320,200,20);
        add(totalBillText);

        JLabel status=new JLabel("Status");
        status.setBounds(35,380,200,20);
        add(status);

        JLabel statusText=new JLabel("");
        statusText.setBounds(300,380,200,20);
        statusText.setForeground(Color.red);
        add(statusText);

        try{
  database c=new database();
            Resultset resultset= (Resultset) c.statement.executeQuery("select * from New_customer where  meterno='"+meter+"'");
           while(((ResultSet) resultset).next())
            {
                meterNumberText.setText(meter);
                nameText.setText(((ResultSet) resultset).getString("name"));

            }
        }
        catch(Exception e){
            e.printStackTrace();
    }

        monthch.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                database c=new database();
                try{
                    Resultset resultset= (Resultset) c.statement.executeQuery("select * from bill where  meter_no='"+meter+"' and month='"+monthch.getSelectedItem()+"'");
                    while(((ResultSet) resultset).next())
                    {

                        unitText.setText(((ResultSet) resultset).getString("unit"));
                        totalBillText.setText(((ResultSet) resultset).getString("total_bill"));
                        statusText.setText(((ResultSet) resultset).getString("status"));
                    }
                } catch (Exception E) {
                   E.printStackTrace();
                }
            }
        });

        pay=new JButton("Pay");
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.white);
        pay.setBounds(100,460,100,25);
        pay.addActionListener(this);
        add(pay);

        back=new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.setBounds(250,460,100,25);
        back.addActionListener(this);
        add(back);


        setVisible(true);
    }
    public static void main(String[] args) {
        new pay_bill("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
if(e.getSource()==pay)
{
   try{
database c=new database();
c.statement.executeUpdate("Update bill set status ='Paid' where meter_no='"+meter+"' and month='"+monthch.getSelectedItem()+"'");

    }catch(Exception E)
    {

        E.printStackTrace();
    }
    setVisible(false);
    new payment(meter);

}
else{
    setVisible(false);
}
    }
}
