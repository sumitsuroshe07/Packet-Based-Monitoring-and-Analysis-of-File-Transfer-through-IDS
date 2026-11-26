package com.example.hvpmapp;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.HttpClient;
import cz.msebera.android.httpclient.client.methods.HttpPost;
import cz.msebera.android.httpclient.impl.client.DefaultHttpClient;

public class ViewAdminGraph extends Activity {
    BarChart barChart;
    int altmessage=0;
    int normalmsg=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.viewadmingraph);
        barChart = findViewById(R.id.barChart);


        try {


            GetData gettrans = new GetData();
            DbParameter host = new DbParameter();
            String url = host.getHostpath();
            url = url + "ViewAllMessages.php";
            // url = url + "pass=" + URLEncoder.encode(pass) + "&";
            gettrans.execute(url);
        }catch(Exception e){
            Toast.makeText(ViewAdminGraph.this,""+e,Toast.LENGTH_LONG).show();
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
            progress = ProgressDialog.show(ViewAdminGraph.this, null, "Please Wait...");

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

                if (arraylength == 0) {
                    Toast.makeText(ViewAdminGraph.this, "Invalid ", Toast.LENGTH_LONG);
                } else {



                    for (int i = 0; i < jsonMainNode.length(); i++) {

                        // Problability getting
                        JSONObject jsonChildNode = jsonMainNode.getJSONObject(i);
                        if(jsonChildNode.optString("Message").trim().contentEquals(jsonChildNode.optString("AltMessage").trim())){
                         normalmsg=normalmsg+1;
                        }else{
                            altmessage=altmessage+1;
                        }

                        jsonChildNode.optString("Message");

                        //  age = jsonChildNode.optString("age");
                        //status=jsonChildNode.optString("status");
                        count=count+1;

                    }

                    ArrayList<BarEntry> entries = new ArrayList<>();
                    // Sample data for representation
                    entries.add(new BarEntry(0, altmessage)); // Intruder Detected
                    entries.add(new BarEntry(1, normalmsg)); // No Intruder Detected

                    BarDataSet barDataSet = new BarDataSet(entries, "Intrusion Stats");
                    barDataSet.setColors(ColorTemplate.MATERIAL_COLORS);
                    barDataSet.setValueTextColor(android.graphics.Color.BLACK);
                    barDataSet.setValueTextSize(16f);

                    BarData barData = new BarData(barDataSet);
                    barChart.setFitBars(true);
                    barChart.setData(barData);
                    barChart.getDescription().setText("Detection Analysis");
                    barChart.animateY(2000);

                    final String[] labels = new String[]{"Detected", "Not Detected"};
                    XAxis xAxis = barChart.getXAxis();
                    xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
                    xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                    xAxis.setDrawGridLines(false);
                    xAxis.setDrawAxisLine(true);
                    xAxis.setGranularity(1f);
                    xAxis.setLabelCount(labels.length);

                    barChart.invalidate();

                }


            } catch (Exception e) {
                Toast.makeText(ViewAdminGraph.this, " ", Toast.LENGTH_LONG).show();
            }


            progress.dismiss();
        }


    }
}
