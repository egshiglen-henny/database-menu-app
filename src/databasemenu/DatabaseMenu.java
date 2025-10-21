package databasemenu;

//importing the necessary Java SQL classes 
import java.sql.*;

//calling all the other packages to use their methods and classes
import Utilities.InputUtilities;
import databaseconnection.DatabaseConnection;
import menuoption.MenuOption;
import queryexecution.QueryExecution;

//DatabaseMenu class is the main class to execute the database menu and user interactions
public class DatabaseMenu {

    public static void main(String[] args) {
        
        //calling InputUtilities to get inputs with constraints
        InputUtilities myKB = new InputUtilities();
        //initializing con to null, without it it was giving error
        Connection con = null;

        try {
            //using DatabaseConnection to get the connection from ClientRentalDB
            con = DatabaseConnection.getConnection();
            if (con == null){
                System.out.println("Database couldn't be found or failed to make a connection. Please check your resources.");
                return;//exit the program if the connection fails
            }
            else {
                //System.out.println("Connected to the database successfully!");
                
                //initialize boolean to avoid infinite loop
                boolean working = true;
                
                //loop to output the menu and execute the user options
                while (working) {
                    
                    //show the menu options from MenuOptions package
                    MenuOption.showMenu();

                    //get user option using getUserInt from input utilities that's valid from 1 to 8
                    //getUserInt("Prompt", min value, max value
                    int option = myKB.getUserInt("Please enter your choice (1-8): ", 1, 8);
                    
                    //operate the menu options using switch-case
                    switch (option) {
                        //Query 1. Find properties rented by a specific client.
                        case 1:
                            QueryExecution.propertiesByClient(con, myKB);
                            break;
                        //Query 2. Find total monthly rent for a specific client.
                        case 2:
                            QueryExecution.totalMonthlyRentByClient(con, myKB);
                            break;
                        //Query 3. Find owner of a specific property.
                        case 3:
                            QueryExecution.propertyByOwner(con, myKB);
                            break;
                        //Query 4. Find clients paying above a certain rent.
                        case 4:
                            QueryExecution.clientsAboveRent(con, myKB);
                            break;
                        //Query 5. Find total properties owned by a specific owner.
                        case 5:
                            QueryExecution.totalCountPropertiesByOwner(con, myKB);
                            break;
                        //Query 6. Find the client paying the highest rent.
                        case 6:
                            QueryExecution.highestPayingClient(con);
                            break;
                        //Query 7. Find clients renting properties in a specific year
                        case 7:
                            QueryExecution.clientsByYear(con, myKB);
                            break;
                        //Exit choice : 8. QUIT
                        case 8:
                            System.out.println("Quitting the program...");
                            //signals the loop to stop
                            working = false;
                            break;
                        //if the user enters any other cases 
                        default:
                            System.out.println("That is not a valid menu option!!!");
                    }
                }
            }
        } catch (Exception e) { //check all the exceptions and output the error message
            System.out.println("Error: " + e.getMessage());
        }
    }
}