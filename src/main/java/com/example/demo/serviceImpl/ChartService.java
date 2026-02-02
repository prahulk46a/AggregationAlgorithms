package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DownSamplingRequest;
import com.example.demo.entities.SensorData;
import com.example.demo.repository.SensorReadingRepository;

@Service
public class ChartService {

    private final SensorReadingRepository repo;
    private final DownsamplingStrategyFactory factory;

    public ChartService(
    		SensorReadingRepository repo,
            DownsamplingStrategyFactory factory) {
        this.repo = repo;
        this.factory = factory;
    }

    public List<SensorData> getChartData(String range) {
        long now = System.currentTimeMillis();

        DownSamplingRequest req = new DownSamplingRequest();
        String strategy;

        long start;

        switch (range) {
            case "1h" -> {
                start = now - 3600000;
                req.setFactor(5);
                strategy = "DECIMATE";
            }
            case "1d" -> {
                start = now - 86400000;
                req.setTolerance(0.5);
                strategy = "SWINGING_DOOR";
            }
            case "1w" -> {
                start = now - 604800000;
                req.setMaxPoints(300);
                strategy = "LTTB";
            }
            default -> throw new IllegalArgumentException("Invalid range");
        }

        List<SensorData> raw =
                repo.findByTimeRange(start, now);
        System.out.println("Raw data points: " + raw.size());

        return factory.get(strategy).downsample(raw, req);
    }

    public List<SensorData> getRawData(String range) {
        long now = System.currentTimeMillis();
        long start = switch (range) {
            case "1h" -> now - 3600000;
            case "1d" -> now - 86400000;
            case "1w" -> now - 604800000;
            default -> throw new IllegalArgumentException("Invalid range");
        };
        System.out.println("Raw data points: " + repo.findByTimeRange(start, now).size());
        System.out.println("Raw data start Time " + start + " now " + now);
        return repo.findByTimeRange(start, now);
        
    }
}

