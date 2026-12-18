package com.example.servlet;

import com.example.model.LeaveRequest;
import com.example.util.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            int id = Integer.parseInt(request.getParameter("leaveId"));
            LeaveRequest leave = DataStore.findLeave(id);
            if (leave != null && ("approve".equals(action) || "reject".equals(action))) {
                leave.setStatus("approve".equals(action) ? "Approved" : "Rejected");
            }
        } catch (NumberFormatException ignored) {
            // Invalid request ID: return to the dashboard.
        }
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
