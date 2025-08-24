package com.codingshuttle.spring.hospital_demo.entity.type;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Doctor {
   @Id
   @GeneratedValue(strategy = GenerationType.SEQUENCE)
   private Long Id;

   @Column( nullable = false , length = 100)
   private String name;

   @Column(nullable = false , unique = true , length = 100)
   private String specialization;

   @Column(nullable = true, unique = true,length = 10)
    private long contactNo;

   @OneToMany
   private Set<Appointment> appointments = new HashSet<>();
}
