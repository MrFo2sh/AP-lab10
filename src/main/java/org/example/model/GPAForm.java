package org.example.model;

import jakarta.validation.constraints.Min;

public class GPAForm {
    @Min(value=1, message = "Min length is 1")
    private int points;
    
    @Min(value=1, message = "Min length is 1")
    private int hours;

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }
}
