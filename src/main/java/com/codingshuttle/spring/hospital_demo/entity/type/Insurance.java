package com.codingshuttle.spring.hospital_demo.entity.type;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Id;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Insurance {
     @Id
     @GeneratedValue(strategy = GenerationType.SEQUENCE)
     @Column(nullable = false, unique = true)
     private Long Id;

     @Column(nullable = false, unique = true,length = 50)
     private String policyNumber;

     @Column(nullable = false)
     private String provider;


     @Column( nullable = false)
     private LocalDate validUntil;

     @CreationTimestamp
     @Column(nullable = false, updatable = false)
     private LocalDateTime createdAt;

     @OneToOne(mappedBy = "insurance")
     @ToString.Exclude
     private Patient patient;      // inverse side so that hibernate does not create a column of this field
}
