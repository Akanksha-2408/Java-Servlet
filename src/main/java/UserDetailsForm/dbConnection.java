package UserDetailsForm;

import java.sql.*;

public class dbConnection {
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load the JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish the connection
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/user",
                "root",
                "root"
        );
    }
}
