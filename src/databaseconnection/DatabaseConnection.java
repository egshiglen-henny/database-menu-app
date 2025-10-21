//DatabaseConnection package is for connecting to the ClientRentalDB in mySQL to use the database
package databaseconnection;

//importing the necessary Java SQL classes 
import java.sql.*;


public class DatabaseConnection {

    public static Connection getConnection() {
        
        //try and catch exceptions to remove other abnormalities
        try{
            //tell the system to use the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //instead of using drivermanager to get the connection, declaring a connection called con
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ClientRentalDB", "root", "pass1234!");
            
            //if the connection is successful, output a message 
            System.out.println("Connection to the ClientRentalDB is Successful!");
            
            //create a statement object
            Statement stmt = con.createStatement();
            
            //return the usable database connection
            return con;
            
        }catch(SQLException e){ //specific SQL exceptions
            System.out.println("SQL Error -->");
            System.out.println(e.getMessage()); //output the error
            System.out.println(e.getSQLState()); // output the sql state error 
            return null; //if the sql exceptions occur, return null
        }
        catch (ClassNotFoundException e){ //if the JDBC driver class can't be found
            System.out.println("Class error -->" + e.getMessage());
            return null; //if the class isn't found, return null
        }
    }
}
    


