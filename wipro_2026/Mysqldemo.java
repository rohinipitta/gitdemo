package Maven.wipro_2026;

import java.sql.Connection;
import java.sql.DriverManager;

public class Mysqldemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_id";
        String user = "root";
        String password = "Rohini@1629";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}