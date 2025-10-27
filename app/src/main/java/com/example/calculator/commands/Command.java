package com.example.calculator.commands;

import android.widget.Button;

public abstract class Command {

    protected final Button button;

    public Command(Button button) {
        this.button = button;
    }

    public abstract void execute();
}
