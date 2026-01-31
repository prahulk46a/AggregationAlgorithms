package com.example.demo.service;

import java.util.List;
import com.example.demo.dto.DownSamplingRequest;
import com.example.demo.entities.SensorData;

public interface DownsamplingStrategy {
    List<SensorData> downsample(
            List<SensorData> data,
            DownSamplingRequest request
    );

    String getType();
}