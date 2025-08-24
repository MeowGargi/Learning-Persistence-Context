package com.codingshuttle.spring.hospital_demo;

import com.codingshuttle.spring.hospital_demo.dto.BloodGroupInfo;
import com.codingshuttle.spring.hospital_demo.dto.PatientInfo;
import com.codingshuttle.spring.hospital_demo.dto.PatientInfoClass;
import com.codingshuttle.spring.hospital_demo.entity.type.Patient;
import com.codingshuttle.spring.hospital_demo.repository.PatientRepository;
import com.codingshuttle.spring.hospital_demo.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientService patientService;
    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatient(){
//      List<PatientInfoClass> patientList = patientRepository.;
//
//      for( var p : patientList){
//          System.out.println(p);
//      }

//        int rowsAffected = patientRepository.updatePatientNameWithId("Abhishek Anand", 1L);
//        System.out.println(rowsAffected);

        patientService.testPatientTransactions();
    }
}
