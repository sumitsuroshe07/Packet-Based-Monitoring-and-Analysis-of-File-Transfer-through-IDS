package com.example.hvpmapp;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class ShowData extends Activity {
    SQLiteDatabase db1;
    ListView lst;
    String name[]=new String[20];
    String email[]=new String[20];
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.showdata);
        lst=(ListView)findViewById(R.id.lst);

        db1=openOrCreateDatabase("MyDB", Context.MODE_PRIVATE,null);
        Cursor c1=db1.rawQuery("select * from stud_data",null);
       int count=0;
        while(c1.moveToNext()){
           String str1=c1.getString(0);
           String str2=c1.getString(1);
           name[count]=str1;
           email[count]=str2;
           count=count+1;
           Toast.makeText(ShowData.this, ""+str1, Toast.LENGTH_SHORT).show();
        }
    LevelAdapter lv1=new LevelAdapter(ShowData.this,name,email,email);
    lst.setAdapter(lv1);



    }
}
