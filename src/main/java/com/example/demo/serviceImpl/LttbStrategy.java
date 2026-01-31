package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DownSamplingRequest;
import com.example.demo.entities.SensorData;
import com.example.demo.service.DownsamplingStrategy;

@Service
public class LttbStrategy implements DownsamplingStrategy {

    @Override
    public List<SensorData> downsample(
            List<SensorData> data,
            DownSamplingRequest request) {

        int threshold = request.getMaxPoints();
        if (threshold >= data.size() || threshold <= 2) return data;

        List<SensorData> sampled = new ArrayList<>();
        double bucketSize = (double) (data.size() - 2) / (threshold - 2);

        int a = 0;
        sampled.add(data.get(a));

        for (int i = 0; i < threshold - 2; i++) {
            int start = (int) Math.floor((i + 1) * bucketSize) + 1;
            int end = Math.min(
                    (int) Math.floor((i + 2) * bucketSize) + 1,
                    data.size() - 1
            );

            double avgX = 0, avgY = 0;
            for (int j = start; j < end; j++) {
                avgX += data.get(j).getTimestamp();
                avgY += data.get(j).getTemperature();
            }
            avgX /= (end - start);
            avgY /= (end - start);

            double maxArea = -1;
            int maxIndex = start;

            for (int j = (int) Math.floor(i * bucketSize) + 1; j < start; j++) {
                double area = Math.abs(
                        (data.get(a).getTimestamp() - avgX) *
                        (data.get(j).getTemperature() - data.get(a).getTemperature()) -
                        (data.get(a).getTimestamp() - data.get(j).getTimestamp()) *
                        (avgY - data.get(a).getTemperature())
                );

                if (area > maxArea) {
                    maxArea = area;
                    maxIndex = j;
                }
            }

            sampled.add(data.get(maxIndex));
            a = maxIndex;
        }

        sampled.add(data.get(data.size() - 1));
        return sampled;
    }

    @Override
    public String getType() {
        return "LTTB";
    }
}

