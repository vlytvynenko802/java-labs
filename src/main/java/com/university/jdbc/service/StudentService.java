package com.university.jdbc.service;

import com.university.jdbc.dao.StudentDao;
import com.university.jdbc.model.Student;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDao.findAll();
    }

    public List<Student> getStudentsByMonth(int month) throws SQLException {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Місяць має бути числом від 1 до 12.");
        }
        return studentDao.findByBirthMonth(month);
    }
}
