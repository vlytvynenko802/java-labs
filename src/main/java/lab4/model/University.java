
package lab4.model;

import java.util.List;

public record University(String name, Human head, List<Faculty> faculties) {
}
