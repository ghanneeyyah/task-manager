package com.example.task_manager.components;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        boolean isServiceUp = checkService();
        if (isServiceUp) {
            return Health.up().withDetail("service", "available").build();
        }else{
            return Health.up().withDetail("service", "unavailable").build();
        }
    }
    
    public boolean checkService(){
        return true;
    }
}
