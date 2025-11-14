package com.example.TruongFpt.Repository;


import com.example.TruongFpt.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Spring Data JPA đã cung cấp sẵn các hàm như findAll(), save(e), findById(id)...
}