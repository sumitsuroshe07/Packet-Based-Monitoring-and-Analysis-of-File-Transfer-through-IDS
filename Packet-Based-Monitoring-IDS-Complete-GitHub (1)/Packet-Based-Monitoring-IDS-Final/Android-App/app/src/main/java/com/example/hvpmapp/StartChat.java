package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.AsyncTask;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.HttpClient;
import cz.msebera.android.httpclient.client.methods.HttpPost;
import cz.msebera.android.httpclient.impl.client.DefaultHttpClient;

public class StartChat extends Activity {
EditText et1;
Button b1;
String message;
SQLiteDatabase db1;

    String uid="";
    String name="";
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.startchat);
        et1=(EditText) findViewById(R.id.editTextText);
        b1=(Button) findViewById(R.id.btnStartChat);
        try {
            Intent  i1= getIntent();
            uid = i1.getStringExtra("uid");
            name = i1.getStringExtra("name");
        }catch (Exception e){
            Toast.makeText(StartChat.this,""+e,Toast.LENGTH_LONG).show();
        }
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{

                    SharedPreferences shr=PreferenceManager.getDefaultSharedPreferences(StartChat.this);
                    String fromuid=shr.getString("uid","");
                    String fromname=shr.getString("uname","");
                        DbParameter db1 = new DbParameter();
                        GetData gettrans = new GetData();
                        DbParameter host = new DbParameter();
                        String url = host.getHostpath() + "SendMessage.php";
                        String formBody = "message=" + URLEncoder.encode(et1.getText().toString(), "UTF-8")
                                + "&toid=" + URLEncoder.encode(uid, "UTF-8")
                                + "&fromid=" + URLEncoder.encode(fromuid, "UTF-8")
                                + "&fromname=" + URLEncoder.encode(fromname, "UTF-8")
                                + "&toname=" + URLEncoder.encode(name, "UTF-8");
                        gettrans.execute(url, formBody);
                        message=et1.getText().toString();

                }catch (Exception e){
                    Toast.makeText(StartChat.this,""+e,Toast.LENGTH_LONG).show();
                }


            }
        });

    }



    private class GetData extends AsyncTask<String, Integer, String> {
        private ProgressDialog progress = null;
        String out="";
        int count=0;
        @Override
        protected String doInBackground(String... geturl) {


            try{
                //	String url= ;
                HttpClient http=new DefaultHttpClient();
                HttpPost http_get= new HttpPost(geturl[0]);
                http_get.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                http_get.setEntity(new cz.msebera.android.httpclient.entity.StringEntity(geturl[1], "UTF-8"));
                HttpResponse response=http.execute(http_get);
                HttpEntity http_entity=response.getEntity();
                BufferedReader br= new BufferedReader(new InputStreamReader(http_entity.getContent()));
                out = br.readLine();

            }catch (Exception e){

                out= e.toString();
            }
            return out;
        }

        @Override
        protected void onPreExecute() {
            progress = ProgressDialog.show(StartChat.this, null,"Please Wait...");

            super.onPreExecute();
        }
        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
            SharedPreferences shr= PreferenceManager.getDefaultSharedPreferences(StartChat.this);
            SharedPreferences.Editor edit=shr.edit();
            edit.putString("mes",message);
            edit.commit();
            Toast.makeText(StartChat.this,"Message Sucessfully",Toast.LENGTH_LONG).show();
            progress.dismiss();
            finish();

        }



    }

}
