package data.seniorsteps.db.common;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnectionManager {
    private static final String URL = "jdbc:mysql://localhost:3306/yourDB";
    private static final String USER = "Your User";
    private static final String PASSWORD = "Your Password";


    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);

    }
}
