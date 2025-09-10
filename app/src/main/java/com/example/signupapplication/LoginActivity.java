package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.signupapplication.Seance.AddSeanceActivity;
import com.google.android.material.textfield.TextInputEditText;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText email_input,pwrd_input;
    Button btn_cnx;
    TextView txtv;
    DB_GYM db;
    SessionManager sessionmanager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        txtv = findViewById(R.id.LinkSignup);
        email_input = findViewById(R.id.email);
        pwrd_input = findViewById(R.id.password);
        btn_cnx = findViewById(R.id.cnx);
        final LoadingDialog loading_dialog=new LoadingDialog(LoginActivity.this);
        db= new DB_GYM(this,"gym.db",null,1);
        sessionmanager=new SessionManager(LoginActivity.this);

        btn_cnx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = email_input.getText().toString();
                String pass = pwrd_input.getText().toString();

                if(email.equals("") || pass.equals("")) {

                    loading_dialog.startloadingdialog();
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            loading_dialog.dismiss();
                            new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.ERROR_TYPE)
                                    .setTitleText("Oops...")
                                    .setContentText("remplissez tous les champs!")
                                    .show();
                        }
                    },4000);

                }else {
                    boolean set_cnx = db.verifier(email, pass);
                    if (set_cnx == true) {
                        String username= db.getUserName(email);
                        sessionmanager.setLogin(true);
                        sessionmanager.setName(username);
                        loading_dialog.startloadingdialog();
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                loading_dialog.dismiss();
                                Intent home_intent = new Intent(LoginActivity.this,HomeActivity.class);
                                home_intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK|Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(home_intent);
                                Toast.makeText(LoginActivity.this, "Vous êtes connectés avec succés!", Toast.LENGTH_LONG).show();
                                finish();
                            }
                        },4000);
                    }
                    else {
                        loading_dialog.startloadingdialog();
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                loading_dialog.dismiss();
                                new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.ERROR_TYPE)
                                        .setTitleText("Oops...")
                                        .setContentText("vos infos sont incorrectes")
                                        .show();
                            }
                        },4000);
                    }
                }
            }
        });
    }

    public void GoToSignUp(View view) {
        Intent intent=new Intent(LoginActivity.this,MainActivity.class);
        startActivity(intent);
    }

}
