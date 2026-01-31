package com.example.demo.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.service.DownsamplingStrategy;

@Component
public class DownsamplingStrategyFactory {

    private final Map<String, DownsamplingStrategy> strategies;

    public DownsamplingStrategyFactory(List<DownsamplingStrategy> list) {
        this.strategies = list.stream()
                .collect(Collectors.toMap(
                        DownsamplingStrategy::getType,
                        s -> s
                ));
    }

    public DownsamplingStrategy get(String type) {
        return strategies.get(type);
    }
}

