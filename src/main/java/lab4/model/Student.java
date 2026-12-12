package lab4.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Student extends Human {
    @JsonCreator
    public Student(@JsonProperty("firstName") String firstName,
                   @JsonProperty("lastName") String lastName,
                   @JsonProperty("patronymic") String patronymic,
                   @JsonProperty("sex") Sex sex) {
        super(firstName, lastName, patronymic, sex);
    }
}
