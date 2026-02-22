package com.example.finalmerger;

import android.content.Intent;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Accelerometer extends AppCompatActivity implements SensorEventListener {

    ImageButton b27;
    TextView t8;
    SensorManager sm2;
    Sensor s2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_accelerometer);

        t8 = (TextView) findViewById(R.id.textView8);
        b27 = (ImageButton) findViewById(R.id.imageButton27);
        b27.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Accelerometer.this, Sensors.class);
                startActivity(i);
                finish();
            }
        });

        sm2 = (SensorManager) getSystemService(SENSOR_SERVICE);
        s2 = sm2.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        sm2.registerListener(this, s2, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];
        int x1 = (int)x;
        int y1 = (int)y;
        int z1 = (int)z;
        if (x1 != 0)
        {
            t8.setBackgroundColor(Color.WHITE);
        }
        else
        {
            t8.setBackgroundResource(0);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}