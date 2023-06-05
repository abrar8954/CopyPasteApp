package com.abrarsardar.easiercopypaste;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidmads.library.qrgenearator.QRGContents;
import androidmads.library.qrgenearator.QRGEncoder;

public class Qrgenerator extends AppCompatActivity {
    EditText qrvalue;
    Button generateBtn; /*,scanBtn;*/
    ImageView qrImage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrgenerator);
        getSupportActionBar().hide();

        qrvalue = findViewById(R.id.qrinput);
        generateBtn = findViewById(R.id.gebtn);
//        scanBtn = findViewById(R.id.scanbtn);
        qrImage = findViewById(R.id.qrplaceholder);

        generateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = qrvalue.getText().toString();
                QRGEncoder qrgEncoder = new QRGEncoder(data, null, QRGContents.Type.TEXT, 500);
                try{
                    Bitmap qrBits = qrgEncoder.getBitmap();
                    qrImage.setImageBitmap(qrBits);
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });

//        scanBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                startActivity(new Intent(getApplicationContext(), Qrscanner.class));
////                Intent intent = new Intent(Qrgenerator.this, Qrscanner.class);
////                startActivity(intent);
//            }
//        });
    }
}