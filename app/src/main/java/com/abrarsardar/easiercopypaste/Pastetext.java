package com.abrarsardar.easiercopypaste;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.ClipboardManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class Pastetext extends AppCompatActivity {
    TextView resultdata;
    String data;
    Button copied;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pastetext);
        getSupportActionBar().hide();
        resultdata= findViewById(R.id.resultData);
         copied = findViewById(R.id.btnCopied);
        Intent intent = getIntent();
        data= intent.getStringExtra("dataname");

        resultdata.setText(data);

        copied.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyToClipboard(data);
            }
        });
    }

    private void copyToClipboard(String text){
        android.content.ClipboardManager clipboard = (android.content.ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Copied data", text);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied", Toast.LENGTH_SHORT).show();
    }
}