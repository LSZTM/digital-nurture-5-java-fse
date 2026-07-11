package com.example;

class Department { String name; Department(String name) { this.name = name; } }
class Employee {
    private Department department;
    private String employeeName;
    Employee(Department department) { this.department = department; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
    void show() { System.out.println(employeeName + " works in " + department.name); }
}
public class InjectionDemo { public static void main(String[] args) { Employee employee = new Employee(new Department("IT")); employee.setEmployeeName("Student"); employee.show(); } }
