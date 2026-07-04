package advance_java;

import java.sql.*;

public class metadata {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/javafull",
                    "root",
                    "Birendra"
            );
            //============================================
            // part-1  :- Database Metadata (info about the software )
            //========================================
            DatabaseMetaData metadb = con.getMetaData();
            System.out.println("Driver name:-" +metadb.getDriverName() );
            System.out.println("Driver name:-" +metadb.getDriverVersion() );
            System.out.println("Driver name:-" +metadb.getUserName() );
            System.out.println("Driver name:-" +metadb.getURL() );


            //============================================
            // part-1  :- Database Metadata (info about the software )
            //========================================

            Statement state = con.createStatement();
            ResultSet RS = state.executeQuery("select * from java");
            ResultSetMetaData RSMD = RS.getMetaData();
            System.out.println("=== Table Resultset ====");

            // 1 how many columns are in this table ?
            int totalColumn = RSMD.getColumnCount();
            System.out.println("Total column" +totalColumn);

            //2 what are the name and types of columns ?
            System.out.println("---------");
            System.out.println("column index | Column name |  column Type ");
            System.out.println("---------");

            //loop from 1 to total columns

            for (int i=1; i<totalColumn; i++)
            {
                System.out.println(" " +i+ " | " +RSMD.getColumnName(i)+ "  |  " + RSMD.getColumnTypeName(i));
               // System.out.println(" " +i+ " | " +RSMD.getColumnName(i)+ "  |  " + RSMD.getColumnTypeName(i));
            }
            System.out.println(" ----------------");

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
