package com.designpatterns.behavorial.command.concretes;

import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.receivers.Light;

public class LightOnCommand implements ICommand {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        light.turnOff();
    }
}