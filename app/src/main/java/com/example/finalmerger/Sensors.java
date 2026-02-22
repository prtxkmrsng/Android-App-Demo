package com.example.finalmerger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Sensors extends AppCompatActivity {

    ImageButton b22, b23, b24, b25;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sensors);

        b22 = (ImageButton) findViewById(R.id.imageButton22);
        b23 = (ImageButton) findViewById(R.id.imageButton23);
        b24 = (ImageButton) findViewById(R.id.imageButton24);
        b25 = (ImageButton) findViewById(R.id.imageButton25);

        b22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               Intent i = new Intent(Sensors.this, Menu.class);
               startActivity(i);
               finish();
            }
        });

        b23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Sensors.this, LightSensor.class);
                startActivity(i);
                finish();
            }
        });

        b24.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Sensors.this, Accelerometer.class);
                startActivity(i);
                finish();
            }
        });

        b25.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Sensors.this, GravitySensor.class);
                startActivity(i);
                finish();
            }
        });
    }
}