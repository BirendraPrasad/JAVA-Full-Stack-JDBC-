package advance_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class test {
    public static void main(String[] args) {
        //load driver
        //get connection
        // create statement
        //execute query
        //close conn

        try {
            // load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // get connection
            Connection connection= DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/javafull",
                    "root",
                    "Birendra"
            );

            //create statement
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("select * from java");
            while (resultSet.next())
            {
                System.out.println(resultSet.getInt("id")
                        +" " +resultSet.getString("name"));
            }
            connection.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
