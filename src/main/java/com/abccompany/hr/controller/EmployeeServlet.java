package com.abccompany.hr.controller;

import com.abccompany.hr.dao.EmployeeDAO;
import com.abccompany.hr.model.Employee;
import com.abccompany.hr.util.EmployeeValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;

@WebServlet(name = "EmployeeServlet", urlPatterns = {"/employees"})
public class EmployeeServlet extends HttpServlet {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("new".equals(action)) {
                showForm(request, response, new Employee(), "create");
            } else if ("edit".equals(action)) {
                showEditForm(request, response);
            } else if ("delete".equals(action)) {
                employeeDAO.delete(request.getParameter("id"));
                response.sendRedirect(request.getContextPath() + "/employees");
            } else {
                listEmployees(request, response);
            }
        } catch (Exception exception) {
            throw new ServletException(exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        Employee employee = readEmployee(request);
        Map<String, String> errors = EmployeeValidator.validate(employee);

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            showForm(request, response, employee, action);
            return;
        }

        try {
            if ("update".equals(action)) {
                employeeDAO.update(employee);
            } else {
                employeeDAO.insert(employee);
            }
            response.sendRedirect(request.getContextPath() + "/employees");
        } catch (SQLIntegrityConstraintViolationException exception) {
            errors.put("employeeId", "Employee Id already exists.");
            request.setAttribute("errors", errors);
            showForm(request, response, employee, action);
        } catch (Exception exception) {
            throw new ServletException(exception);
        }
    }

    private void listEmployees(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String keyword = request.getParameter("keyword");
        request.setAttribute("employees", employeeDAO.search(keyword));
        request.setAttribute("keyword", keyword == null ? "" : keyword);
        request.getRequestDispatcher("/WEB-INF/views/employee-list.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Employee employee = employeeDAO.findById(request.getParameter("id"));
        if (employee == null) {
            response.sendRedirect(request.getContextPath() + "/employees");
            return;
        }
        showForm(request, response, employee, "update");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, Employee employee, String action)
            throws ServletException, IOException {
        request.setAttribute("employee", employee);
        request.setAttribute("formAction", action == null ? "create" : action);
        request.getRequestDispatcher("/WEB-INF/views/employee-form.jsp").forward(request, response);
    }

    private Employee readEmployee(HttpServletRequest request) {
        Employee employee = new Employee();
        employee.setEmployeeId(trim(request.getParameter("employeeId")));
        employee.setEmployeeName(trim(request.getParameter("employeeName")));
        employee.setBirthday(parseDate(request.getParameter("birthday")));
        employee.setPhoneNumber(trim(request.getParameter("phoneNumber")));
        employee.setEmail(trim(request.getParameter("email")));
        return employee;
    }

    private LocalDate parseDate(String value) {
        try {
            return value == null || value.isBlank() ? null : LocalDate.parse(value);
        } catch (DateTimeParseException exception) {
            return null;
        }
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
