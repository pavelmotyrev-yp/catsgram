package ru.yandex.practicum.catsgram.repository;

import org.postgresql.ds.PGConnectionPoolDataSource;

import javax.sql.PooledConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Mainrepository {
    private PooledConnection pooledConnection;

    private final String createTableQuery = "CREATE TABLE users (id INT PRIMARY KEY NOT NULL, " +
            "name TEXT NOT NULL, " +
            "age INT NOT NULL, " +
            "city TEXT NOT NULL);";
    private final String insertQuery = "INSERT INTO users (id, name, age, city) " +
            "VALUES (1, 'Simpa', 8, 'Ufa')";

    public Mainrepository() {
        pooledConnection = null;
        try {
            String url = "jdbc:postgresql://localhost:5432/catsgram";
            String user = "dbuser";
            String password = "12345";
            PGConnectionPoolDataSource dataSource = new PGConnectionPoolDataSource();
            dataSource.setURL(url);
            dataSource.setUser(user);
            dataSource.setPassword(password);
            pooledConnection = dataSource.getPooledConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void createTable() {
        try (PreparedStatement preparedStatement = pooledConnection.getConnection().prepareStatement(createTableQuery)) {
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertData() {
        try (PreparedStatement preparedStatement = pooledConnection.getConnection().prepareStatement(insertQuery)) {
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void showData() {
        String sql = "SELECT * FROM films WHERE kind = ? AND len_min = ?";
        try (PreparedStatement preparedStatement = pooledConnection.getConnection().prepareStatement(sql)) {
            preparedStatement.setString(1, "Sci-Fi");
            preparedStatement.setInt(2, 110);

            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("title"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
