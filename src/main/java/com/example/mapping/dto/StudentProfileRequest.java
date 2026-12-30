
package com.example.mapping.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentProfileRequest {

    private int studentId;

    private String address;

    private String phoneNumber;

    private String qualification;

    private long AadhaarNumber;


}
