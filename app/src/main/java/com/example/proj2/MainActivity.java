package com.example.proj2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    Button add, sub, multiply, division, showHistory, deleteHistory;
    TextView result;
    ArrayList<String> history = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        multiply = findViewById(R.id.multiply);
        division = findViewById(R.id.division);
        showHistory = findViewById(R.id.showHistory);
        deleteHistory = findViewById(R.id.deleteHistory);
        result = findViewById(R.id.result);

        add.setOnClickListener(v -> calculate('+'));
        sub.setOnClickListener(v -> calculate('-'));
        multiply.setOnClickListener(v -> calculate('*'));
        division.setOnClickListener(v -> calculate('/'));

        showHistory.setOnClickListener(v -> {
            if (history.isEmpty()) {
                result.setText("No History");
            } else {
                StringBuilder sb = new StringBuilder();
                for (String h : history) {
                    sb.append(h).append("\n");
                }
                result.setText(sb.toString());
            }
        });

        deleteHistory.setOnClickListener(v -> {
            history.clear();
            result.setText("History Deleted");
        });
    }

    private void calculate(char op) {
        String s1 = num1.getText().toString();
        String s2 = num2.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(s1);
        double b = Double.parseDouble(s2);
        double res = 0;

        switch (op) {
            case '+':
                res = a + b;
                break;
            case '-':
                res = a - b;
                break;
            case '*':
                res = a * b;
                break;
            case '/':
                if (b == 0) {
                    result.setText("Cannot divide by 0");
                    return;
                }
                res = a / b;
                break;
        }

        String entry = a + " " + op + " " + b + " = " + res;
        history.add(entry);
        result.setText(String.valueOf(res));
    }
}