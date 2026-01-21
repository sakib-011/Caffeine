package com.sakib.caffeine.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    private String id;

    private String name;
    private String department;
    private Integer batch;
    private Double cgpa;

}
