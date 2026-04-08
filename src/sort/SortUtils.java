package sort;

import model.Employee;
import java.util.Comparator;

public class SortUtils {

    public static Comparator<Employee> byId() {
        return Comparator.comparing(Employee::getId);
    }

    public static Comparator<Employee> byName() {
        return Comparator.comparing(Employee::getName);
    }

    public static Comparator<Employee> bySalary() {
        return Comparator.comparingDouble(Employee::getSalary);
    }
}