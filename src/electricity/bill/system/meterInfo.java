package electricity.bill.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class meterInfo extends JFrame implements ActionListener {
    String meternumber;
    Choice meterLocCh,metertypch,phaseCodech,billTypech;
  JButton submit;
  JLabel meterNumText;
    meterInfo(String meternumber)
    {
        this.meternumber=meternumber;
        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(252,186,3));
        add(panel);

        JLabel heading=new JLabel("Meter Information");
        heading.setBounds(180,10,200,20);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(heading);

        JLabel meterNumber =new JLabel("Meter Number");
        meterNumber .setBounds(50,80,100,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(meterNumber );

       meterNumText= new JLabel(meternumber);
        meterNumText.setBounds(180,80,150,20);
        panel.add(meterNumText);

        JLabel meterLoc =new JLabel("Meter Location");
        meterLoc .setBounds(50,120,100,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(meterLoc);

        meterLocCh=new Choice();
        meterLocCh.add("Outside");
        meterLocCh.add("Inside");
        meterLocCh.setBounds(180,120,150,20);
        panel.add(meterLocCh);

        JLabel metertyp =new JLabel("Meter Type");
        metertyp .setBounds(50,160,100,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(metertyp);

        metertypch=new Choice();
        metertypch.add("Electric Meter");
        metertypch.add("Solar Meter");
        metertypch.add("Smart Meter");
        metertypch.setBounds(180,160,150,20);
        panel.add(metertypch);

         JLabel phasecode =new JLabel("Phase Code");
        phasecode  .setBounds(50,200,100,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(phasecode );

        phaseCodech=new Choice();
        phaseCodech.add("011");
        phaseCodech.add("022");
        phaseCodech.add("033");
        phaseCodech.add("044");
        phaseCodech.add("055");
        phaseCodech.add("066");
        phaseCodech.add("077");
        phaseCodech.add("088");
        phaseCodech.add("099");
        phaseCodech.setBounds(180,200,150,20);
        panel.add(phaseCodech);

       JLabel billType =new JLabel("Bill Type");
       billType  .setBounds(50,240,100,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(billType );

        billTypech=new Choice();
        billTypech.add("Normal");
        billTypech.add("Industrial");
        billTypech.setBounds(180,240,150,20);
        panel.add(billTypech);

       JLabel day =new JLabel("30 days Billing Time...");
        day  .setBounds(50,280,200,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(day );

        JLabel note =new JLabel("Note:-");
        note .setBounds(50,320,100,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(note );

        JLabel note1 =new JLabel("By default bill is calculated for 30 days Only");
        note1 .setBounds(50,340,300,20);
        //customerName .setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(note1 );

        submit=new JButton("Submit");
        submit.setBounds(220,390,100,25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        panel.add(submit);

        setLayout(new BorderLayout());
        add(panel,"Center");
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/details.png"));
        Image i2=i1.getImage().getScaledInstance(230,200,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel imgLabel=new JLabel(i3);
        add(imgLabel,"East");


        setSize(700,500);
     setLocation(400,200);
     setVisible(true);
    }

    public static void main(String[] args) {
        new meterInfo("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==submit)
    {

        String smeterNum=meternumber;
        String smeterLoc=meterLocCh.getSelectedItem();
        String smeterTyp=metertypch.getSelectedItem();
        String sphaseCode=phaseCodech.getSelectedItem();
        String sbillTyp=billTypech.getSelectedItem();
        String sdays="30";


        String  query_MeterInfo="insert into meter_info values('"+smeterNum+"','"+smeterLoc+"','"+smeterTyp+"','"+sphaseCode+"','"+sbillTyp+"','"+sdays+"')";
         try{
             database c=new database();
             c.statement.executeUpdate(query_MeterInfo);
             JOptionPane.showMessageDialog(null,"Meter Information Submitted Successfully");

             setVisible(false);
         }catch(Exception E)
         {
             E.printStackTrace();
         }
    }
    else{
        setVisible(false);
    }
    }
}
