import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    String department;
    Employee(int id, String name, String department) { this.id = id; this.name = name; this.department = department; }
    public String toString() { return id + " " + name + " " + department; }
}

class EmployeeRepositoryDemo {
    private List<Employee> employees = Arrays.asList(
        new Employee(1, "Arun", "IT"),
        new Employee(2, "Priya", "HR"),
        new Employee(3, "Amit", "IT")
    );

    List<Employee> findByDepartment(String department) {
        return employees.stream().filter(e -> e.department.equals(department)).collect(Collectors.toList());
    }

    List<Employee> findByNameStartingWith(String prefix) {
        return employees.stream().filter(e -> e.name.startsWith(prefix)).collect(Collectors.toList());
    }
}

public class QueryMethodsAndMapping {
    public static void main(String[] args) {
        EmployeeRepositoryDemo repository = new EmployeeRepositoryDemo();
        System.out.println("Query method findByDepartment: " + repository.findByDepartment("IT"));
        System.out.println("O/R mapping: Employee class fields map to employee table columns");
        System.out.println("Query method findByNameStartingWith: " + repository.findByNameStartingWith("A"));
    }
}
