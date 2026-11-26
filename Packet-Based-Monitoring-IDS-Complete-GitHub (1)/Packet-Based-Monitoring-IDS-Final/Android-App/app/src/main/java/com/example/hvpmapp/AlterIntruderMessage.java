package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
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

public class AlterIntruderMessage extends Activity {
EditText et1;
Button b1;
SQLiteDatabase db1;
TextView tv1;
String mid="";
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.intrudermessage);
        Intent i1=getIntent();
        mid=i1.getStringExtra("mid");

        b1=(Button) findViewById(R.id.btnStartChat);
        et1=(EditText)findViewById(R.id.editTextText);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try{

                    //Toast.makeText(AlterIntruderMessage.this,"mid"+mid,Toast.LENGTH_LONG).show();

                        DbParameter db1 = new DbParameter();
                        GetData gettrans = new GetData();
                        DbParameter host = new DbParameter();
                        String url = host.getHostpath() + "AlterMessage11.php";
                        String formBody = "message=" + URLEncoder.encode(et1.getText().toString(), "UTF-8")
                                + "&mid=" + URLEncoder.encode(mid, "UTF-8");
                        gettrans.execute(url, formBody);


                }catch (Exception e){
                    Toast.makeText(AlterIntruderMessage.this,""+e,Toast.LENGTH_LONG).show();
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
            progress = ProgressDialog.show(AlterIntruderMessage.this, null,"Please Wait...");

            super.onPreExecute();
        }
        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
/*
            SharedPreferences shr= PreferenceManager.getDefaultSharedPreferences(AlterIntruderMessage.this);
            String msg=shr.getString("mes","NA");
            if(msg.trim().contentEquals(out.trim())){
                tv1.setText("Origional Message "+out);

            }else{
                tv1.setText("Altered Message "+out);
            }

*/
            Toast.makeText(AlterIntruderMessage.this,"Message Alter Sucessfully",Toast.LENGTH_LONG).show();
            progress.dismiss();
           // finish();

        }



    }

}
