package com.designpatterns.behavorial.command.concretes;

import com.designpatterns.behavorial.command.ICommand;

public class NoCommand implements ICommand {

    @Override
    public void execute() {
        System.out.println("No command assigned.");
    }

    @Override
    public void undo() {
        System.out.println("Nothing to undo.");
    }
}