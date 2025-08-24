package com.codingshuttle.spring.hospital_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class PatientInfoClass {
    private final Long Id;
    private final String name;

}
