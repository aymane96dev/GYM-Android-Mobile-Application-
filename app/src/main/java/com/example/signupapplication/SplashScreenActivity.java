package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class SplashScreenActivity extends AppCompatActivity {

    private static int Splash_Time_out = 4000;
    SessionManager session;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                session=new SessionManager(SplashScreenActivity.this);
                if(session.getLogin()==false) {
                    Intent LoginIntent = new Intent(SplashScreenActivity.this, LoginActivity.class);
                    startActivity(LoginIntent);
                    finish();
                }else{
                    Intent HomeIntent = new Intent(SplashScreenActivity.this, HomeActivity.class);
                    startActivity(HomeIntent);
                    finish();
                }
            }
        },Splash_Time_out);
    }

}
