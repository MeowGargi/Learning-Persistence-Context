package com.codingshuttle.spring.hospital_demo.repository;

import com.codingshuttle.spring.hospital_demo.entity.type.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository  extends JpaRepository<Insurance, Long> {
}
