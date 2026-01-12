package electricity.bill.system;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class view_information extends JFrame implements ActionListener {
    String view;
    JButton cancel;
    view_information(String view)
    {
        this.view=view;
  setBounds(350,150,850,650);
  getContentPane().setBackground(Color.WHITE);
  setLayout(null);

  JLabel heading =new JLabel("View Customer Information");
  heading.setBounds(250,0,500,40);
  heading.setFont(new Font("serif",Font.BOLD,20));
  add(heading);

        JLabel nameLabel =new JLabel("Name");
        nameLabel .setBounds(70,80,100,20);
        add(nameLabel);

        JLabel nameLabelText =new JLabel("");
        nameLabelText .setBounds(200,80,150,20);
        add(nameLabelText);

        JLabel meter_no =new JLabel("Meter no");
        meter_no .setBounds(70,140,100,20);
        add(meter_no);

        JLabel meter_noText =new JLabel("");
        meter_noText.setBounds(200,140,150,20);
        add(meter_noText);

        JLabel address =new JLabel("Address");
        address .setBounds(70,200,100,20);
        add(address);

        JLabel addressText =new JLabel("");
        addressText.setBounds(200,200,150,20);
        add(addressText);

        JLabel city =new JLabel("City");
        city .setBounds(70,260,100,20);
        add(city);

        JLabel citytext =new JLabel("");
        citytext.setBounds(200,260,150,20);
        add(citytext);

        JLabel state =new JLabel("State");
        state .setBounds(500,80,100,20);
        add(state);

        JLabel statetext =new JLabel("");
        statetext.setBounds(600,80,150,20);
        add(statetext);

        JLabel email =new JLabel("Email");
        email.setBounds(500,140,100,20);
        add(email);

        JLabel emailtext =new JLabel("");
        emailtext.setBounds(600,140,150,20);
        add(emailtext);

        JLabel phone =new JLabel("phone no.");
        phone.setBounds(500,200,100,20);
        add(phone);

        JLabel phonetext =new JLabel("");
        phonetext.setBounds(600,200,150,20);
        add(phonetext);

        try{
            database c=new database();
            Resultset resultset= (Resultset) c.statement.executeQuery("select * from new_customer where meterno ='"+view+"'");
            if(((ResultSet) resultset).next())
            {
                nameLabelText.setText(((ResultSet) resultset).getString("name"));
                meter_noText.setText(((ResultSet) resultset).getString("meterno"));
                addressText.setText(((ResultSet) resultset).getString("address"));
                citytext.setText(((ResultSet) resultset).getString("city"));
                statetext.setText(((ResultSet) resultset).getString("state"));
                emailtext.setText(((ResultSet) resultset).getString("email"));
                phonetext.setText(((ResultSet) resultset).getString("phone_no"));

            }
        }
        catch(Exception E){
            E.printStackTrace();
    }
       cancel=new JButton("Cancel");
        cancel.setBackground(new Color(24,118,242));
        cancel.setForeground(Color.white);
        cancel.setBounds(220,350,120,25);
        cancel.addActionListener(this);
        add(cancel);
         ImageIcon a1=new ImageIcon(ClassLoader.getSystemResource("icon/viewInfo.png"));
         Image a2=a1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(a2);
         JLabel img=new JLabel(i3);
         img.setBounds(100,320,600,300);
         add(img);
        setVisible(true);

    }

    public static void main(String[] args) {
        new view_information("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
  if(e.getSource()==cancel)
  {
      setVisible(false);
  }
    }
}
