package model;

public class Task {
    private int taskId;
    private String title;
    private String status;
    private int empId;

    public Task(String title, String status, int empId) {
        this.title = title;
        this.status = status;
        this.empId = empId;
    }

    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public int getEmpId() { return empId; }
}