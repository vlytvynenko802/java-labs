package com.university.jdbc.view;

import com.university.jdbc.model.Student;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public int readMonth() {
        System.out.println("\nВведіть номер місяця (1-12), або 0 для виходу:");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка. Введіть ціле число від 0 до 12:");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public void showStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("Студентів, які народилися в цьому місяці, не знайдено.");
            return;
        }
        System.out.printf("%-3s %-16s %-14s %-16s %-12s %-14s%n",
                "ID", "Прізвище", "Ім'я", "По батькові", "Дата", "Залікова книжка");
        System.out.println("-------------------------------------------------------------------------------");
        students.forEach(System.out::println);
        System.out.println("Знайдено студентів: " + students.size());
    }

    public void showError(String message) {
        System.out.println("Помилка: " + message);
    }
}
