package model;

public class Employee {
    private int empId;
    private String name;
    private String email;
    private String role;

    public Employee(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}