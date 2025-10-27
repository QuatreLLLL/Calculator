package com.example.calculator.commands;

import android.widget.Button;

import com.example.calculator.MainActivity;

public class RadianDegreeCommand extends Command {

    public RadianDegreeCommand(Button button) {
        super(button);
    }

    @Override
    public void execute() {
        MainActivity.isInRadian = !MainActivity.isInRadian;
        button.setText(MainActivity.isInRadian ? "Rad" : "Deg");
    }
}
