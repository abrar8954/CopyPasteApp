package com.abrarsardar.easiercopypaste;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.MediaStore;

import android.util.SparseArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;


import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.text.TextBlock;
import com.google.android.gms.vision.text.TextRecognizer;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;

import java.io.IOException;

import static android.Manifest.permission.CAMERA;
import static android.view.View.VISIBLE;


public class Textrecognizeractivity extends AppCompatActivity {
    Button caputureimgbtn, detecttextbtn;
    ImageView imageview, setimage;
//    static final int REQUEST_IMAGE_CAPTURE = 1;
    Bitmap imageBitmap;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_textrecognizer);
        getSupportActionBar().hide();

        caputureimgbtn = findViewById(R.id.button1);
        detecttextbtn = findViewById(R.id.copyFromImage);
        imageview = findViewById(R.id.imagecapture);
        setimage = findViewById(R.id.setImage);

        progressDialog = new ProgressDialog(Textrecognizeractivity.this);
        progressDialog.setTitle("Detect");
        progressDialog.setMessage("Detecting text");

        detecttextbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressDialog.show();
                TextRecognitionThread thread = new TextRecognitionThread();
                thread.start();
            }
        });
        caputureimgbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                CropImage.activity().setGuidelines(CropImageView.Guidelines.ON).start(Textrecognizeractivity.this);
                getSupportActionBar().isShowing();
            }
        });
    }

    class TextRecognitionThread extends Thread {

        @Override
        public void run() {
            super.run();
            TextRecognizer recognizer = new TextRecognizer.Builder(getApplicationContext()).build();
            if (!recognizer.isOperational()) {
                Toast.makeText(getApplicationContext(), "Error Ocurred!", Toast.LENGTH_SHORT).show();

            } else {

                Frame frame = new Frame.Builder().setBitmap(imageBitmap).build();
                SparseArray<TextBlock> textBlockSparseArray = recognizer.detect(frame);
                StringBuilder stringBuilder = new StringBuilder();
                for (int i = 0; i < textBlockSparseArray.size(); i++) {
                    TextBlock textBlock = textBlockSparseArray.valueAt(i);
                    stringBuilder.append(textBlock.getValue());
                    stringBuilder.append("\n");
                }
                Intent intent = new Intent(Textrecognizeractivity.this, Pastetext.class);
                intent.putExtra("dataname", stringBuilder.toString());
                startActivity(intent);
                progressDialog.dismiss();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
            CropImage.ActivityResult result = CropImage.getActivityResult(data);
            if (resultCode == RESULT_OK) {
                Uri resultUri = result.getUri();
                try {
                    imageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), resultUri);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (imageBitmap != null) {
                imageview.setVisibility(View.INVISIBLE);
                caputureimgbtn.setVisibility(View.INVISIBLE);
                detecttextbtn.setVisibility(VISIBLE);
                setimage.setVisibility(VISIBLE);
                setimage.setImageBitmap(imageBitmap);
            }
        }
    }
}




