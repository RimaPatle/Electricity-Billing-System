package electricity.bill.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;

public class main_class extends JFrame implements ActionListener{
 String acctype;
 String meter_pass;
    main_class(String acctype,String meter_pass) {
        this.acctype=acctype;
        this.meter_pass=meter_pass;
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/ebs.png"));
        Image image = imageIcon.getImage().getScaledInstance(1530, 830, Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 = new ImageIcon(image);
        JLabel imageLable = new JLabel(imageIcon2);
        add(imageLable);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);


        JMenu menu=new JMenu("Menu");
        menu.setFont(new Font("serif",Font.PLAIN,15));
       // menuBar.add(menu);




        JMenuItem newcustomer = new JMenuItem("new Customer");
        newcustomer.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon customerimg = new ImageIcon(ClassLoader.getSystemResource("icon/newcustomer.png"));
        Image customerImage=customerimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        newcustomer.setIcon(new ImageIcon(customerImage));
        newcustomer.addActionListener(this);
        menu.add(newcustomer);

        JMenuItem customerdetails = new JMenuItem("Customer Details");
        customerdetails.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon customerdetailsImg = new ImageIcon(ClassLoader.getSystemResource("icon/customerDetails.png"));
        Image customerdetailsImage=customerdetailsImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        customerdetails.setIcon(new ImageIcon(customerdetailsImage));
        customerdetails.addActionListener(this);
        menu.add(customerdetails);

        JMenuItem  depositdetails= new JMenuItem("Deposit Details");
        depositdetails.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon depositdetailsImg = new ImageIcon(ClassLoader.getSystemResource("icon/depositdetails.png"));
        Image depositdetailsImage=depositdetailsImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        depositdetails.setIcon(new ImageIcon(depositdetailsImage));
        depositdetails.addActionListener(this);
        menu.add(depositdetails);

        JMenuItem  calculatebill= new JMenuItem("Calculate Bill");
        calculatebill.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon calculatebillImg = new ImageIcon(ClassLoader.getSystemResource("icon/calculatorbills.png"));
        Image calculatebillImage=calculatebillImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        calculatebill.setIcon(new ImageIcon(calculatebillImage));
        calculatebill.addActionListener(this);
        menu.add(calculatebill);

        JMenu info=new JMenu("Information");
        info.setFont(new Font("serif",Font.PLAIN,15));
       // menuBar.add(info);

        JMenuItem upinfo=new JMenuItem("Update Information");
        upinfo.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon upinfoImg = new ImageIcon(ClassLoader.getSystemResource("icon/refresh.png"));
        Image upinfoImage=upinfoImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        upinfo.setIcon(new ImageIcon(upinfoImage));
        upinfo.addActionListener(this);
        info.add(upinfo);

        JMenuItem viewinfo=new JMenuItem("View Information");
        viewinfo.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon viewinfoImg = new ImageIcon(ClassLoader.getSystemResource("icon/information.png"));
        Image viewinfoImage=viewinfoImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        viewinfo.setIcon(new ImageIcon(viewinfoImage));
        viewinfo.addActionListener(this);
        info.add(viewinfo);

        JMenu user=new JMenu("User");
        user.setFont(new Font("serif",Font.PLAIN,15));
       // menuBar.add(user);

        JMenuItem paybill=new JMenuItem("Pay Bill");
        paybill.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon paybillImg = new ImageIcon(ClassLoader.getSystemResource("icon/pay.png"));
        Image paybillImage=paybillImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        paybill.setIcon(new ImageIcon(paybillImage));
        paybill.addActionListener(this);
        user.add(paybill);

        JMenuItem billdetails=new JMenuItem("Bill details");
        billdetails.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon billdetailsImg = new ImageIcon(ClassLoader.getSystemResource("icon/detail.png"));
        Image billdetailsImage=billdetailsImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        billdetails.setIcon(new ImageIcon(billdetailsImage));
        billdetails.addActionListener(this);
        user.add(billdetails);


        JMenu bill=new JMenu("Bill");
       bill.setFont(new Font("serif",Font.PLAIN,15));
       // menuBar.add(bill);

        JMenuItem genbill=new JMenuItem("Generate Bill");
        genbill.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon genbillImg = new ImageIcon(ClassLoader.getSystemResource("icon/bill.png"));
        Image genbillImage=genbillImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        genbill.setIcon(new ImageIcon(genbillImage));
        genbill.addActionListener(this);
        bill.add(genbill);

        JMenu utility=new JMenu("Utility");
        utility.setFont(new Font("serif",Font.PLAIN,15));
      //  menuBar.add(utility);

        JMenuItem notepad=new JMenuItem("Notepad");
        notepad.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon notepadImg = new ImageIcon(ClassLoader.getSystemResource("icon/notepad (1).png"));
        Image notepadImage=notepadImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        notepad.setIcon(new ImageIcon(notepadImage));
        notepad.addActionListener(this);
        utility.add(notepad);

        JMenuItem calculator=new JMenuItem("Calculator");
        calculator.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon calculatorImg = new ImageIcon(ClassLoader.getSystemResource("icon/calculator.png"));
        Image calculatorImage=calculatorImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        calculator.setIcon(new ImageIcon(calculatorImage));
       calculator.addActionListener(this);
        utility.add(calculator);

        JMenu exit=new JMenu("Exit");
        exit.setFont(new Font("serif",Font.PLAIN,15));
      //  menuBar.add(exit);

        JMenuItem eexit=new JMenuItem("Exit");
        eexit.setFont(new Font("monospaced", Font.PLAIN, 14));
        ImageIcon eexitImg = new ImageIcon(ClassLoader.getSystemResource("icon/exit.png"));
        Image eexitImage=eexitImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        eexit.setIcon(new ImageIcon(eexitImage));
        eexit.addActionListener(this);
        exit.add(eexit);

if(acctype.equals("Admin")) {
    menuBar.add(menu);
}
else {
    menuBar.add(bill);
    menuBar.add(user);
    menuBar.add(info);
}
        menuBar.add(utility);
        menuBar.add(exit);



        setLayout(new FlowLayout());
        setVisible(true);
    }
    public static void main(String[] args) {

        new main_class("","")
        ;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String msz = e.getActionCommand();
        if (msz.equals("new Customer")) {
            try {
                new newCustomer();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Customer Details")) {
            try {
                new customerdetails();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Deposit Details")) {
            try {
                new deposit_details();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Calculate Bill")) {
            try {
                new Calculate_bill();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("View Information")) {
            try {
                new view_information(meter_pass);
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Update Information")) {
            try {
                new update_information(meter_pass);
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Bill details")) {
            try {
                new bill_details(meter_pass);
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Calculator")) {
            try {
                Runtime.getRuntime().exec("calc.exe");
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Notepad")) {
            try {
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (msz.equals("Exit")) {
           setVisible(false);
           new login();
        }
        else if (msz.equals("Pay Bill")) {
            try {
              new pay_bill(meter_pass);
            } catch (Exception E) {
                E.printStackTrace();
            }
        }
        else if (msz.equals("Generate Bill")) {
            try {
                new generate_bill(meter_pass);
            } catch (Exception E) {
                E.printStackTrace();
            }
        }
    }

}
