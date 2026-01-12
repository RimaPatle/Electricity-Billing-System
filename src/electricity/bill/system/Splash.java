package electricity.bill.system;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLOutput;

public class Splash extends JFrame{

    Splash()
    {
        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/Splash.jpg"));
        Image imageOne =imageIcon.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2=new ImageIcon(imageOne);
        JLabel imageLabel=new JLabel(imageIcon);
        add(imageLabel);
setSize(600,400);
setLocation(500,200);
setVisible(true);
try{
Thread.sleep(5000);
setVisible(false);


new login();
}
catch(Exception e){
    e.printStackTrace();
    System.out.println(e);

    }
    }
    public static void main(String[] args) {

        new Splash();
    }
}
