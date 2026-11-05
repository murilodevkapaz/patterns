package com.designpatterns.behavorial.command.concretes;

import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.receivers.Fan;

public class FanStartCommand implements ICommand {
    private Fan fan;

    public FanStartCommand(Fan fan) {
        this.fan = fan;
    }

    @Override
    public void execute() {
        fan.start();
    }

    @Override
    public void undo() {
        fan.stop();
    }
}