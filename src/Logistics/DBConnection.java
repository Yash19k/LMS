package Logistics;
import java.sql.*;

public class DBConnection {
     static final String dbUrl = "jdbc:mysql://localhost:3306/project";
     static final String dbUser = "root";
     static final String dbPass = "";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(dbUrl, dbUser, dbPass);
    }
}

