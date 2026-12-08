
package com.example.prac7restapi.repository;

import com.example.prac7restapi.dto.CourseDto;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseJdbcRepository {

    private final DataSource dataSource;

    public CourseJdbcRepository(DataSource dataSource) {
        this.dataSource = dataSource;
        createTable();
    }

    private void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS courses (
                    id INTEGER PRIMARY KEY AUTO_INCREMENT,
                    title VARCHAR(255),
                    category VARCHAR(255),
                    price INTEGER
                )
                """;

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Error creating courses table", e);
        }
    }

    public List<CourseDto> findAll(String category, Integer maxPrice) {
        List<CourseDto> courses = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT * FROM courses WHERE 1=1"
        );

        if (category != null && !category.isBlank()) {
            sql.append(" AND category = ?");
        }

        if (maxPrice != null) {
            sql.append(" AND price <= ?");
        }

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql.toString())) {

            int index = 1;

            if (category != null && !category.isBlank()) {
                statement.setString(index++, category);
            }

            if (maxPrice != null) {
                statement.setInt(index, maxPrice);
            }

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                courses.add(new CourseDto(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getInt("price")
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading courses", e);
        }

        return courses;
    }

    public CourseDto save(CourseDto course) {
        String sql = """
                INSERT INTO courses (title, category, price)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, course.title());
            statement.setString(2, course.category());
            statement.setInt(3, course.price());

            statement.executeUpdate();

            ResultSet keys = statement.getGeneratedKeys();

            if (keys.next()) {
                return new CourseDto(
                        keys.getLong(1),
                        course.title(),
                        course.category(),
                        course.price()
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error saving course", e);
        }

        throw new RuntimeException("Could not create course");
    }
}
