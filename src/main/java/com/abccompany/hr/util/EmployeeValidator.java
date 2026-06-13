package com.abccompany.hr.util;

import com.abccompany.hr.model.Employee;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

public final class EmployeeValidator {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10,11}$");

    private EmployeeValidator() {
    }

    public static Map<String, String> validate(Employee employee) {
        Map<String, String> errors = new LinkedHashMap<>();

        if (isBlank(employee.getEmployeeId())) {
            errors.put("employeeId", "Employee Id is required.");
        } else if (employee.getEmployeeId().length() > 20) {
            errors.put("employeeId", "Employee Id must be 20 characters or less.");
        }

        if (isBlank(employee.getEmployeeName())) {
            errors.put("employeeName", "Employee Name is required.");
        } else if (employee.getEmployeeName().length() > 64) {
            errors.put("employeeName", "Employee Name must be 64 characters or less.");
        }

        if (employee.getBirthday() == null) {
            errors.put("birthday", "Birthday is required.");
        }

        if (isBlank(employee.getPhoneNumber())) {
            errors.put("phoneNumber", "Phone Number is required.");
        } else if (!PHONE_PATTERN.matcher(employee.getPhoneNumber()).matches()) {
            errors.put("phoneNumber", "Phone Number must contain 10 or 11 digits.");
        }

        if (isBlank(employee.getEmail())) {
            errors.put("email", "Email is required.");
        } else if (!EMAIL_PATTERN.matcher(employee.getEmail()).matches()) {
            errors.put("email", "Email format is invalid.");
        }

        return errors;
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
