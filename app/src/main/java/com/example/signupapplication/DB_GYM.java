package com.example.signupapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DB_GYM extends SQLiteOpenHelper {


    public DB_GYM(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
       db.execSQL("create table User(id integer primary key autoincrement,nom text not null,email text not null unique,mdp text not null)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public void inserer(String nom,String email,String mdp){

        SQLiteDatabase database=getWritableDatabase();
        ContentValues cv=new ContentValues();
        cv.put("nom",nom);
        cv.put("email",email);
        cv.put("mdp",mdp);
        database.insert("User",null,cv);
    }

    public boolean verifier(String email,String mdp)
    {

        SQLiteDatabase db1= getReadableDatabase();
        String[] selection = new String[]{email,mdp};
        Cursor cur= db1.rawQuery(" select email,mdp from User where email=? and mdp=?",selection);
        int count = cur.getCount();
        if(count>0)
            return true;
        else
            return false;

    }

    public String getUserName(String email)
    {
        String username;
        SQLiteDatabase db1= getReadableDatabase();
        String[] selection = new String[]{email};
        Cursor cur= db1.rawQuery(" select nom from User where email=? ",selection);
        if(cur != null && cur.moveToFirst())
        {
            username= cur.getString(cur.getColumnIndex("nom"));
        }else{
            username ="Unknown User";
        }
        return username;
    }
}
