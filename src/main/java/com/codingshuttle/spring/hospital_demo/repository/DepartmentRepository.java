package com.codingshuttle.spring.hospital_demo.repository;

import com.codingshuttle.spring.hospital_demo.entity.type.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long>{
}
