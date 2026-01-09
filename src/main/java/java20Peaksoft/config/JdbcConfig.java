package java20Peaksoft.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcConfig {
    private final static String url = "jdbc:postgresql://localhost:5432/postgres";
    private final static String user = "postgres";
    private final static String password = "1234";

    public static Connection getConnection() {

        Connection conn= null;
        try {
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database successfully");



        }catch ( Exception e)
            {
            System.out.println(e.getMessage());
            }
        return conn;
    }

}
