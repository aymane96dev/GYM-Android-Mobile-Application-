package com.example.signupapplication;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    SharedPreferences sharedpreferences;
    SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        sharedpreferences = context.getSharedPreferences("AppKey",0);
        editor = sharedpreferences.edit();
        editor.apply();
    }

    public void setLogin(boolean login){
        editor.putBoolean("KEY_LOGIN",login);
        editor.commit();
    }

    public boolean getLogin(){
        return sharedpreferences.getBoolean("KEY_LOGIN",false);
    }

    public void setName(String name){
        editor.putString("KEY_EMAIL",name);
        editor.commit();
    }

    public String getName(){
        return sharedpreferences.getString("KEY_EMAIL","");
    }
}
