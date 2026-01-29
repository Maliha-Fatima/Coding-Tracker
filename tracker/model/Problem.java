package com.maliha.tracker.model;

public class Problem {
    private String name;
    private String topic;
    private String difficulty;
    private boolean revised;

    public Problem(String name, String topic, String difficulty) {
        this.name = name;
        this.topic = topic;
        this.difficulty = difficulty;
        this.revised = false;
    }

    public String getTopic() {
        return topic;
    }

    public boolean isRevised() {
        return revised;
    }

    public void markRevised() {
        this.revised = true;
    }

    @Override
    public String toString() {
        return name + " | " + topic + " | " + difficulty + 
               " | Revised: " + revised;
    }
}

