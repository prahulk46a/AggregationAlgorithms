package com.example.demo.serviceImpl;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.demo.entities.SensorData;
import com.example.demo.repository.SensorReadingRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ConsumeData {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final SensorReadingRepository repo;

    public ConsumeData(SensorReadingRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "temperature-topic", groupId = "sensor-group")
    public void consume(String message) {
        try {
            JsonNode json = objectMapper.readTree(message);

            double temperature = json.get("temperature").asDouble();
            long timestamp = json.get("timestamp").asLong();

            repo.save(new SensorData("ESP8266Mod-01", temperature, timestamp));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
