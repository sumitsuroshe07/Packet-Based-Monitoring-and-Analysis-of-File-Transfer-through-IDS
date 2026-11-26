package com.example.hvpmapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;

public class IntruderDashboard extends Activity {
    Button b1,b2;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.intruderdashboard);
        b1=(Button) findViewById(R.id.btnStartChat);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(IntruderDashboard.this,ViewAllMessages.class);
                startActivity(i1);
            }
        });

        b2=(Button) findViewById(R.id.logout);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(IntruderDashboard.this,MainActivity.class);
                startActivity(i1);
                finish();
            }
        });
    }
}
