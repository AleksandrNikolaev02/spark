package com.senla.spark.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ValueConfig {
    @Value("${spark.dataset-dir}")
    private String path;

    public String getPath() {
        return path;
    }
}
