package com.examly.springapp.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "file")
public class FileStorageProperties {

    private String location; // must be null by default

    // Default constructor
    public FileStorageProperties() {
    }

    // Getter
    public String getLocation() {
        return location;
    }

    // Setter
    public void setLocation(String location) {
        this.location = location;
    }
}
