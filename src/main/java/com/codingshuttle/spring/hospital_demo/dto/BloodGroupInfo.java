package com.codingshuttle.spring.hospital_demo.dto;

import com.codingshuttle.spring.hospital_demo.entity.type.BloodGroup;
import lombok.Data;

@Data
public class BloodGroupInfo {
    private final BloodGroup bloodgroup;
    private final long count;
}
