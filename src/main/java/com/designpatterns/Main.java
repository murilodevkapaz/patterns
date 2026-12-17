package com.designpatterns;

import com.designpatterns.behavorial.command.Command;
import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.concretes.FanStartCommand;
import com.designpatterns.behavorial.command.concretes.FanStopCommand;
import com.designpatterns.behavorial.command.concretes.LightOffCommand;
import com.designpatterns.behavorial.command.concretes.LightOnCommand;
import com.designpatterns.behavorial.command.invoker.RemoteControl;
import com.designpatterns.behavorial.command.receivers.Fan;
import com.designpatterns.behavorial.command.receivers.Light;
import com.designpatterns.creational.abstractfactory.AbstractFactory;
import com.designpatterns.creational.factorymethod.AbstractMethod;

public class Main {

    public static void main(String[] args) {
        // AbstractMethod.main(args);
        // Command.main(args);
        AbstractFactory.main(args);
    }

}