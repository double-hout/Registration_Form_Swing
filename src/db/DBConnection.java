package db;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/student_info"; 
    private static final String user = "root";
    private static final String pw = "1111";
    
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user,pw);
    }
}
