package electricity.bill.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class database {
   // Class.forName("com.mysql.cj.jdbc.Driver");
    Connection connection;
    Statement statement;
    database(){
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Bill_system", "root", "rima@2004");
            statement =connection.createStatement();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
