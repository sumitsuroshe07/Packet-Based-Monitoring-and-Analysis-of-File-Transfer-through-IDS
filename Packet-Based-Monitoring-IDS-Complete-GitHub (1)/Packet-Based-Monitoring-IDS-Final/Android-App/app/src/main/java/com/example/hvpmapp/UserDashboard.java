package com.example.hvpmapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;

public class UserDashboard extends Activity {
    Button b1,b2,b3,b4;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.userdashboard);
        b1=(Button) findViewById(R.id.btnStartChat);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(UserDashboard.this,ViewAllUsers.class);
                startActivity(i1);
            }
        });

        b2=(Button) findViewById(R.id.btnReceivedMessage);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(UserDashboard.this,ViewAllUsers2.class);
                startActivity(i1);
            }
        });


        b3=(Button) findViewById(R.id.fileupload);
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(UserDashboard.this,UploadFile2.class);
                startActivity(i1);
            }
        });
        b4=(Button) findViewById(R.id.logout);
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(UserDashboard.this,MainActivity.class);
                startActivity(i1);
                finish();
            }
        });
    }
}
