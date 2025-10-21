package queryexecution;

import Utilities.InputUtilities;
import java.sql.*;

/*
 * QueryExecution class is to handle the SQL queries based on the database of Owners,
 * Clients, Properties, RentInfo. Each query has its specific instructions.
 * In the queries, I tried to create an interactive queries.
 */
public class QueryExecution {
    
    /**
     * 1. Find properties rented by a specific client.
     * propertiesByClient method gets text input (Client name) from the user and
     * filters the database using query1 instruction and displays the result. 
    */
    public static void propertiesByClient(Connection con, InputUtilities myKB) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //getting the client name they wish to search from the user
            String clientName = myKB.getUserText("Please enter the client name: ");
            
            //SQL query to find the properties rented by a specific client
            String query1 = "SELECT Properties.Property_Address " +
                            "FROM Properties " +
                            "JOIN RentInfo ON Properties.Property_No = RentInfo.Property_No " +
                            "JOIN Clients ON RentInfo.Client_No = Clients.Client_No " +
                            "WHERE Client_Name LIKE '%" + clientName + "%'";
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query1)) {
                //initializing matched boolean to check if any properties are matched
                boolean matched = false;
                //go through all the result set and if there's any output the result
                while (rs.next()) {
                    //setting the boolean to true if it's matched
                    matched = true;
                    //printing the property address from the result
                    System.out.println("The properties rented by client \"" + clientName + "\": " + rs.getString("Property_Address"));
                }
                //if it's not matched
                if (!matched) {
                    //outputting the message saying no properties are found with the given client name
                    System.out.println("There are no properties found for Client \"" + clientName + "\".");
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the error with sql exceptions
            System.out.println("Error processing query 1--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the error with any other exceptions
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }
    
    
    /**
     * 2. Find total monthly rent for a specific client.
     * totalMonthlyRentByClient method gets text input (Client Name) from the user and runs through 
     * the database using query2 and shows the result to the user (total rent amount).
     */
    public static void totalMonthlyRentByClient(Connection con, InputUtilities myKB) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //getting the client name they wish to search for the monthly rent amount
            String clientName = myKB.getUserText("Enter the client name: ");
            //SQL query to find the total monthly rent amount for a specific client
            String query2 = "SELECT SUM(Properties.Monthly_rent) AS Total_monthly_rent, Clients.Client_Name " +
                            "FROM RentInfo " +
                            "JOIN Clients ON RentInfo.Client_No = Clients.Client_No " +
                            "JOIN Properties ON RentInfo.Property_No = Properties.Property_No " +
                            "WHERE Clients.Client_Name LIKE '%" + clientName + "%' " + 
                            "GROUP BY Clients.Client_No, Clients.Client_Name ";
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query2)) {
                //checking if the query has any results
                if (rs.next()) { //if the query has a result
                    //getting the calculated total monthly rent amount from the query
                    int totalRent = rs.getInt("Total_monthly_rent");
                    //getting the Client's fullname
                    String clientFullname = rs.getString("Client_Name");
                    //outputting the total monthly rent for a specific client with their fullname
                    System.out.println("Total monthly rent for Client \"" + clientFullname + "\" is €" + totalRent + ".");
                } else { //if the query has no result
                    //outputting a message indicating there was no records for that client
                    System.out.println("There are no rent records found for Client \"" + clientName + "\".");
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the error
            System.out.println("Error processing query 2--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the error
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }

    /**
     * 3. Find owner of a specific property.
     * propertyByOwner method gets text input (Property Address) from the user and
     * filters the database using query3 instruction and displays the result (Owner name). 
    */
    public static void propertyByOwner(Connection con, InputUtilities myKB) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //getting the Property address they wish to search for the owner name
            String propertyAddress = myKB.getUserTextAll("Please enter the property address using the given format: <Flat Number Street name, County name>");
            //SQL query to find the owner of a specific property
            String query3 = "SELECT Owner_Name " +
                            "FROM Properties " +
                            "JOIN Owners ON Properties.Owner_No = Owners.Owner_No " +
                            "WHERE Property_Address LIKE '%" + propertyAddress + "%'";
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query3)) {
                //checking if the query has any results
                if (rs.next()) { //if there's any result
                    //outputting the owner name of the property
                    System.out.println("The owner of Property \"" + propertyAddress + "\": " + rs.getString("Owner_Name"));
                } else { //if there's no result
                    //telling the user there was no one found for that address
                    System.out.println("There was no one found for property \"" + propertyAddress +"\"." );
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the error
            System.out.println("Error processing query 3--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the error
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }

    /**
     * 4. Find clients paying above a certain rent.
     * clientsAboveRent method gets numeric input (Min rent amount) from the user and
     * filters the database using query4 instruction and displays the result (Client lists). 
    */
    public static void clientsAboveRent(Connection con, InputUtilities myKB) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //getting the minimum rent value from the user, with constraint of >999
            int rentMin = myKB.getUserInt("Please enter the minimum rent amount: ", 999);
            //SQL query to to find the client lists that pays more that that
            String query4 = "SELECT Clients.Client_Name, Properties.Monthly_rent " +
                            "FROM RentInfo " +
                            "JOIN Clients ON RentInfo.Client_No = Clients.Client_No " +
                            "JOIN Properties ON RentInfo.Property_No = Properties.Property_No " +
                            "WHERE Monthly_rent > " + rentMin;
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query4)) {
                //initializing matched boolean to check if any clients are matched
                boolean matched = false;
                //if the query works output the result with a message
                System.out.println("The clients with rent above €" + rentMin+ ":");
                //go through all the result set and if there's any result
                while (rs.next()) {//loop to find all the clients
                    matched = true;
                    //getting the client name from the database
                    String clientName = rs.getString("Client_Name");
                    //getting the monthly rent amount information from the database
                    int monthlyRent = rs.getInt("Monthly_rent");
                    //outputting the client list with the rent amout
                    System.out.println("* " + clientName + "( €" + monthlyRent + ")");
                }
                if (!matched) { //if it doesn't match
                    //outputting the unmatched message
                    System.out.println("There are no clients found with rent above €" + rentMin + ".");
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the error
            System.out.println("Error processing query 4--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the error
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }
    /**
     * 5. Find total properties owned by a specific owner.
     * totalCountPropertiesByOwner method gets text input (Owner name) from the user and
     * filters the database using query5 instruction and displays the result(Count of properties). 
    */
    public static void totalCountPropertiesByOwner(Connection con, InputUtilities myKB) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //getting the owner name from the user
            String ownerName = myKB.getUserText("Please enter the owner name: ");
            //SQL query to find the total number of properties owned by a specific owner
            String query5 = "SELECT COUNT(Properties.Property_No) AS Total_Properties, Owners.Owner_Name " +
                            "FROM Owners " +
                            "JOIN Properties ON Owners.Owner_No = Properties.Owner_No " +
                            "WHERE Owner_Name LIKE '%" + ownerName + "%' " +
                            "GROUP BY Owners.Owner_No, Owners.Owner_Name ";
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query5)) {
                //checking if the query has any results
                if (rs.next()) {//if there's any result
                    //getting the total number of properties from the database
                    int totalProperties = rs.getInt("Total_Properties");
                    //getting the owner's fullname from the database
                    String ownerFullname = rs.getString("Owner_Name");
                    //ouputting the total number with the owner name
                    System.out.println("The total properties owned by owner \"" + ownerFullname + "\" is " + totalProperties + ".");
                } else {//if there's no result
                    //outputting no result message
                    System.out.println("There are no properties found for owner \"" + ownerName + "\".");
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the sql error
            System.out.println("Error processing query 5--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the other error
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }
    /**
     * 6. Find the client paying the highest rent.
     * highestPayingClient method filters the database using query6
     * instruction and displays the result(Client name who pays the most). 
    */
    public static void highestPayingClient(Connection con) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //SQL query to find the highest paying client
            String query6 = "SELECT Clients.Client_Name, Properties.Monthly_rent AS Highest_Rent " +
                            "FROM RentInfo " +
                            "JOIN Clients ON RentInfo.Client_No = Clients.Client_No " +
                            "JOIN Properties ON RentInfo.Property_No = Properties.Property_No " +
                            "WHERE Properties.Monthly_rent = ( " +
                            "SELECT MAX(Monthly_rent) " +
                            "FROM Properties)";
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query6)) {
                //checking if the query has any results
                if (rs.next()) {//if there's any result
                    //getting client name (highest paying) from the database
                    String clientName = rs.getString("Client_Name");
                    //getting the calculated highest rent amount
                    int highestRent = rs.getInt("Highest_Rent");
                    //outputting the highest paying client with the rent amount
                    System.out.println("The highest paying client: " + clientName + " (€" + highestRent + ")");
                } else { //if there's no result
                    //outputting no result message
                    System.out.println("There are no rent records found.");
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the error
            System.out.println("Error processing query 6--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the error
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }

    /**
     * 7. Find clients renting properties in a specific year.
     * clientsByYear method gets numeric input (Year) from the user and
     * filters the database using query7 instruction and displays the result (Clients list). 
    */
    public static void clientsByYear(Connection con, InputUtilities myKB) {
        //creating statement object to execute the SQL query
        try (Statement stmt = con.createStatement()) {
            //getting numeric value, year from the user with contraint of >2020
            int year = myKB.getUserInt("Enter the year: ", 2020);
            //SQL query to find the clients who rented after the given year
            String query7 = "SELECT Client_Name " +
                            "FROM RentInfo " +
                            "JOIN Clients ON RentInfo.Client_No = Clients.Client_No " +
                            "WHERE YEAR(Rent_start) = " + year;
            
            //executing the query and processing the result set
            try (ResultSet rs = stmt.executeQuery(query7)) {
                //initializing matched boolean to check if any clients are matched
                boolean matched = false;
                //outputting the client lists
                System.out.println("The clients who rented in year \"" + year + "\":");
                //go through all the result set and if there's any result
                while (rs.next()) { //loop to find all the clients
                    matched = true;
                    //client list
                    System.out.println("*" + rs.getString("Client_Name"));
                }
                if (!matched) { //if there's no result
                    //outputting the unmatched message
                    System.out.println("There are no clients found renting in year \"" + year + "\".");
                }
            }
        } catch (SQLException e) {//specific SQL exceptions
            //output the error
            System.out.println("Error processing query 7--> " + e.getMessage());
        } catch (Exception e) { //any other exceptions
            //output the error
            System.out.println("Unexpected Error--> " + e.getMessage());
        }
    }
}
