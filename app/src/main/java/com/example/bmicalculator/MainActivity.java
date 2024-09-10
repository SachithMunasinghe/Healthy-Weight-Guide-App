package com.example.bmicalculator;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
     EditText Age;
     EditText Height;
     EditText Weight;
     Button Calculate;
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

        Age = findViewById(R.id.Age);
        Height = findViewById(R.id.Height);
        Weight = findViewById(R.id.Weight);

        Button Calculate = (Button) findViewById(R.id.calculate);
        Calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendData();
            }
        });
    }

    private void sendData() {

        String ageText = Age.getText().toString().trim();
        String heightText = Height.getText().toString().trim();
        String weightText = Weight.getText().toString().trim();

        if(ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()){
            Toast.makeText(getApplicationContext(),"Please enter all fields",Toast.LENGTH_SHORT).show();
            return;
        }
        int Age_val = Integer.parseInt(ageText);
        float Height_val = Float.parseFloat(heightText);
        float Weight_val = Float.parseFloat(weightText);

        if(Age_val == 0 | Height_val == 0 | Weight_val == 0){
            Toast.makeText(getApplicationContext(), "Invalid inputs", Toast.LENGTH_SHORT).show();
            return;
        }

        if(Age_val < 18){
            Toast.makeText(getApplicationContext(), "Age should greater than equal to 18", Toast.LENGTH_SHORT).show();
            return;
        }

        float BMI = Weight_val /((Height_val/100)*(Height_val/100));
        String BMIresult = "";
        int color = Color.BLACK;

        if(BMI > 40){
            BMIresult = "Obese Class III";
            color = Color.rgb(192,57,43);
        } else if (BMI > 35) {
            BMIresult = "Obese Class II";
            color = Color.rgb(203,67,53);
        } else if (BMI > 30) {
            BMIresult = "Obese Class I";
            color = Color.rgb(231,76,60);
        } else if (BMI > 25) {
            BMIresult = "OverWeight";
            color = Color.rgb(245,176,65);
        } else if (BMI >18.5) {
            BMIresult = "Normal";
            color = Color.rgb(46,204,113);
        } else if (BMI > 17) {
            BMIresult = "Mild Thinness";
            color = Color.rgb(245,176,65);
        } else if (BMI > 16) {
            BMIresult = "Moderate Thinness";
            color = Color.rgb(169,50,38);
        }else{
            BMIresult = "Severe Thinness";
            color = Color.rgb(192,57,43);
        }

        Intent intent = new Intent(getApplicationContext(), Secondactivity.class);
        intent.putExtra("BMI",BMI);
        intent.putExtra("BMIresult",BMIresult);
        intent.putExtra("color",color);
        startActivity(intent);
    }

    @Override
    public void onBackPressed(){
        AlertDialog.Builder alertBuilder = new AlertDialog.Builder(getApplicationContext());
        alertBuilder.setTitle("Exit");
        alertBuilder.setMessage("Do you want to exit from the app ?");
        alertBuilder.setCancelable(false);
        alertBuilder.setPositiveButton("EXIT", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                finish();
            }
        });
        alertBuilder.setNegativeButton("CANCEL", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        AlertDialog dialog = alertBuilder.create();
        dialog.show();
    }
}