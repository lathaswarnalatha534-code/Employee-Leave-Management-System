package com.example.util;

import com.example.model.Employee;
import com.example.model.LeaveRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class DataStore {
    private static final List<Employee> EMPLOYEES = new ArrayList<>();
    private static final List<LeaveRequest> LEAVES = new ArrayList<>();
    private static final AtomicInteger EMPLOYEE_ID = new AtomicInteger(1);
    private static final AtomicInteger LEAVE_ID = new AtomicInteger(1);

    static {
        addEmployee("Asha Kumar", "asha@example.com", "HR");
        addEmployee("Rahul Varma", "rahul@example.com", "IT");
        addEmployee("Priya Reddy", "priya@example.com", "Finance");
    }

    private DataStore() {}

    public static synchronized Employee addEmployee(String name, String email, String department) {
        Employee employee = new Employee(EMPLOYEE_ID.getAndIncrement(), name, email, department);
        EMPLOYEES.add(employee);
        return employee;
    }

    public static synchronized LeaveRequest addLeave(int employeeId, String leaveType,
            java.time.LocalDate from, java.time.LocalDate to, String reason) {
        Employee employee = findEmployee(employeeId);
        if (employee == null) throw new IllegalArgumentException("Employee not found.");
        LeaveRequest request = new LeaveRequest(LEAVE_ID.getAndIncrement(), employeeId,
                employee.getName(), leaveType, from, to, reason);
        LEAVES.add(request);
        return request;
    }

    public static synchronized Employee findEmployee(int id) {
        return EMPLOYEES.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }

    public static synchronized LeaveRequest findLeave(int id) {
        return LEAVES.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    public static synchronized List<Employee> employees() {
        return Collections.unmodifiableList(new ArrayList<>(EMPLOYEES));
    }

    public static synchronized List<LeaveRequest> leaves() {
        return Collections.unmodifiableList(new ArrayList<>(LEAVES));
    }
}
