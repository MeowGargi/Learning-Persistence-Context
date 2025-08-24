package com.codingshuttle.spring.hospital_demo.repository;

import com.codingshuttle.spring.hospital_demo.entity.type.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment , Long> {
}
