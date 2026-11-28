package lab3.model;

import java.util.List;

public record Department(String name, Human head, List<Group> groups) {
}