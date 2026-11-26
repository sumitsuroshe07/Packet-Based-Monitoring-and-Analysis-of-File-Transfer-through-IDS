package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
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

public class ShowChat extends Activity {
EditText et1;
Button b1;
SQLiteDatabase db1;
TextView tv1;
    MediaPlayer mediaPlayer;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.showchat);
        mediaPlayer = MediaPlayer.create(this, R.raw.danger);

       TextView tv1=(TextView)findViewById(R.id.message11);
        Intent i1= getIntent();
        String original=i1.getStringExtra("Message");
        String hash=i1.getStringExtra("AltMessage");

        if(original.trim().contentEquals(hash.trim())){
            tv1.setText("Origional Message "+original);

        }else{
            tv1.setText("Altered Message "+hash);
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        }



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
            progress = ProgressDialog.show(ShowChat.this, null,"Please Wait...");

            super.onPreExecute();
        }
        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub

            SharedPreferences shr= PreferenceManager.getDefaultSharedPreferences(ShowChat.this);
            String msg=shr.getString("mes","NA");



            //Toast.makeText(ShowChat.this,"Message Sucessfully",Toast.LENGTH_LONG).show();
            progress.dismiss();
           // finish();

        }



    }

}
