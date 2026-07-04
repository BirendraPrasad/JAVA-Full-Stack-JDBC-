package advance_java;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.Statement;

public class insertData {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/javafull",
                    "root",
                    "Birendra"
            );

            Statement state = con.createStatement();
            String sql= "INSERT INTO java values(106,'vignesh')";     // insert any data  one by one
            int res = state.executeUpdate(sql);
            System.out.println(" Successful ! insert name" +res);
            con.close();

        }
             catch (Exception e)
            {
                e.printStackTrace();
            }
    }
}
