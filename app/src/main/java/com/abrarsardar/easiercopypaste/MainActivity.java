package com.abrarsardar.easiercopypaste;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
Button copyusingtext, copyfromimage, paste;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getSupportActionBar().hide();

        copyusingtext= findViewById(R.id.copyUsingText);
        copyfromimage= findViewById(R.id.copyFromImage);
        paste= findViewById(R.id.btnPaste);

        copyusingtext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Qrgenerator.class));
            }
        });

        copyfromimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Textrecognizeractivity.class));
            }
        });

        paste.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Qrscanner.class));
//                Intent intent = new Intent(MainActivity.this, Qrscanner.class);
//                startActivity(intent);
            }
        });
    }
}