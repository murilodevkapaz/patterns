package com.designpatterns.behavorial.command.receivers;

public class Fan {
    private String location;

    public Fan(String location) {
        this.location = location;
    }

    public void start() {
        System.out.println(location + " fan is STARTED");
    }

    public void stop() {
        System.out.println(location + " fan is STOPPED");
    }
}