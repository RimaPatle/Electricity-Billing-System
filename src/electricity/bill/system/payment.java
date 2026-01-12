package electricity.bill.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;

public class payment extends JFrame implements ActionListener {
    JButton back;
    String meter;
    payment(String meter){
        this.meter=meter;

       JEditorPane j=new JEditorPane();
        j.setEditable(false);

    /*  try{
         j.setPage("https://paytm.com/online-payments");
         j.setBounds(400,150,800,600);

        }catch (Exception E)
        {
            E.printStackTrace();
            j.setContentType("text/html");
            j.setText("<html>Error! Error! Error! Error! Error! Error! </html>");
       }*/
        try {
            Desktop.getDesktop().browse(new URI("https://paytm.com/online-payments"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        JScrollPane pane=new JScrollPane(j);
        add(pane);

back=new JButton("Back");
back.setBounds(340,200,80,30);
back.addActionListener(this);
j.add(back);

JLabel heading=new JLabel("For Electricity bill payment use paytm Only");
heading.setBounds(20,40,800,60);
heading.setFont(new Font("Tahoma",Font.BOLD,30));
j.add(heading);

 setSize(800,600);
 setLocation(400,150);
 setVisible(true);

    }
    public static void main(String[] args) {
        new payment("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
setVisible(false);
new pay_bill(meter);
    }
}
