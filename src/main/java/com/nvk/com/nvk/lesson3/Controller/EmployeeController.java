package com.nvk.com.nvk.lesson3.Controller;

import com.nvk.com.nvk.lesson3.entity.Employee;
import com.nvk.com.nvk.lesson3.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Lấy toàn bộ danh sách nhân viên
    @GetMapping
    public List<Employee> getAll() {
        return employeeService.getAll();
    }

    // Lấy nhân viên theo id
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    // Thêm nhân viên mới
    @PostMapping
    public Employee add(@RequestBody Employee employee) {
        return employeeService.add(employee);
    }

    // Cập nhật nhân viên theo id
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
        return employeeService.update(id, employee);
    }

    // Xóa nhân viên theo id
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return employeeService.delete(id);
    }
}

