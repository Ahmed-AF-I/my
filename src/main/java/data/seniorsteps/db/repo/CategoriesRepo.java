package data.seniorsteps.db.repo;

import data.seniorsteps.db.common.DBConnectionManager;
import data.seniorsteps.db.entity.Category;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriesRepo {
    private final DBConnectionManager connManager = new DBConnectionManager();

    public int insert(Category category) throws SQLException, ClassNotFoundException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ) {
            String sqlQuery = "INSERT INTO categories ( name, description ) " +
                    "VALUES ( '" + category.getName() + "', '" + category.getDescription() + "' );";
            int noOfEffectedRows = statement.executeUpdate(sqlQuery);

            return noOfEffectedRows;
        }
    }

    public int update(Category category) throws SQLException, ClassNotFoundException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ) {
            String sqlQuery = "UPDATE categories SET name = ?, description = ? WHERE id = ?;";
            PreparedStatement prStmt = connection.prepareStatement(sqlQuery);
            prStmt.setString(1, category.getName());
            prStmt.setString(2, category.getDescription());
            prStmt.setInt(3, category.getId());
            int noOfEffectedRows = prStmt.executeUpdate();
            prStmt.close();

            return noOfEffectedRows;
        }
    }

    public int delete(Integer id) throws SQLException, ClassNotFoundException {
        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement()
        ) {
            String sqlQuery = "DELETE FROM categories" +
                    " WHERE id = " + id + " ;";
            int noOfEffectedRows = statement.executeUpdate(sqlQuery);

            return noOfEffectedRows;
        }
    }

    public Category select(int id) throws SQLException, ClassNotFoundException {
        String sqlQuery = "SELECT * FROM categories WHERE id = " + id + " ;";

        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sqlQuery);
        ) {
            Category category = new Category();
            if (result.next()) {
                category.setId(result.getInt("id"));
                category.setName(result.getString("name"));
                category.setDescription(result.getString("description"));
                return category;
            }
            return null;
        }
    }

    public List<Category> selectAll() throws SQLException, ClassNotFoundException {
        String sqlQuery = "SELECT * FROM categories";
        List<Category> allCategories = new ArrayList<>();

        try (
                Connection connection = connManager.connect();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sqlQuery);
        ) {
            while (result.next()) {
                Category currentCategory = new Category();
                currentCategory.setId(result.getInt("id"));
                currentCategory.setName(result.getString("name"));
                currentCategory.setDescription(result.getString("description"));
                allCategories.add(currentCategory);
            }
            return allCategories;
        }
    }

    public int insertUsingPreparedStatement (Category category) throws SQLException, ClassNotFoundException {
        try (
                Connection connection = connManager.connect();
//                Statement statement = connection.createStatement()
        ) {
            String sqlQuery = "INSERT INTO categories ( name, description ) " +
                    "VALUES ( ?, ?);";
            PreparedStatement prStmt = connection.prepareStatement(sqlQuery);

            prStmt.setString(0, category.getName());
            prStmt.setString(1, category.getDescription());
            int noOfEffectedRows = prStmt.executeUpdate();

            return noOfEffectedRows;
        }
    }


}
