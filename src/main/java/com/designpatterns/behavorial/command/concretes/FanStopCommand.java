package com.designpatterns.behavorial.command.concretes;

import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.receivers.Fan;

public class FanStopCommand implements ICommand {
    private Fan fan;

    public FanStopCommand(Fan fan) {
        this.fan = fan;
    }

    @Override
    public void execute() {
        fan.stop();
    }

    @Override
    public void undo() {
        fan.start();
    }
}