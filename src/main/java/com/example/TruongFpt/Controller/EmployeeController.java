package com.example.TruongFpt.Controller;

import com.example.TruongFpt.Entity.Employee;
import com.example.TruongFpt.Repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // 1. getEmployees: retrieve all employees in an array (02.0 Marks)
    @GetMapping
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    // 2. addEmployee(Employee e): add a new employee record (02.0 Marks)
    @PostMapping
    public Employee addEmployee(@RequestBody Employee e) {
        // ID phải được đặt là null để DB tự tạo ID mới
        e.setId(null);
        return employeeRepository.save(e);
    }

    // 3. updateEmployee(Employee e): modify an existing employee record (02.0 Marks)
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee e) {
        // Đảm bảo nhân viên cần update tồn tại
        if (!employeeRepository.existsById(id)) {
            // Xử lý lỗi: throw new ResourceNotFoundException();
            return null;
        }
        e.setId(id); // Đảm bảo ID được giữ nguyên
        return employeeRepository.save(e);
    }
}