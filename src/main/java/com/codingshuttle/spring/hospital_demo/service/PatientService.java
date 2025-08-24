package com.codingshuttle.spring.hospital_demo.service;

import com.codingshuttle.spring.hospital_demo.entity.type.Patient;
import com.codingshuttle.spring.hospital_demo.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public void  testPatientTransactions(){
        Patient p1 = patientRepository.findById(1L).orElseThrow();  // this has its own persisteance context

        Patient p2 = patientRepository.findById(1L).orElseThrow(); // this has its own persisteance context

        //using @Transactional they both share the same persistance context.//

        System.out.println(p1 + " " + p2);
        System.out.println(p1 == p2);
    }
}
