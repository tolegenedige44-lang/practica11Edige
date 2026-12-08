package com.example.prac7restapi.repository;

import com.example.prac7restapi.exception.DataAccessException;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class AccountRepository {

    private final DataSource dataSource;

    public AccountRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void transfer(Long fromId, Long toId, Long amount) {
        String sql = "UPDATE accounts SET balance_grams = balance_grams - ? WHERE id = ?";

        try (Connection connection = dataSource.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, amount);
                statement.setLong(2, fromId);
                statement.executeUpdate();

                statement.setLong(1, -amount);
                statement.setLong(2, toId);
                statement.executeUpdate();

                connection.commit();
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            throw new DataAccessException("Ошибка при обращении к базе данных", ex);
        }
    }

    public void simulateDatabaseError() {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT * FROM nonexistent_table")) {
            statement.executeQuery();
        } catch (SQLException ex) {
            throw new DataAccessException("Ошибка при обращении к базе данных", ex);
        }
    }
}