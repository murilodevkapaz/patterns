package com.designpatterns.behavorial.command.concretes;

import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.receivers.Light;

public class LightOffCommand implements ICommand {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }

    @Override
    public void undo() {
        light.turnOn();
    }
}