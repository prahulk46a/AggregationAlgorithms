package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {
	private final KafkaTemplate<String, String> kafkaTemplate;
 
	public Controller(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
 
	@PostMapping("/sensor-data")
	public ResponseEntity<String> receiveData(@RequestBody String payload) {
		kafkaTemplate.send("temperature-topic", payload);
		return ResponseEntity.ok("Data sent to Kafka");
	}
}
