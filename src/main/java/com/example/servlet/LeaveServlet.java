package com.example.servlet;

import com.example.model.LeaveRequest;
import com.example.util.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/leave")
public class LeaveServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int employeeId = Integer.parseInt(request.getParameter("employeeId"));
            String type = request.getParameter("leaveType");
            LocalDate from = LocalDate.parse(request.getParameter("fromDate"));
            LocalDate to = LocalDate.parse(request.getParameter("toDate"));
            String reason = request.getParameter("reason");

            if (type == null || type.isBlank() || reason == null || reason.isBlank()
                    || to.isBefore(from)) {
                response.sendRedirect(request.getContextPath() + "/dashboard?error=leave");
                return;
            }
            LeaveRequest leave = DataStore.addLeave(employeeId, type, from, to, reason.trim());
            response.sendRedirect(request.getContextPath() + "/dashboard?submitted=" + leave.getId());
        } catch (RuntimeException ex) {
            response.sendRedirect(request.getContextPath() + "/dashboard?error=leave");
        }
    }
}
