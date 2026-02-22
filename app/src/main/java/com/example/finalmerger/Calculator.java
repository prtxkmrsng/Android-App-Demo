package com.example.finalmerger;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class Calculator extends AppCompatActivity {

    ImageButton b10, b11, b12, b13, b14, b15, b16, b17, b18;
    EditText e2, e3;
    TextToSpeech ts1;
    TextView t3, t4, t5;
    String s1, s2, s3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);

        e2 = (EditText) findViewById(R.id.editTextText2);
        e3 = (EditText) findViewById(R.id.editTextText3);
        t3 = (TextView) findViewById(R.id.textView3);
        t4 = (TextView) findViewById(R.id.textView4);
        t5 = (TextView) findViewById(R.id.textView5);
        b10 = (ImageButton) findViewById(R.id.imageButton10);
        b11 = (ImageButton) findViewById(R.id.imageButton11);
        b12 = (ImageButton) findViewById(R.id.imageButton12);
        b13 = (ImageButton) findViewById(R.id.imageButton13);
        b14 = (ImageButton) findViewById(R.id.imageButton14);
        b15 = (ImageButton) findViewById(R.id.imageButton15);
        b16 = (ImageButton) findViewById(R.id.imageButton16);
        b17 = (ImageButton) findViewById(R.id.imageButton17);
        b18 = (ImageButton) findViewById(R.id.imageButton18);

        ts1 = new TextToSpeech(this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                ts1.setLanguage(Locale.ENGLISH);
                ts1.setSpeechRate(0.9f);
            }
        });

        b10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Calculator.this, Menu.class);
                startActivity(i);
                finish();
            }
        });

        b11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                t5.setText("INT");

                b13.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Integer i1 = Integer.parseInt(s1);
                        Integer i2 = Integer.parseInt(s2);
                        Integer i3 = i1 + i2;
                        s3 = Integer.toString(i3);
                        t4.setText("+");
                    }
                });

                b14.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Integer i1 = Integer.parseInt(s1);
                        Integer i2 = Integer.parseInt(s2);
                        Integer i3 = i1 - i2;
                        s3 = Integer.toString(i3);
                        t4.setText("-");
                    }
                });
                b15.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Integer i1 = Integer.parseInt(s1);
                        Integer i2 = Integer.parseInt(s2);
                        Integer i3 = i1 * i2;
                        s3 = Integer.toString(i3);
                        t4.setText("*");
                    }
                });
                b16.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Integer i1 = Integer.parseInt(s1);
                        Integer i2 = Integer.parseInt(s2);
                        Integer i3 = i1 / i2;
                        s3 = Integer.toString(i3);
                        t4.setText("/");
                    }
                });

                b17.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        t3.setText(s3);
                    }
                });

                b18.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        ts1.speak(s3, TextToSpeech.QUEUE_FLUSH, null);
                    }
                });
            }
        });

        b12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                t5.setText("FLOAT");

                b13.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Float f1 = Float.parseFloat(s1);
                        Float f2 = Float.parseFloat(s2);
                        Float f3 = f1 + f2;
                        s3 = Float.toString(f3);
                        t4.setText("+");
                    }
                });

                b14.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Float f1 = Float.parseFloat(s1);
                        Float f2 = Float.parseFloat(s2);
                        Float f3 = f1 - f2;
                        s3 = Float.toString(f3);
                        t4.setText("-");
                    }
                });
                b15.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Float f1 = Float.parseFloat(s1);
                        Float f2 = Float.parseFloat(s2);
                        Float f3 = f1 * f2;
                        s3 = Float.toString(f3);
                        t4.setText("*");
                    }
                });
                b16.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        s1 = e2.getText().toString();
                        s2 = e3.getText().toString();
                        Float f1 = Float.parseFloat(s1);
                        Float f2 = Float.parseFloat(s2);
                        Float f3 = f1 / f2;
                        s3 = Float.toString(f3);
                        t4.setText("/");
                    }
                });

                b17.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        t3.setText(s3);
                    }
                });

                b18.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        ts1.speak(s3, TextToSpeech.QUEUE_FLUSH, null);
                    }
                });
            }
        });
    }
}