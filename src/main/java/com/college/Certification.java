package com.college;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 501;
    private String name = "Spring Professional Certification";
    private String dateOfCompletion = "20-02-2026";

    public String getDetails() {
        return id + " | " + name + " | " + dateOfCompletion;
    }
}