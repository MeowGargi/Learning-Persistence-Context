package com.codingshuttle.spring.hospital_demo;

import com.codingshuttle.spring.hospital_demo.entity.type.Appointment;
import com.codingshuttle.spring.hospital_demo.entity.type.Insurance;
import com.codingshuttle.spring.hospital_demo.repository.AppointmentRepository;
import com.codingshuttle.spring.hospital_demo.repository.InsuranceRepository;
import com.codingshuttle.spring.hospital_demo.service.AppointmentService;
import com.codingshuttle.spring.hospital_demo.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    public AppointmentService appointmentService;

    @Test
    public void testAssignInsuranceToPatient(){
        Insurance insurance = Insurance.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC_23G")
                .validUntil(LocalDate.of( 2030 , 1, 1))
                .build();
        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(updatedInsurance);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .dateAndTime(LocalDateTime.of(2025 , 11 , 1, 14,0,0))
                        .reason("Cancer")
                        .build();
        var updataedAppointment = appointmentService.createNewAppointment(appointment , 1L , 2L);
    }
}
