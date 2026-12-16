package com.university.jdbc.dao;

import com.university.jdbc.config.DatabaseConnection;
import com.university.jdbc.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcStudentDao implements StudentDao {
    @Override
    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, last_name, first_name, middle_name, birth_date, record_book_number "
                + "FROM students ORDER BY id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            return mapStudents(resultSet);
        }
    }

    @Override
    public List<Student> findByBirthMonth(int month) throws SQLException {
        String sql = "SELECT id, last_name, first_name, middle_name, birth_date, record_book_number "
                + "FROM students WHERE MONTH(birth_date) = ? ORDER BY DAY(birth_date), last_name";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, month);
            try (ResultSet resultSet = statement.executeQuery()) {
                return mapStudents(resultSet);
            }
        }
    }

    private List<Student> mapStudents(ResultSet resultSet) throws SQLException {
        List<Student> students = new ArrayList<>();
        while (resultSet.next()) {
            students.add(new Student(
                    resultSet.getInt("id"),
                    resultSet.getString("last_name"),
                    resultSet.getString("first_name"),
                    resultSet.getString("middle_name"),
                    resultSet.getDate("birth_date").toLocalDate(),
                    resultSet.getString("record_book_number")
            ));
        }
        return students;
    }
}
