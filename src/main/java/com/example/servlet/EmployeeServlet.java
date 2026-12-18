package com.example.servlet;

import com.example.util.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String department = request.getParameter("department");

        if (name == null || name.isBlank() || email == null || email.isBlank()
                || department == null || department.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/index.html?error=employee");
            return;
        }
        DataStore.addEmployee(name.trim(), email.trim(), department.trim());
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
