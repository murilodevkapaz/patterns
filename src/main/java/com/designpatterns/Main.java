package com.designpatterns;

import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.concretes.FanStartCommand;
import com.designpatterns.behavorial.command.concretes.FanStopCommand;
import com.designpatterns.behavorial.command.concretes.LightOffCommand;
import com.designpatterns.behavorial.command.concretes.LightOnCommand;
import com.designpatterns.behavorial.command.invoker.RemoteControl;
import com.designpatterns.behavorial.command.receivers.Fan;
import com.designpatterns.behavorial.command.receivers.Light;

public class Main {
    public static void main(String[] args) {

        // Create Receivers
        Light livingRoomLight = new Light("Living Room murilo");
        Light kitchenLight = new Light("Kitchen");
        Fan bedroomFan = new Fan("Bedroom");

        // Create Commands
        ICommand livingRoomLightOn = new LightOnCommand(livingRoomLight);
        ICommand livingRoomLightOff = new LightOffCommand(livingRoomLight);
        ICommand kitchenLightOn = new LightOnCommand(kitchenLight);
        ICommand kitchenLightOff = new LightOffCommand(kitchenLight);
        ICommand bedroomFanStart = new FanStartCommand(bedroomFan);
        ICommand bedroomFanStop = new FanStopCommand(bedroomFan);

        // Create Invoker (3 slots)
        RemoteControl remote = new RemoteControl(3);

        // Assign Commands to slots
        remote.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remote.setCommand(1, kitchenLightOn, kitchenLightOff);
        remote.setCommand(2, bedroomFanStart, bedroomFanStop);

        // Use the Remote
        remote.pressOnButton(0); // Turn on living room light
        remote.pressOnButton(1); // Turn on kitchen light
        remote.pressOnButton(2); // Start bedroom fan

        System.out.println("---");

        remote.pressOffButton(2); // Stop bedroom fan
        remote.pressUndoButton(); // Undo → Start fan again

        System.out.println("---");

        remote.pressOffButton(0); // Turn off living room light
        remote.pressUndoButton(); // Undo → Turn on living room light again
    }
}