package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DownSamplingRequest;
import com.example.demo.entities.SensorData;
import com.example.demo.service.DownsamplingStrategy;

@Service
public class DecimationStrategy implements DownsamplingStrategy {

    @Override
    public List<SensorData> downsample(
            List<SensorData> data,
            DownSamplingRequest request) {

        int factor = request.getFactor();
        List<SensorData> result = new ArrayList<>();

        for (int i = 0; i < data.size(); i += factor) {
            result.add(data.get(i));
        }

        if (!result.get(result.size() - 1).equals(data.get(data.size() - 1))) {
            result.add(data.get(data.size() - 1));
        }
        return result;
    }

    @Override
    public String getType() {
        return "DECIMATE";
    }
}

