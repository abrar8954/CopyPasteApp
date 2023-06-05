package com.abrarsardar.easiercopypaste;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.budiyev.android.codescanner.CodeScanner;
import com.budiyev.android.codescanner.CodeScannerView;
import com.budiyev.android.codescanner.DecodeCallback;
import com.google.zxing.Result;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.single.PermissionListener;

public class Qrscanner extends AppCompatActivity {
CodeScanner codeScanner;
CodeScannerView scanview;
//TextView resultdata;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrscanner);
        getSupportActionBar().hide();

        scanview = findViewById(R.id.scannerview);
        codeScanner = new CodeScanner(this, scanview);

//        resultdata = findViewById(R.id.resultData);

        codeScanner.setDecodeCallback(new DecodeCallback() {
            @Override
            public void onDecoded(@NonNull final Result result) {
                   runOnUiThread(new Runnable() {
                       @Override
                       public void run() {

                           String data = result.getText();
                           Intent intent= new Intent(Qrscanner.this, Pastetext.class);
                           intent.putExtra("dataname", data);
                           startActivity(intent);
                       }
                   });
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        RequestForCamera();
    }

    private void RequestForCamera(){
        Dexter.withActivity(this).withPermission(Manifest.permission.CAMERA).withListener(new PermissionListener() {
            @Override
            public void onPermissionGranted(PermissionGrantedResponse response) {
                codeScanner.startPreview();
            }

            @Override
            public void onPermissionDenied(PermissionDeniedResponse response) {
                Toast.makeText(Qrscanner.this, "Permission is Required", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onPermissionRationaleShouldBeShown(PermissionRequest permission, PermissionToken token) {
                 token.continuePermissionRequest();
            }
        }).check();
    }
}