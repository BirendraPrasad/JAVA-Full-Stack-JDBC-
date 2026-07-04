package advance_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteData {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/javafull",
                    "root",
                    "Birendra"
            );

            Statement state = con.createStatement();
            String sql= "DELETE from java  WHERE id='104'";     // delete any data  one by one
            int res = state.executeUpdate(sql);

            if (res>0){

                System.out.println(" Successful ! delete name " );

            }
            else {
                System.out.println(" Unsuccessful ! delete name" );

            }
            con.close();

        }
             catch (Exception e)
            {
                e.printStackTrace();
            }
    }
}
