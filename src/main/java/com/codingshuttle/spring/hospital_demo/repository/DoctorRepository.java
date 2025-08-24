package com.codingshuttle.spring.hospital_demo.repository;

import com.codingshuttle.spring.hospital_demo.entity.type.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
