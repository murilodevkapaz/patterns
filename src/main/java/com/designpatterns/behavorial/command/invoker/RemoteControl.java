package com.designpatterns.behavorial.command.invoker;

import java.util.Stack;

import com.designpatterns.behavorial.command.ICommand;
import com.designpatterns.behavorial.command.concretes.NoCommand;

public class RemoteControl {
    private ICommand[] onButtons;
    private ICommand[] offButtons;
    private Stack<ICommand> commandHistory; // for undo support

    public RemoteControl(int slots) {
        onButtons  = new ICommand[slots];
        offButtons = new ICommand[slots];
        commandHistory = new Stack<>();

        // Initialize all slots with NoCommand
        for (int i = 0; i < slots; i++) {
            onButtons[i]  = new NoCommand();
            offButtons[i] = new NoCommand();
        }
    }

    public void setCommand(int slot, ICommand onCommand, ICommand offCommand) {
        onButtons[slot]  = onCommand;
        offButtons[slot] = offCommand;
    }

    public void pressOnButton(int slot) {
        System.out.println("[ON Button " + slot + " pressed]");
        onButtons[slot].execute();
        commandHistory.push(onButtons[slot]);
    }

    public void pressOffButton(int slot) {
        System.out.println("[OFF Button " + slot + " pressed]");
        offButtons[slot].execute();
        commandHistory.push(offButtons[slot]);
    }

    public void pressUndoButton() {
        if (!commandHistory.isEmpty()) {
            System.out.println("[UNDO Button pressed]");
            ICommand lastCommand = commandHistory.pop();
            lastCommand.undo();
        } else {
            System.out.println("Nothing to undo.");
        }
    }
}