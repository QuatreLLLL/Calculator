package com.example.calculator.commands;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.calculator.Evaluator;

public class ResultCommand extends Command {

    private final TextView textView;

    private final TextView scrollTextView;

    private final ScrollView scrollView;

    public ResultCommand(Button button, TextView textView, TextView scrollTextView, ScrollView scrollView) {
        super(button);
        this.textView = textView;
        this.scrollTextView = scrollTextView;
        this.scrollView = scrollView;
    }

    @Override
    public void execute() {
        this.scrollTextView.append("\n" + this.textView.getText() + " = "
                + Evaluator.evaluate(""));
        this.scrollView.post(() -> this.scrollView.fullScroll(View.FOCUS_DOWN));
        this.textView.setText("");
    }
}
