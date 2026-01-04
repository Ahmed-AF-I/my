package data.seniorsteps.db.repo;

import data.seniorsteps.db.common.DBConnectionManager;
import data.seniorsteps.db.entity.Sizes;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SizesRepo {
    private final DBConnectionManager connManager = new DBConnectionManager();

    public int insert(Sizes sizes) throws SQLException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ) {
            String sqlQuery = "INSERT INTO categories (name) " +
                    "VALUES ( '" + sizes.getName() + "' );";
            int noOfEffectedRows = statement.executeUpdate(sqlQuery);

            return noOfEffectedRows;
        }
    }

    public int update(Sizes sizes) throws SQLException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ){
            String sqlQuery = "UPDATE sizes SET name = '" + sizes.getName() + "' " + " WHERE id = " + sizes.getId() + " ;";
            int noOfEffectedRows = statement.executeUpdate(sqlQuery);
            return noOfEffectedRows;
        }
    }

    public int delete(Sizes sizes) throws SQLException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ){
            String sqlQuery = "DELETE FROM sizes WHERE id = " + sizes.getId() + " ;";
            int noOfEffectedRows = statement.executeUpdate(sqlQuery);
            return noOfEffectedRows;
        }
    }

    public Sizes select(int id) throws SQLException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ){
            String sqlQuery = "SELECT * FROM sizes WHERE id = " + id + " ;";
            ResultSet resultSet = statement.executeQuery(sqlQuery);
            if (resultSet.next()) {
                Sizes sizes = new Sizes();
                sizes.setId(resultSet.getInt("id"));
                sizes.setName(resultSet.getString("name"));
                return sizes;
            }
            return null;
        }
    }

    public List<Sizes> selectAll() throws SQLException, ClassNotFoundException {
        try(
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ){
            String sqlQuery = "SELECT * FROM sizes ;";
            ResultSet resultSet = statement.executeQuery(sqlQuery);
            List<Sizes> sizesList = new ArrayList<>();
            while (resultSet.next()) {
                Sizes sizes = new Sizes();
                sizes.setId(resultSet.getInt("id"));
                sizes.setName(resultSet.getString("name"));
                sizesList.add(sizes);
            }
            return sizesList;
        }
    }
}
