package main;

import dao.EmployeeDAO;
import dao.TaskDAO;
import model.Employee;
import model.Task;
import thread.TaskMonitor;

public class MainApp {

    public static void main(String[] args) {

        EmployeeDAO empDao = new EmployeeDAO();
        TaskDAO taskDao = new TaskDAO();

        Employee emp = new Employee("Kruthik", "kruthiknnn9@gmail.com", "Developer");
        empDao.addEmployee(emp);

        Task task = new Task("Build Java Project", "NEW", 1);
        taskDao.addTask(task);

        TaskMonitor monitor = new TaskMonitor();
        monitor.start();
    }
}
