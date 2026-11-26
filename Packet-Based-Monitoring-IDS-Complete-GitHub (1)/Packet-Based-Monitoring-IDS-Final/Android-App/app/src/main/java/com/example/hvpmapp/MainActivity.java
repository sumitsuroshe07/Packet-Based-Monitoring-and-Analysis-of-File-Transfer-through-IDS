package com.example.hvpmapp;

import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.service.autofill.UserData;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.HttpClient;
import cz.msebera.android.httpclient.client.methods.HttpPost;
import cz.msebera.android.httpclient.impl.client.DefaultHttpClient;

public class MainActivity extends AppCompatActivity {
SQLiteDatabase db1;
EditText et1,et2;
Button b1,b2;
TextView tv1;

    protected void onCreate(Bundle savedInstanceState) {
        super.  onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        b1=(Button)findViewById(R.id.btnLogin);
      //  b2=(Button)findViewById(R.id.showdata);
        et1=(EditText)findViewById(R.id.etEmail);
        et2=(EditText)findViewById(R.id.etPassword);

        tv1=(TextView)findViewById(R.id.tvRegister);
        tv1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1= new Intent(MainActivity.this,UserRegistration.class);
                startActivity(i1);
            }
        });



         b1.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {

                 SharedPreferences shr1= PreferenceManager.getDefaultSharedPreferences(MainActivity.this);
                 String str1=et1.getText().toString();
                 String str2=et2.getText().toString();






                 if(str1.contentEquals("admin")&& str2.contentEquals("admin")){
                     

                     Intent i1= new Intent(MainActivity.this, AdminDashboard.class);
                     startActivity(i1);

                 }else{
                     GetData gettrans = new GetData();
                     DbParameter host = new DbParameter();
                     String url = host.getHostpath() + "UserLogin.php";
                     String formBody = "uname=" + encodeFormValue(str1)
                             + "&pass=" + encodeFormValue(str2);
                     gettrans.execute(url, formBody);

                 }

               /*  ContentValues cv1=new ContentValues();
                 cv1.put("Name",str1);
                 cv1.put("Email",str2);
                 db1.insert("stud_data",null,cv1);
                 */


             }
         });




    }



    private String encodeFormValue(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new IllegalStateException("UTF-8 encoding is unavailable", e);
        }
    }

    private class GetData extends AsyncTask<String, Integer, String> {
        private ProgressDialog progress = null;
        String out = "";
        int count = 0;

        @Override
        protected String doInBackground(String... geturl) {


            try {
                //	String url= ;
                HttpClient http = new DefaultHttpClient();
                HttpPost http_get = new HttpPost(geturl[0]);
                http_get.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                http_get.setEntity(new cz.msebera.android.httpclient.entity.StringEntity(geturl[1], "UTF-8"));
                HttpResponse response = http.execute(http_get);
                HttpEntity http_entity = response.getEntity();
                BufferedReader br = new BufferedReader(new InputStreamReader(http_entity.getContent()));
                out = br.readLine();

            } catch (Exception e) {

                out = e.toString();
            }
            return out;
        }

        @Override
        protected void onPreExecute() {
            progress = ProgressDialog.show(MainActivity.this, null, "Please Wait...");

            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub

            try {

                Toast.makeText(MainActivity.this, "" + out, Toast.LENGTH_LONG).show();

                JSONObject jsonResponse = new JSONObject(out);
                JSONArray jsonMainNode = jsonResponse.optJSONArray("user_info");
                int arraylength = jsonMainNode.length();
                if (arraylength == 0) {
                    Toast.makeText(MainActivity.this, "Invalid Username Password", Toast.LENGTH_LONG);
                } else {

                    String uid = "";
                    String uname = "";
                    String contact = "";
                    String status = "";
                    String age = "";


                    for (int i = 0; i < jsonMainNode.length(); i++) {

                        // Problability getting
                        JSONObject jsonChildNode = jsonMainNode.getJSONObject(i);

                        uid = jsonChildNode.optString("uid");
                        uname = jsonChildNode.optString("Name");
                        contact = jsonChildNode.optString("Contact");
                        //  age = jsonChildNode.optString("age");
                        //status=jsonChildNode.optString("status");

                    }

                    SharedPreferences shr=PreferenceManager.getDefaultSharedPreferences(MainActivity.this);
                    SharedPreferences.Editor et1=shr.edit();
                    et1.putString("uname",uname);
                    et1.putString("uid",uid);
                    et1.putString("contact",contact);
                    et1.commit();
                    finish();

                    Intent i=new Intent(MainActivity.this,UserDashboard.class);
                    startActivity(i);

                }


            } catch (Exception e) {
                Toast.makeText(MainActivity.this, " ", Toast.LENGTH_LONG).show();
            }


            progress.dismiss();
        }


    }
}