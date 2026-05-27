package com.reptithcm.edu.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Line {
    private String id;
    private String carName;
    private String carNumber;
    private int availableSlot;
}
