package electricity.bill.system;
import com.mysql.cj.protocol.Resultset;

import javax.lang.model.element.Name;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener {
    Choice loginAsCh;
    JTextField metertext,emptext,userNametext,Nametext,passtext;
    JButton create,back;
    Signup()
    {
        super("Signup");
        getContentPane().setBackground(Color.getHSBColor(216, 173, 230));
        JLabel createAs=new JLabel("Create Account As");
        createAs.setBounds(30,50,125,20);
        add(createAs);

        loginAsCh =new Choice();
        loginAsCh.add("Admin");
        loginAsCh.add("Customer");
        loginAsCh.setBounds(170,50,125,20);
        add(loginAsCh);

        JLabel meterNo=new JLabel("Meter Number");
        meterNo.setBounds(30,100,120,20);
        meterNo.setVisible(false);
        add(meterNo);

        metertext=new JTextField();
        metertext.setBounds(170,100,125,20);
        metertext.setVisible(false);
        add(metertext);

        JLabel employerID=new JLabel("Employer ID");
       employerID.setBounds(30,100,120,20);
        employerID.setVisible(true);
        add(employerID);


        emptext=new JTextField();
        emptext.setBounds(170,100,125,20);
        emptext.setVisible(true);
        add(emptext);

        JLabel userName =new JLabel("UserName");
        userName.setBounds(30,140,125,20);
        add(userName);

        userNametext=new JTextField("");
        userNametext.setBounds(170,140,125,20);
        add(userNametext);

        JLabel Name=new JLabel("Name");
        Name.setBounds(30,180,125,20);
        add(Name);

        Nametext=new JTextField("");
        Nametext.setBounds(170,180,125,20);
        add(Nametext);

        metertext.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {

            }

            @Override
            public void focusLost(FocusEvent e) {
                try{
                    database c=new database();
                    Resultset resultset= (Resultset) c.statement.executeQuery("select * from Signup where meter_no ='"+metertext.getText()+"'");
                    if(((ResultSet) resultset).next())
                    {
                       Nametext.setText(((ResultSet) resultset).getString("name"));

                    }
                } catch(Exception E)
  {
      E.printStackTrace();
  }
            }
        });

        JLabel Password=new JLabel("Password");
        Password.setBounds(30,220,125,20);
        add(Password);

        passtext=new JTextField();
        passtext.setBounds(170,220,125,20);
        add(passtext);

        loginAsCh.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
            String user =loginAsCh.getSelectedItem();
            if(user.equals("Customer"))
            {
                employerID.setVisible(false);
                emptext.setVisible(false);
                Nametext.setVisible(true);////////////////
                meterNo.setVisible(true);
                metertext.setVisible(true);
            }
            else{
                employerID.setVisible(true);
                emptext.setVisible(true);
                meterNo.setVisible(false);
                metertext.setVisible(false);
            }
            }
        });

        create =new JButton("Create");
        create.setBackground(Color.GRAY);
        create.setForeground(Color.black);
        create.setBounds(50,285,100,25);
        create.addActionListener(this);
        add(create);

        back =new JButton("Back");
        back.setBackground(Color.GRAY);
        back.setForeground(Color.black);
        back.setBounds(180,285,100,25);
        back.addActionListener(this);
        add(back);

        ImageIcon boyIcon=new ImageIcon(ClassLoader.getSystemResource("icon/boy.png"));
        Image boyImg=boyIcon.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon boyIcon2=new ImageIcon(boyImg);
        JLabel boylabel=new JLabel(boyIcon2);
        boylabel.setBounds(320,30,250,250);
        add(boylabel);


setSize(600,380);
setLocation(500,200);
setLayout(null);
setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==create)
        {
       String sloginAs =loginAsCh.getSelectedItem();
       String susername=userNametext.getText();
       String sname=Nametext.getText();
       String spassword=passtext.getText();
       String smeter=metertext.getText();
       try {
//           database c = new database();
////           //String query = null;
////           if(loginAsCh.equals("Admin")) {
////           query = "insert into Signup value('" + smeter + "', '" + susername + "', '" + sname + "','" + spassword + "','" + sloginAs + "')";
////       }
////
////           else{
////               query="update Signup set username ='"+susername+"',password = '"+spassword+"',usertype='"+sloginAs+"'where meter_no ='"+smeter+"'";
////           }

//           c.statement.executeUpdate(query);
//           String query = null;
//
//           if(loginAsCh.getSelectedItem().equals("Admin")) {
//               // Admin ke liye INSERT
//               query = "INSERT INTO Signup(meter_no, username, name, password, usertype) VALUES('"
//                       + smeter + "', '" + susername + "', '" + sname + "','" + spassword + "','" + sloginAs + "')";
//           } else {
//              //for customers
//             query=  "INSERT INTO Signup(meter_no, username, name, password, usertype) VALUES('"
//                       + smeter + "', '" + susername + "', '" + sname + "','" + spassword + "','" + sloginAs + "')";
//
//           }

// Execute the query
           database c = new database();

           if (loginAsCh.getSelectedItem().equals("Admin")) {

               // Admin → Signup table
               String query1 =
                       "INSERT INTO Signup(meter_no, username, name, password, usertype) VALUES('"
                               + smeter + "','" + susername + "','" + sname + "','" + spassword + "','" + sloginAs + "')";

               c.statement.executeUpdate(query1);

           } else {

               // Customer → Signup table
               String query1 =
                       "INSERT INTO Signup(meter_no, username, name, password, usertype) VALUES('"
                               + smeter + "','" + susername + "','" + sname + "','" + spassword + "','" + sloginAs + "')";

               // Customer → new_customer table
               String query2 =
                       "INSERT INTO new_customer(name, meterno) VALUES('"
                               + sname + "','" + smeter + "')";

               c.statement.executeUpdate(query1);
               c.statement.executeUpdate(query2);
           }

         JOptionPane.showMessageDialog(null,"Account created Successfully");
         setVisible(false);
         new login();
       }
       catch (Exception E)
       {
           E.printStackTrace();
       }
        }
        else if(e.getSource()==back){
            setVisible(false);
            new login();
        }
    }
    public static void main(String args[])
    {
new Signup();
    }
}
