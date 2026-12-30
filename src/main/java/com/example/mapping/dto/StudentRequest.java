
package com.example.mapping.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class StudentRequest {

    private String name;

    private int age;

    private int departmentId;

    private List<Integer> courseIds;
}
