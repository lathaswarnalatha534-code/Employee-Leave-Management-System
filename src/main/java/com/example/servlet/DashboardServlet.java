package com.example.servlet;

import com.example.model.Employee;
import com.example.model.LeaveRequest;
import com.example.util.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private String esc(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#x27;");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        List<Employee> employees = DataStore.employees();
        List<LeaveRequest> leaves = DataStore.leaves();
        long pending = leaves.stream().filter(l -> "Pending".equals(l.getStatus())).count();

        PrintWriter out = response.getWriter();
        out.println("<!doctype html><html lang='en'><head><meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
        out.println("<title>Leave Dashboard</title><link rel='stylesheet' href='styles.css'></head><body>");
        out.println("<header><h1>Employee Leave Management</h1><a href='index.html'>Home</a></header>");
        out.println("<main><section class='stats'><div class='stat'><b>" + employees.size()
                + "</b><span>Employees</span></div><div class='stat'><b>" + leaves.size()
                + "</b><span>Leave requests</span></div><div class='stat'><b>" + pending
                + "</b><span>Pending</span></div></section>");

        out.println("<section class='panel'><h2>Apply for Leave</h2><form action='leave' method='post' class='form-grid'>");
        out.println("<label>Employee<select name='employeeId' required>");
        for (Employee e : employees) out.println("<option value='" + e.getId() + "'>"
                + esc(e.getName()) + " (ID " + e.getId() + ")</option>");
        out.println("</select></label><label>Leave type<select name='leaveType' required>"
                + "<option>Casual</option><option>Sick</option><option>Earned</option>"
                + "<option>Personal</option></select></label>");
        out.println("<label>From date<input type='date' name='fromDate' required></label>");
        out.println("<label>To date<input type='date' name='toDate' required></label>");
        out.println("<label class='wide'>Reason<textarea name='reason' required maxlength='300'></textarea></label>");
        out.println("<button class='wide' type='submit'>Submit Leave Request</button></form></section>");

        out.println("<section class='panel'><h2>Employee List</h2><div class='table-wrap'><table><tr><th>ID</th><th>Name</th><th>Email</th><th>Department</th></tr>");
        for (Employee e : employees) out.println("<tr><td>" + e.getId() + "</td><td>"
                + esc(e.getName()) + "</td><td>" + esc(e.getEmail()) + "</td><td>"
                + esc(e.getDepartment()) + "</td></tr>");
        out.println("</table></div></section>");

        out.println("<section class='panel'><h2>Leave Requests – Admin Approval</h2><div class='table-wrap'><table>");
        out.println("<tr><th>ID</th><th>Employee</th><th>Type</th><th>Dates</th><th>Reason</th><th>Status</th><th>Action</th></tr>");
        for (LeaveRequest l : leaves) {
            out.println("<tr><td>" + l.getId() + "</td><td>" + esc(l.getEmployeeName())
                    + " (#" + l.getEmployeeId() + ")</td><td>" + esc(l.getLeaveType())
                    + "</td><td>" + l.getFromDate() + " to " + l.getToDate()
                    + "</td><td>" + esc(l.getReason()) + "</td><td><span class='status'>"
                    + esc(l.getStatus()) + "</span></td><td>");
            if ("Pending".equals(l.getStatus())) {
                out.println("<form class='actions' action='admin' method='post'>"
                        + "<input type='hidden' name='leaveId' value='" + l.getId() + "'>"
                        + "<button name='action' value='approve' type='submit'>Approve</button>"
                        + "<button class='danger' name='action' value='reject' type='submit'>Reject</button></form>");
            } else out.println("—");
            out.println("</td></tr>");
        }
        out.println("</table></div></section>");
        out.println("<p class='note'>Demo application: data is stored in memory and resets when Tomcat restarts. "
                + "This sample does not include real authentication.</p></main></body></html>");
    }
}
