package com.codingshuttle.spring.hospital_demo.service;

import com.codingshuttle.spring.hospital_demo.entity.type.Insurance;
import com.codingshuttle.spring.hospital_demo.entity.type.Patient;
import com.codingshuttle.spring.hospital_demo.repository.InsuranceRepository;
import com.codingshuttle.spring.hospital_demo.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient); // optional
        return insurance;
    }
    @Transactional
    public void deleteRepository(Long patientId){
        patientRepository.findById(patientId).orElseThrow();
        patientRepository.deleteById(patientId);
    }
}
