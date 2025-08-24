package com.codingshuttle.spring.hospital_demo.service;

import com.codingshuttle.spring.hospital_demo.entity.type.Appointment;
import com.codingshuttle.spring.hospital_demo.entity.type.Doctor;
import com.codingshuttle.spring.hospital_demo.entity.type.Patient;
import com.codingshuttle.spring.hospital_demo.repository.AppointmentRepository;
import com.codingshuttle.spring.hospital_demo.repository.DoctorRepository;
import com.codingshuttle.spring.hospital_demo.repository.PatientRepository;
import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;


    @Transactional
    public Appointment createNewAppointment(Appointment appointment , Long patient_id , Long doctor_id){
        Patient patient = patientRepository.findById(patient_id).orElseThrow();
        Doctor doctor =  doctorRepository.findById(doctor_id).orElseThrow();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointmentRepository.save(appointment);
        return appointment;
    }
}
