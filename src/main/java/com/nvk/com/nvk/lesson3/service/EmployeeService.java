package com.nvk.com.nvk.lesson3.service;

import com.nvk.com.nvk.lesson3.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeService {
    private List<Employee> list = new ArrayList<>();

    public EmployeeService() {
        list.addAll(Arrays.asList(
                new Employee(1L, "Nguyễn Văn A", "Nam", 25, 800.0),
                new Employee(2L, "Trần Thị B", "Nữ", 23, 900.0),
                new Employee(3L, "Lê Văn C", "Nam", 28, 1000.0),
                new Employee(4L, "Phạm Thị D", "Nữ", 30, 1200.0),
                new Employee(5L, "Hoàng Văn E", "Nam", 26, 950.0)
        ));
    }

    // Lấy toàn bộ danh sách
    public List<Employee> getAll() {
        return list;
    }

    // Lấy nhân viên theo ID
    public Employee getById(Long id) {
        return list.stream()
                .filter(x -> x.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Thêm nhân viên
    public Employee add(Employee employee) {
        list.add(employee);
        return employee;
    }

    // Cập nhật nhân viên
    public Employee update(Long id, Employee employee) {
        Employee old = getById(id);
        if (old == null) return null;
        old.setFullName(employee.getFullName());
        old.setGender(employee.getGender());
        old.setAge(employee.getAge());
        old.setSalary(employee.getSalary());
        return old;
    }

    // Xóa nhân viên
    public boolean delete(Long id) {
        Employee employee = getById(id);
        return list.remove(employee);
    }
}

