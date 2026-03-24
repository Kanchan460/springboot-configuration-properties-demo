package com.example.configdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.configdemo.config.AppProperties;

@RestController
public class AppController {

    private final AppProperties appProperties;

    public AppController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/config")
    public String getConfig() {

        return "Name: " + appProperties.getName()
                + ", Version: " + appProperties.getVersion()
                + ", Timeout: " + appProperties.getTimeout()
                + ", Owner: " + appProperties.getOwner()
                + ", Region: " + appProperties.getRegion();
    }
}