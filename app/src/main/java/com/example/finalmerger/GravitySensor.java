package com.example.finalmerger;

import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GravitySensor extends AppCompatActivity implements SensorEventListener {
    ImageButton b28;
    SensorManager sm3;
    Sensor s3;
    MediaPlayer mp2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gravity_sensor);
        b28 = (ImageButton) findViewById(R.id.imageButton28);
        mp2 = MediaPlayer.create(this, R.raw.scream);
        sm3 = (SensorManager) getSystemService(SENSOR_SERVICE);
        s3 = sm3.getDefaultSensor(Sensor.TYPE_GRAVITY);
        sm3.registerListener(this, s3, SensorManager.SENSOR_DELAY_NORMAL);

        b28.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(GravitySensor.this, Sensors.class);
                startActivity(i);
                finish();
                mp2.pause();
            }
        });


    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.values[0] > 1)
        {
            mp2.start();

        }
        else
        {
            mp2.pause();
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}