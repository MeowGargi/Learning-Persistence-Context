package com.codingshuttle.spring.hospital_demo.entity.type;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@ToString
@Getter
@Setter
@Builder
public class Patient {
    @Id
    @NonNull
    @GeneratedValue( strategy = GenerationType.SEQUENCE)
    private Long Id;

    private String name;

    private LocalDate birthdate;

    private String email;

    @Enumerated( value = EnumType.STRING)
    private Gender gender;

    @Column(name = "bloodgroup")
    @Enumerated( value = EnumType.STRING)
    private BloodGroup bloodGroup;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne(cascade = {CascadeType.ALL})
    @JoinColumn(name = "patient_insurance" , unique = true)
    private Insurance insurance;  // foreign key!! Owning side
}
