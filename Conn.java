//JDBC connection has 5 steps
//create connection
//1)Register the Driver
//2)create Connection
//3)create statement
//4)execute query
//5)close connection
package bank.management.system;

import java.sql.*;


public class Conn {
    
    Connection c;//global variable for connection
    Statement s;
    
    public Conn(){//we have to handle exceptions over here because mysql is external entity so ...there are chances of run time error
        try{
            //REGISTER THE DRIVER
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem","root","root");
            s=c.createStatement();
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}
