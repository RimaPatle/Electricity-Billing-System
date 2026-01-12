package electricity.bill.system;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class generate_bill extends JFrame implements ActionListener {
    String meter;
    Choice monthch;
    JTextArea area;

    JButton bill;
    generate_bill(String meter){

this.meter=meter;
setSize(500,700);
setLocation(500,30);
setLayout(new BorderLayout());
JPanel panel=new JPanel();

JLabel heading =new JLabel("Generate Bill");

JLabel meter_no=new JLabel(meter);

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

        area=new JTextArea(50,15);
        area.setText("\n\n\t-----------click on the-------Generate Bill----------");
        area.setFont(new Font("Senserif",Font.ITALIC,15));

        JScrollPane pane=new JScrollPane(area);

        bill=new JButton("Generate Bill");
        bill.addActionListener(this);

        add(pane);
        panel.add(heading);
        panel.add(meter_no);
        panel.add(monthch);
        add(panel,"North");
        add(bill,"South");
        setVisible(true);

    }
    public static void main(String[] args) {
        new generate_bill("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
try{
    database c=new database();
    String smonth=monthch.getSelectedItem();
    area.setText("\n Power Limited \n Electricity Bill For Month of "+smonth+" 2025\n\n\n");
    Resultset resultSet= (Resultset) c.statement.executeQuery("select * from new_customer where  meterno='"+meter+"'");

        if ( ((ResultSet) resultSet).next()){
            area.append("\n    Customer Name        : "+((ResultSet) resultSet).getString("name"));
            area.append("\n    Customer Meter Number: "+((ResultSet) resultSet).getString("meterno"));
            area.append("\n    Customer Address     : "+((ResultSet) resultSet).getString("address"));
            area.append("\n    Customer City        : "+((ResultSet) resultSet).getString("city"));
            area.append("\n    Customer State       : "+((ResultSet) resultSet).getString("state"));
            area.append("\n    Customer Email       : "+((ResultSet) resultSet).getString("email"));
            area.append("\n    Customer Phone Number       : "+((ResultSet) resultSet).getString("phone_no"));

        }

   resultSet= (Resultset) c.statement.executeQuery("select * from meter_info where meter_number ='"+meter+"'");
        if (((ResultSet) resultSet).next()){
            area.append("\n    Customer Meter Location        : "+((ResultSet) resultSet).getString("meter_Location"));
            area.append("\n    Customer Meter Type: "+((ResultSet) resultSet).getString("meter_type"));
            area.append("\n    Customer Phase Code   : "+((ResultSet) resultSet).getString("phase_Code"));
            area.append("\n    Customer Bill Type        : "+((ResultSet) resultSet).getString("Bill_Type"));
            area.append("\n    Customer Days      : "+((ResultSet) resultSet).getString("days"));


        }
 resultSet= (Resultset) c.statement.executeQuery("select * from tax");
        if (((ResultSet) resultSet).next()){
            area.append("\n    Cost Per Unit        : "+ ((ResultSet) resultSet).getString("cost_per_unit"));
            area.append("\n   Meter Rent: "+((ResultSet) resultSet).getString("meter_rent"));
            area.append("\n   Service Charge   : "+((ResultSet) resultSet).getString("service_charge"));
            area.append("\n   Service Tax        : "+((ResultSet) resultSet).getString("service_tax"));
            area.append("\n   Swacch Bharat Acss     : "+((ResultSet) resultSet).getString("swaccha_Bharat_tax"));
            area.append("\n   Fixed Tax     : "+((ResultSet) resultSet).getString("fixed_tax"));

        }
     resultSet= (Resultset) c.statement.executeQuery("select * from bill where meter_no = '"+meter+"' and month = '"+monthch.getSelectedItem()+"'");
        if (((ResultSet) resultSet).next()) {
            area.append("\n    Current Month       : " + ((ResultSet) resultSet).getString("month"));
            area.append("\n   Units Consumed: " + ((ResultSet) resultSet).getString("unit"));
            area.append("\n   Total Charges   : " + ((ResultSet) resultSet).getString("total_bill"));
            area.append("\n Total Payable: "+((ResultSet) resultSet).getString("total_bill"));
        }

}
catch(Exception E)
{
    E.printStackTrace();
}
    }
}
