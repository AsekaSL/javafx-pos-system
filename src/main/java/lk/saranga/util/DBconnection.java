package lk.saranga.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    private static DBconnection instance;
    private static Connection connection;

    private DBconnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/point_sell");
    }

    public static DBconnection getInstance() throws SQLException, ClassNotFoundException {
        if (instance == null) {
            instance = new DBconnection();
        }
        return instance;
    }

    public static Connection getConnection() {
        return connection;
    }
}
