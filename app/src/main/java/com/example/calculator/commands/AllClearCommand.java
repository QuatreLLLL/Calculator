package com.example.calculator.commands;

import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

public class AllClearCommand extends Command {

    private final TextView textView;

    public AllClearCommand(Button button, TextView textView) {
        super(button);
        this.textView = textView;
    }

    @Override
    public void execute() {
        this.textView.setText("");}
}
