package com.example.finalmerger;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Cameras extends AppCompatActivity {
    ImageButton i31, i33, i34;
    ImageView im2;
    VideoView v1;
    Uri u1;
    MediaController m1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cameras);
        i31 = (ImageButton) findViewById(R.id.imageButton31);
        i33 = (ImageButton) findViewById(R.id.imageButton33);
        i34 = (ImageButton) findViewById(R.id.imageButton34);
        im2 = (ImageView) findViewById(R.id.imageView2);
        v1 = (VideoView) findViewById(R.id.videoView);
        m1 = new MediaController(this);
        i31.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Cameras.this, Menu.class);
                startActivity(i);
                finish();
            }
        });
        i33.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(i, 1);
            }
        });
        i34.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
                startActivityForResult(i, 2);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1)
        {
            v1.setVideoURI(null);
            Bitmap bmp = (Bitmap) data.getExtras().get("data");
            im2.setImageBitmap(bmp);
        }

        else if (requestCode == 2)
        {
            im2.setImageBitmap(null);
            u1 = data.getData();
            v1.setVideoURI(u1);
            v1.setMediaController(m1);
            m1.setAnchorView(v1);
            v1.start();
        }

        else
        {
            Toast.makeText(this, "Camera not working.", Toast.LENGTH_SHORT).show();
        }
    }


}