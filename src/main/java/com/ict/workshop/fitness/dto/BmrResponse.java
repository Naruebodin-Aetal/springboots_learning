package com.ict.workshop.fitness.dto;

import lombok.Data;

@Data
public class BmrResponse {
    private double bmr;
    private String message;
}