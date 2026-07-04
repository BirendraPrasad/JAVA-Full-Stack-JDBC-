package Records_Data;

import java.sql.*;
import java.util.Collection;
import java.util.Scanner;

public class stdDetails {
    public static void main(String[] args) {

        try {
            Connection collec= DriverManager.getConnection(DBConnection.url, DBConnection.username,DBConnection.password);

            Scanner sc = new Scanner(System.in);
            while (true)
            {
                System.out.println("\n====Student Records=======");    // databases   (studentrecords )
                System.out.println("1. Insert Student");
                System.out.println("2. Update marks");
                System.out.println("3. Delete Student");
                System.out.println("4. Search Student");
                System.out.println("5. Exit ");
                System.out.println(" Enter your choice: ");

                int choice=sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Enter the roll no:");
                        int roll = sc.nextInt();

                        System.out.println("Enter name:");
                        String name = sc.next();

                        System.out.println("Enter the marks:");
                        double marks = sc.nextDouble();


                        // Query: insert into Student value(roll,name,marks)
                        PreparedStatement ps = collec.prepareStatement("insert into Student value(?,?,?)");
                        ps.setInt(1, roll);
                        ps.setString(2, name);
                        ps.setDouble(3, marks);

                        int rows = ps.executeUpdate();
                        System.out.println(rows + "record inserted.");
                        break;

                    case 2: // update
                        System.out.println("enter roll to update:");
                        int rolls = sc.nextInt();

                        System.out.println("enter new marks:");
                        double newmarks = sc.nextDouble();

                        PreparedStatement ps1 = collec.prepareStatement("update student marks? where rollno=?");
                        ps1.setDouble(1, newmarks);
                        ps1.setInt(2, rolls);

                        int updated = ps1.executeUpdate();
                        if (updated > 0) {
                            System.out.println(" record update");
                        } else {
                            System.out.println("roll number not found");

                        }
                        break;
                    case 3:
                        System.out.println("enter roll to delete:");
                        int rs = sc.nextInt();

                        // System.out.println("enter new marks:");
                        //double newmarks=sc.nextDouble();

                        PreparedStatement ps2 = collec.prepareStatement("delete from  student  where rollno=?");
                        ps2.setInt(1, rs);

                        int u = ps2.executeUpdate();
                        if (u > 0) {
                            System.out.println("record delete");
                        } else {
                            System.out.println("roll not found");
                        }
                        break;
                    case 4:
                        System.out.println("roll no search");
                        int rollsearch = sc.nextInt();

                        PreparedStatement ps3 = collec.prepareStatement("select *  from  student  where rollno=?");
                        ps3.setInt(1, rollsearch);

                        ResultSet rollsearch1 = ps3.executeQuery();

                        if (rollsearch1.next()) {
                            System.out.println("data found: " + rollsearch1.getInt(1) + " | " + rollsearch1.getString(2) + " | " + rollsearch1.getDouble(3));

                        } else {
                            System.out.println("student no found");
                        }
                        break;
                    case 5:
                        System.out.println("---Exit---");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice: try again");
                }
            }
        }
        catch (SQLException e) {
            System.out.println("Database error:");
        }

        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
