package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DownSamplingRequest;
import com.example.demo.entities.SensorData;
import com.example.demo.service.DownsamplingStrategy;

@Service
public class SwingingDoorStrategy implements DownsamplingStrategy {

    @Override
    public List<SensorData> downsample(
            List<SensorData> data,
            DownSamplingRequest request) {

        double tolerance = request.getTolerance();
        if (data.size() <= 2) return data;

        List<SensorData> result = new ArrayList<>();
        SensorData start = data.get(0);

        double maxLower = Double.NEGATIVE_INFINITY;
        double minUpper = Double.POSITIVE_INFINITY;

        result.add(start);

        for (int i = 1; i < data.size(); i++) {
            SensorData curr = data.get(i);
            long dt = curr.getTimestamp() - start.getTimestamp();
            if (dt == 0) continue;

            double upper = (curr.getTemperature() + tolerance - start.getTemperature()) / dt;
            double lower = (curr.getTemperature() - tolerance - start.getTemperature()) / dt;

            maxLower = Math.max(maxLower, lower);
            minUpper = Math.min(minUpper, upper);

            if (maxLower > minUpper) {
                SensorData prev = data.get(i - 1);
                result.add(prev);
                start = prev;
                maxLower = Double.NEGATIVE_INFINITY;
                minUpper = Double.POSITIVE_INFINITY;
                i--;
            }
        }

        result.add(data.get(data.size() - 1));
        return result;
    }

    @Override
    public String getType() {
        return "SWINGING_DOOR";
    }
}

