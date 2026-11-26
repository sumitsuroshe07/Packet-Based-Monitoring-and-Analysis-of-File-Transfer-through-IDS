package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.HttpClient;
import cz.msebera.android.httpclient.client.methods.HttpPost;
import cz.msebera.android.httpclient.impl.client.DefaultHttpClient;

public class ViewAllUsers2 extends Activity {
    String Name[];
    String Email[];
    String Contact[];
    String Experties[];
    String Qual[];
    String Gender[];
    String Experience[];
    String Role[];
    String Uid[];
    String City[];


    ListView lst1;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.viewusers);
        lst1=(ListView)findViewById(R.id.lst);


        try{




            GetData gettrans = new GetData();
            DbParameter host = new DbParameter();
            String url = host.getHostpath();
            url = url + "ViewAllUsers.php";
           // url = url + "pass=" + URLEncoder.encode(pass) + "&";
            gettrans.execute(url);



            lst1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

try {
    Intent i1 = new Intent(ViewAllUsers2.this, ReceivedMessage.class);

                    i1.putExtra("name", Name[position]);
                     i1.putExtra("uid", Uid[position]);
                   /* i1.putExtra("cnum",Contact[position]);
                    i1.putExtra("email",Email[position]);
                    i1.putExtra("exprties", Experties[position]);
                    i1.putExtra("exp" ,Experience[position]);
                    i1.putExtra("Qual" ,Qual[position]);
                    i1.putExtra("City" ,City[position]);
                      */

    startActivity(i1);
}catch(Exception e){
    Toast.makeText(ViewAllUsers2.this,""+e,Toast.LENGTH_LONG).show();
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
            progress = ProgressDialog.show(ViewAllUsers2.this, null, "Please Wait...");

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
                Name=new String[arraylength];
                Uid=new String[arraylength];
                Email=new String[arraylength];
                Contact=new String[arraylength];
                Experties=new String[arraylength];
                Qual=new String[arraylength];
                Gender=new String[arraylength];
                Experience=new String[arraylength];
                Role=new String[arraylength];
                City=new String[arraylength];


                if (arraylength == 0) {
                    Toast.makeText(ViewAllUsers2.this, "Invalid Username Password", Toast.LENGTH_LONG);
                } else {



                    for (int i = 0; i < jsonMainNode.length(); i++) {

                        // Problability getting
                        JSONObject jsonChildNode = jsonMainNode.getJSONObject(i);

                        Uid [count]= jsonChildNode.optString("uid");
                        Name [count] = jsonChildNode.optString("Name");
                        Contact [count] = jsonChildNode.optString("Contact");
                        Experties [count] = jsonChildNode.optString("Experties");
                        Qual [count] = jsonChildNode.optString("Email");
                        Gender [count] = jsonChildNode.optString("Gender");
                        Experience [count] = jsonChildNode.optString("Experience");
                        City [count] = jsonChildNode.optString("City");
                        //  age = jsonChildNode.optString("age");
                        //status=jsonChildNode.optString("status");
                        count=count+1;

                    }


                    LevelAdapter lv1= new LevelAdapter(ViewAllUsers2.this,Name,Qual,Experience);
                    lst1.setAdapter(lv1);

                }


            } catch (Exception e) {
                Toast.makeText(ViewAllUsers2.this, " ", Toast.LENGTH_LONG).show();
            }


            progress.dismiss();
        }


    }
}
