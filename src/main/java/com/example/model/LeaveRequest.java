package com.example.model;

import java.time.LocalDate;

public class LeaveRequest {
    private final int id;
    private final int employeeId;
    private final String employeeName;
    private final String leaveType;
    private final LocalDate fromDate;
    private final LocalDate toDate;
    private final String reason;
    private String status;

    public LeaveRequest(int id, int employeeId, String employeeName, String leaveType,
                        LocalDate fromDate, LocalDate toDate, String reason) {
        this.id = id;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveType = leaveType;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
        this.status = "Pending";
    }

    public int getId() { return id; }
    public int getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getLeaveType() { return leaveType; }
    public LocalDate getFromDate() { return fromDate; }
    public LocalDate getToDate() { return toDate; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
