package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;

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

public class ReceivedMessage extends Activity {
    String mid[];
    String Message[];
    String From[];
    String To[];
    String AltMessage[];
    String blank[];

    ListView lst1;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.viewusers);
        lst1=(ListView)findViewById(R.id.lst);


        try{


            SharedPreferences shr= PreferenceManager.getDefaultSharedPreferences(ReceivedMessage.this);
            String uid= shr.getString("uid","");

            GetData gettrans = new GetData();
            DbParameter host = new DbParameter();
            String url = host.getHostpath() + "ViewMessages.php";
            String formBody = "toid=" + URLEncoder.encode(uid, "UTF-8");
            gettrans.execute(url, formBody);



            lst1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

try {
    Intent i1 = new Intent(ReceivedMessage.this, ShowChat.class);

                 i1.putExtra("mid", mid[position]);
                     i1.putExtra("Message", Message[position]);
                     i1.putExtra("AltMessage",AltMessage[position]);
                   /* i1.putExtra("cnum",Contact[position]);
                    i1.putExtra("email",Email[position]);
                    i1.putExtra("exprties", Experties[position]);
                    i1.putExtra("exp" ,Experience[position]);
                    i1.putExtra("Qual" ,Qual[position]);
                    i1.putExtra("City" ,City[position]);
                      */

    startActivity(i1);
}catch(Exception e){
    Toast.makeText(ReceivedMessage.this,""+e,Toast.LENGTH_LONG).show();
}

                }
            });




        }catch (Exception e){
            Toast.makeText(this, ""+e, Toast.LENGTH_SHORT).show();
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
            progress = ProgressDialog.show(ReceivedMessage.this, null, "Please Wait...");

            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub

            try {

             //   Toast.makeText(ViewAllAdvocate.this, "" + out, Toast.LENGTH_LONG).show();

                JSONObject jsonResponse = new JSONObject(out);
                JSONArray jsonMainNode = jsonResponse.optJSONArray("user_info");
                int arraylength = jsonMainNode.length();
                mid=new String[arraylength];
                Message=new String[arraylength];
                From=new String[arraylength];
                To=new String[arraylength];
                AltMessage=new String[arraylength];
                blank=new String[arraylength];



                if (arraylength == 0) {
                    Toast.makeText(ReceivedMessage.this, "Invalid Username Password", Toast.LENGTH_LONG);
                } else {



                    for (int i = 0; i < jsonMainNode.length(); i++) {

                        // Problability getting
                        JSONObject jsonChildNode = jsonMainNode.getJSONObject(i);

                        mid [count]= jsonChildNode.optString("mid");
                        Message [count] = jsonChildNode.optString("Message");
                        From [count] = jsonChildNode.optString("FromName");
                        To [count] = jsonChildNode.optString("ToName");
                        AltMessage [count] = jsonChildNode.optString("AltMessage");
                        blank[count]="";

                        count=count+1;

                    }


                    LevelAdapter lv1= new LevelAdapter(ReceivedMessage.this,Message,From,blank);
                    lst1.setAdapter(lv1);

                }


            } catch (Exception e) {
                Toast.makeText(ReceivedMessage.this, " ", Toast.LENGTH_LONG).show();
            }


            progress.dismiss();
        }


    }
}
