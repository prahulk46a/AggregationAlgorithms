package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DownSamplingRequest{
    private Integer factor;     // decimate
    private Integer maxPoints;  // lttb / minmax
    private Double tolerance;   // swinging door
}
