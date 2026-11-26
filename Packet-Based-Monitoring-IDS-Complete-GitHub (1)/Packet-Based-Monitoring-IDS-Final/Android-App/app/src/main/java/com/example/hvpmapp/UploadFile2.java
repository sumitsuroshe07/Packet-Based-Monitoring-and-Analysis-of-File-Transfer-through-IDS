package com.example.hvpmapp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;

public class UploadFile2 extends Activity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.upload);
        String url = "https://YOUR_DOMAIN/ServerDemo/upload.php";

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));

        // Force open in Chrome
        intent.setPackage("com.android.chrome");

        startActivity(intent);
    }
}
