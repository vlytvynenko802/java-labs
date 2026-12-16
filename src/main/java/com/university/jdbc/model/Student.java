package com.university.jdbc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Student {
    private final int id;
    private final String lastName;
    private final String firstName;
    private final String middleName;
    private final LocalDate birthDate;
    private final String recordBookNumber;

    public Student(int id, String lastName, String firstName, String middleName,
                   LocalDate birthDate, String recordBookNumber) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.recordBookNumber = recordBookNumber;
    }

    public int getId() { return id; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getRecordBookNumber() { return recordBookNumber; }

    @Override
    public String toString() {
        return String.format("%-3d %-16s %-14s %-16s %-12s %-14s",
                id, lastName, firstName, middleName, birthDate, recordBookNumber);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Student student)) return false;
        return id == student.id
                && Objects.equals(lastName, student.lastName)
                && Objects.equals(firstName, student.firstName)
                && Objects.equals(middleName, student.middleName)
                && Objects.equals(birthDate, student.birthDate)
                && Objects.equals(recordBookNumber, student.recordBookNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastName, firstName, middleName, birthDate, recordBookNumber);
    }
}
