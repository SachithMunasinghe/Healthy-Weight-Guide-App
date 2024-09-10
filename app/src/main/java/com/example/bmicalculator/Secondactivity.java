package com.example.bmicalculator;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Secondactivity extends AppCompatActivity {
    TextView BMIview;
    TextView Resultview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_secondactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        BMIview = findViewById(R.id.BMIview);
        Resultview = findViewById(R.id.Resultview);
        Intent intent = getIntent();

        float data1 = intent.getFloatExtra("BMI",0);
        String FormatVal = String.format("BMI = %.1f kg/m2",data1);

        String data2 = intent.getStringExtra("BMIresult");
        int data3 = intent.getIntExtra("color",Color.BLACK);

        BMIview.setText(FormatVal);
        BMIview.setTextColor(Color.BLACK);

        Resultview.setText(data2);
        Resultview.setTextColor(data3);
    }
}