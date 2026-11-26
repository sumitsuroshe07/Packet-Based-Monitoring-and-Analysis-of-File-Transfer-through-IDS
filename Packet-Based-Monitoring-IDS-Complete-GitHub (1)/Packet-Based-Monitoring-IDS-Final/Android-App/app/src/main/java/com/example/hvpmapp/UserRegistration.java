package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.os.Bundle;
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

public class UserRegistration extends Activity {

    Button b1;
    EditText et1, et2, et3, et4;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_user);

        b1 = findViewById(R.id.register_user);
        et1 = findViewById(R.id.name);
        et2 = findViewById(R.id.contact);
        et3 = findViewById(R.id.email);
        et4 = findViewById(R.id.password);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = et1.getText().toString();
                String contact = et2.getText().toString();
                String email = et3.getText().toString();
                String password = et4.getText().toString();

                // Input validation (optional)
                if (name.isEmpty() || contact.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(UserRegistration.this, "Please fill in all fields", Toast.LENGTH_LONG).show();
                    return;
                }
                try{

                    DbParameter db1 = new DbParameter();
                    GetData gettrans = new GetData();
                    DbParameter host = new DbParameter();
                    String url = host.getHostpath() + "NewRegistration.php";
                    String formBody = "name=" + URLEncoder.encode(name, "UTF-8")
                            + "&cnum=" + URLEncoder.encode(contact, "UTF-8")
                            + "&email=" + URLEncoder.encode(email, "UTF-8")
                            + "&pass=" + URLEncoder.encode(password, "UTF-8");
                    gettrans.execute(url, formBody);

                }catch (Exception e){
                    Toast.makeText(UserRegistration.this,""+e,Toast.LENGTH_LONG).show();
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
            progress = ProgressDialog.show(UserRegistration.this, null,"Please Wait...");

            super.onPreExecute();
        }
        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
            Toast.makeText(UserRegistration.this,"Registration Done Sucessfully ",Toast.LENGTH_LONG).show();
            progress.dismiss();
            finish();

        }



    }

}