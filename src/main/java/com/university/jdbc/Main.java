package com.university.jdbc;

import com.university.jdbc.dao.JdbcStudentDao;
import com.university.jdbc.service.StudentService;
import com.university.jdbc.view.ConsoleView;

import java.sql.SQLException;

public class Main {
    private static final String[] MONTHS = {
            "", "січень", "лютий", "березень", "квітень", "травень", "червень",
            "липень", "серпень", "вересень", "жовтень", "листопад", "грудень"
    };

    public static void main(String[] args) {
        StudentService service = new StudentService(new JdbcStudentDao());
        ConsoleView view = new ConsoleView();

        System.out.println("Лабораторна робота №5. Пошук студентів за місяцем народження.");
        try {
            while (true) {
                int month = view.readMonth();
                if (month == 0) {
                    System.out.println("Роботу програми завершено.");
                    break;
                }
                if (month < 1 || month > 12) {
                    view.showError("Місяць має бути числом від 1 до 12.");
                    continue;
                }
                System.out.println("\nСтуденти, які народилися у місяці: " + MONTHS[month]);
                view.showStudents(service.getStudentsByMonth(month));
            }
        } catch (SQLException exception) {
            view.showError("Не вдалося виконати запит до бази даних. Перевірте налаштування "
                    + "підключення та доступність MySQL. Деталі: " + exception.getMessage());
        }
    }
}
