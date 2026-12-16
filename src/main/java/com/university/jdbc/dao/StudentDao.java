package com.university.jdbc.dao;

import com.university.jdbc.model.Student;
import java.sql.SQLException;
import java.util.List;

public interface StudentDao {
    List<Student> findAll() throws SQLException;
    List<Student> findByBirthMonth(int month) throws SQLException;
}
