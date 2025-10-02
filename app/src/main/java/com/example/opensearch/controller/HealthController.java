package com.example.opensearch.controller;

import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.opensearch.cluster.HealthResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    private static final Logger logger = LoggerFactory.getLogger(HealthController.class);

    @Autowired
    private OpenSearchClient openSearchClient;

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> checkHealth() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            HealthResponse health = openSearchClient.cluster().health();
            
            response.put("status", "UP");
            response.put("opensearch", Map.of(
                "cluster_name", health.clusterName(),
                "status", health.status().toString(),
                "number_of_nodes", health.numberOfNodes(),
                "number_of_data_nodes", health.numberOfDataNodes()
            ));
            
            logger.info("OpenSearch cluster health check successful: {}", health.status());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to connect to OpenSearch: {}", e.getMessage());
            response.put("status", "DOWN");
            response.put("error", e.getMessage());
            return ResponseEntity.status(503).body(response);
        }
    }

    @GetMapping("/ping")
    public ResponseEntity<Map<String, String>> ping() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Application is running");
        return ResponseEntity.ok(response);
    }
}

