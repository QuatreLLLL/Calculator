package com.example.calculator.commands;

import android.widget.Button;
import android.widget.TextView;

public class WriteCommand extends Command {

    private final TextView textView;

    public WriteCommand(Button button, TextView textView) {
        super(button);
        this.textView = textView;
    }

    @Override
    public void execute() {
        this.textView.setText(this.textView.getText().toString()
                + this.button.getText().toString());
    }
}
