package bookshop.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySQL {

    private static Connection connection;
    // Connection settings come from environment variables so no credentials live in source code.
    private static final String USERNAME = envOrDefault("BOOKSHOP_DB_USER", "root");
    private static final String PASSWORD = envOrDefault("BOOKSHOP_DB_PASSWORD", "");
    private static final String DATABASE = envOrDefault("BOOKSHOP_DB_NAME", "bookshop");

    private static String envOrDefault(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isEmpty()) ? fallback : value;
    }

    private static Statement createConnection() throws Exception {
        if (connection == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + DATABASE, USERNAME, PASSWORD);
        }
        return connection.createStatement();
    }

    public static void iud(String query) {
        try {
            createConnection().executeUpdate(query);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ResultSet search(String query) throws Exception {

        return createConnection().executeQuery(query);
    }
    
    public static Connection getConnection(){
        if(connection == null){
            
        }
        return connection;
    }
}
