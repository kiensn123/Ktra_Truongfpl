package com.example.TruongFpt.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data; // Nếu bạn dùng Lombok

@Entity
@Data // Tự động tạo getters, setters, toString, equals (nếu dùng Lombok)
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Nên dùng Long cho ID

    private String name;

    private Double salary;

    // Nếu không dùng Lombok, bạn phải tự viết các getters/setters/constructors
}