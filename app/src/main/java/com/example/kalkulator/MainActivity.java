package com.example.kalkulator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = 0;
    private boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] numberIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            String text = b.getText().toString();
            if (isNewOp) {
                currentInput = "";
                isNewOp = false;
            }
            if (text.equals(".") && currentInput.contains(".")) return;
            currentInput += text;
            tvDisplay.setText(currentInput);
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberListener);
        }

        int[] opIds = {R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv};
        View.OnClickListener opListener = v -> {
            Button b = (Button) v;
            if (!currentInput.isEmpty()) {
                firstValue = Double.parseDouble(currentInput);
            }
            operator = b.getText().toString();
            isNewOp = true;
        };

        for (int id : opIds) {
            findViewById(id).setOnClickListener(opListener);
        }

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            firstValue = 0;
            isNewOp = true;
            tvDisplay.setText("0");
        });
        findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
            }
        });
    }

    private void calculate() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;
        double secondValue = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+": result = firstValue + secondValue; break;
            case "-": result = firstValue - secondValue; break;
            case "×": result = firstValue * secondValue; break;
            case "÷":
                if (secondValue == 0) {
                    tvDisplay.setText("Error");
                    isNewOp = true;
                    return;
                }
                result = firstValue / secondValue;
                break;
        }

        if (result == (long) result) {
            currentInput = String.valueOf((long) result);
        } else {
            currentInput = String.valueOf(result);
        }
        tvDisplay.setText(currentInput);
        operator = "";
        isNewOp = true;
    }
}
