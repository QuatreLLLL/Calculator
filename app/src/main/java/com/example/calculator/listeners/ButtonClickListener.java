package com.example.calculator.listeners;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.calculator.commands.AllClearCommand;
import com.example.calculator.commands.Command;
import com.example.calculator.commands.RadianDegreeCommand;
import com.example.calculator.commands.ResultCommand;
import com.example.calculator.commands.WriteCommand;

public class ButtonClickListener {

    private final TextView textView;

    private final TextView scrollTextView;

    private final ScrollView scrollView;

    public ButtonClickListener(TextView textView, TextView scrollTextView, ScrollView scrollView) {
        this.textView = textView;
        this.scrollTextView = scrollTextView;
        this.scrollView = scrollView;
    }

    public void onButtonClick(View view) {
        Command command = null;
        Button button = (Button) view;
        if (view.getContext().getResources().getResourceEntryName(button.getId())
                .startsWith("writeButton")) {
            command = new WriteCommand(button, this.textView);
        } else if (view.getContext().getResources().getResourceEntryName(button.getId())
                .startsWith("allClearButton")) {
            command = new AllClearCommand(button, this.textView);
        } else if (view.getContext().getResources().getResourceEntryName(button.getId())
                .startsWith("resultButton")) {
            command = new ResultCommand(button, this.textView, this.scrollTextView,
                    this.scrollView);
        } else if(view.getContext().getResources().getResourceEntryName(button.getId())
                .startsWith("radianDegreeButton")) {
            command = new RadianDegreeCommand(button);
        }

        if (command != null) {
            command.execute();
        }
    }
}
