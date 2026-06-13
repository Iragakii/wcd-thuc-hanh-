package com.abccompany.hr.dao;

import com.abccompany.hr.model.Employee;
import com.abccompany.hr.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    public List<Employee> findAll() throws SQLException {
        String sql = "SELECT employee_id, employee_name, birthday, phone_number, email FROM employee ORDER BY employee_id";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<Employee> employees = new ArrayList<>();
            while (resultSet.next()) {
                employees.add(mapRow(resultSet));
            }
            return employees;
        }
    }

    public List<Employee> search(String keyword) throws SQLException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }

        String sql = """
                SELECT employee_id, employee_name, birthday, phone_number, email
                FROM employee
                WHERE employee_id LIKE ? OR employee_name LIKE ?
                ORDER BY employee_id
                """;
        String searchValue = "%" + keyword.trim() + "%";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, searchValue);
            statement.setString(2, searchValue);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Employee> employees = new ArrayList<>();
                while (resultSet.next()) {
                    employees.add(mapRow(resultSet));
                }
                return employees;
            }
        }
    }

    public Employee findById(String employeeId) throws SQLException {
        String sql = "SELECT employee_id, employee_name, birthday, phone_number, email FROM employee WHERE employee_id = ?";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employeeId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
                return null;
            }
        }
    }

    public void insert(Employee employee) throws SQLException {
        String sql = "INSERT INTO employee (employee_id, employee_name, birthday, phone_number, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(statement, employee);
            statement.executeUpdate();
        }
    }

    public void update(Employee employee) throws SQLException {
        String sql = "UPDATE employee SET employee_name = ?, birthday = ?, phone_number = ?, email = ? WHERE employee_id = ?";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employee.getEmployeeName());
            statement.setDate(2, Date.valueOf(employee.getBirthday()));
            statement.setString(3, employee.getPhoneNumber());
            statement.setString(4, employee.getEmail());
            statement.setString(5, employee.getEmployeeId());
            statement.executeUpdate();
        }
    }

    public void delete(String employeeId) throws SQLException {
        String sql = "DELETE FROM employee WHERE employee_id = ?";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employeeId);
            statement.executeUpdate();
        }
    }

    private void fillStatement(PreparedStatement statement, Employee employee) throws SQLException {
        statement.setString(1, employee.getEmployeeId());
        statement.setString(2, employee.getEmployeeName());
        statement.setDate(3, Date.valueOf(employee.getBirthday()));
        statement.setString(4, employee.getPhoneNumber());
        statement.setString(5, employee.getEmail());
    }

    private Employee mapRow(ResultSet resultSet) throws SQLException {
        return new Employee(
                resultSet.getString("employee_id"),
                resultSet.getString("employee_name"),
                resultSet.getDate("birthday").toLocalDate(),
                resultSet.getString("phone_number"),
                resultSet.getString("email")
        );
    }
}
