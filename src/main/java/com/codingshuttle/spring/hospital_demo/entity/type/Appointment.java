package com.codingshuttle.spring.hospital_demo.entity.type;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Appointment {
    @Id
    @GeneratedValue( strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateAndTime;

    @Column(nullable = false)
    private String reason;

    @ManyToOne   // owning side...
    @JoinColumn(nullable = false)
    @ToString.Exclude
    @JsonIgnore
    private Patient patient;

    @ManyToOne
    @JoinColumn( nullable = false)
    @ToString.Exclude
    @JsonIgnore
    private Doctor doctor;
}
