package com.codingshuttle.spring.hospital_demo.repository;

import com.codingshuttle.spring.hospital_demo.dto.BloodGroupInfo;
import com.codingshuttle.spring.hospital_demo.dto.PatientInfo;
import com.codingshuttle.spring.hospital_demo.dto.PatientInfoClass;
import com.codingshuttle.spring.hospital_demo.entity.type.BloodGroup;
import com.codingshuttle.spring.hospital_demo.entity.type.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.*;

public interface PatientRepository extends JpaRepository<Patient , Long> {
    @Query("select p.id as id, p.name as name,p.email as email from Patient p")
    List<PatientInfo> getPatientInfo();

    @Query("select new com.codingshuttle.spring.hospital_demo.dto.PatientInfoClass( p.id, p.name) " + " from Patient p")
    List<PatientInfoClass> getPatientInfoConcrete();

    @Query("select new com.codingshuttle.spring.hospital_demo.dto.BloodGroupInfo(p.bloodGroup, count(p)) " +
            "from Patient p group by p.bloodGroup order by count(p) DESC")
    List<BloodGroupInfo> countAllBloodGroup();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name where p.id = :id")
    int updatePatientNameWithId(@Param("name") String name , @Param("id") Long id);

}
