package lk.saranga.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CrudUtil {
    public static <T> T execute(String sql,Object... array) throws SQLException, ClassNotFoundException {
        Connection connection = DBconnection.getInstance().getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        for (int i = 0; i < array.length; i++) {
            preparedStatement.setObject(i+1, array[i]);
        }
        if(sql.toLowerCase().startsWith("select")) {
            ResultSet resultSet = preparedStatement.executeQuery();
            return (T) resultSet;
        }else {
            Boolean b = preparedStatement.executeUpdate() > 0;
            return (T) b;
        }
    }
}
