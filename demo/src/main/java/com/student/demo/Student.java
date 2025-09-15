package com.student.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String dept;
    
    // Constructors, Getters, and Setters
    public Student() {}
    
    public Student(String name, String dept) {
        this.name = name;
        this.dept = dept;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
}

// mvn spring-boot:run -f "c:\Users\KCDC 1\Desktop\Student management\demo\pom.xml"
//mvn spring-boot:run = run to backend code