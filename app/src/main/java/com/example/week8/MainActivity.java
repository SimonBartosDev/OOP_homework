package com.example.week8;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText number1;
    private EditText number2;
    private TextView textOutput;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        number1 = findViewById(R.id.inputNumber1);
        number2 = findViewById(R.id.inputNumber2);
        textOutput = findViewById(R.id.textOutput);
    }
    public void Add(View view){
        int num1 = Integer.parseInt(number1.getText().toString());
        int num2 = Integer.parseInt(number2.getText().toString());
        int sum = num1 + num2;
        textOutput.setText(String.valueOf(sum));
    }

    public void Sub(View view){
        int num1 = Integer.parseInt(number1.getText().toString());
        int num2 = Integer.parseInt(number2.getText().toString());
        int result = num1 - num2;
        textOutput.setText(String.valueOf(result));
    }

    public void Mul(View view){
        int num1 = Integer.parseInt(number1.getText().toString());
        int num2 = Integer.parseInt(number2.getText().toString());
        int result = num1 * num2;
        textOutput.setText(String.valueOf(result));
    }

    public void Div(View view){
        int num1 = Integer.parseInt(number1.getText().toString());
        int num2 = Integer.parseInt(number2.getText().toString());
        if (num2 != 0) {
            float result = (float) num1 / num2;
            textOutput.setText(String.valueOf(result));
        } else {
            textOutput.setText("Cannot divide by zero");
        }
    }
}
