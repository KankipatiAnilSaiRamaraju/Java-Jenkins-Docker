
package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

    private static final List<String[]> employees = new ArrayList<>();

    @Override
    public void init() throws ServletException {
        employees.add(new String[]{"101", "Anil", "Developer"});
        employees.add(new String[]{"102", "Ravi", "Tester"});
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Employee Management</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f4f4f4;padding:30px}");
        out.println("table{border-collapse:collapse;width:70%;background:white}");
        out.println("th,td{border:1px solid #ddd;padding:12px;text-align:left}");
        out.println("th{background:#1976d2;color:white}");
        out.println("</style></head><body>");

        out.println("<h1>Employee Management Application</h1>");

        out.println("<h2>Add Employee</h2>");
        out.println("<form method='post' action='employees'>");
        out.println("ID: <input name='id' required><br><br>");
        out.println("Name: <input name='name' required><br><br>");
        out.println("Role: <input name='role' required><br><br>");
        out.println("<button type='submit'>Add Employee</button>");
        out.println("</form>");

        out.println("<h2>Employee List</h2>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Name</th><th>Role</th></tr>");

        synchronized (employees) {
            for (String[] employee : employees) {
                out.println("<tr>");
                out.println("<td>" + escape(employee[0]) + "</td>");
                out.println("<td>" + escape(employee[1]) + "</td>");
                out.println("<td>" + escape(employee[2]) + "</td>");
                out.println("</tr>");
            }
        }

        out.println("</table>");
        out.println("<p>Running on Apache Tomcat</p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String role = request.getParameter("role");

        if (id == null || name == null || role == null ||
                id.isBlank() || name.isBlank() || role.isBlank()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "All employee fields are required"
            );
            return;
        }

        synchronized (employees) {
            employees.add(new String[]{
                id.trim(), name.trim(), role.trim()
            });
        }

        response.sendRedirect(
            response.encodeRedirectURL(
                request.getContextPath() + "/employees"
            )
        );
    }

    private String escape(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
