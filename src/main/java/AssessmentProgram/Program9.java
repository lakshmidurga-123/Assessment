package AssessmentProgram;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Program9 {

        public static void main(String[] args) {


            String url = "jdbc:mysql://localhost:3306/lakshmi";
            String user = "root";
            String password = "root";

            try {

                Connection con = DriverManager.getConnection(url, user, password);
                System.out.println("Connected to the database!");


                Statement stmt = con.createStatement();


                ResultSet rs = stmt.executeQuery("SELECT * FROM students");


                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int age = rs.getInt("age");
                    String grade = rs.getString("grade");

                    System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age + ", Grade: " + grade);
                }


                rs.close();
                stmt.close();
                con.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


