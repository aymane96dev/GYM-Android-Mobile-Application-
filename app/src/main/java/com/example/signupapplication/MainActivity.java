package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class MainActivity extends AppCompatActivity {

    TextInputEditText user_input,email_input,pwrd_input,conf_input;
    Button btn_ins;
    TextView txtv1;
    DB_GYM db;
    String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
    SessionManager sessionmanager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtv1 = findViewById(R.id.LinkSignin);
        user_input = findViewById(R.id.username);
        email_input = findViewById(R.id.email);
        pwrd_input = findViewById(R.id.password);
        conf_input = findViewById(R.id.conf_pass);
        btn_ins = findViewById(R.id.btn_ins);
        db=new DB_GYM(MainActivity.this,"gym.db",null,1);
        final LoadingDialog load_diag=new LoadingDialog(MainActivity.this);
        sessionmanager=new SessionManager(MainActivity.this);

        btn_ins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username= user_input.getText().toString();
                String email= email_input.getText().toString().trim();
                String pass= pwrd_input.getText().toString();
                String confirm= conf_input.getText().toString();

                if(username.equals("") || email.equals("") || pass.equals("") || confirm.equals("")) {
                    load_diag.startloadingdialog();
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            load_diag.dismiss();
                            new SweetAlertDialog(MainActivity.this, SweetAlertDialog.ERROR_TYPE)
                                    .setTitleText("Oops...")
                                    .setContentText("veuillez remplir tous les champs svp")
                                    .show();
                        }
                    },4000);
                }else {
                    if (pass.equals(confirm) && email.matches(emailPattern)) {
                        load_diag.startloadingdialog();
                        db.inserer(username,email,pass);
                         sessionmanager.setLogin(true);
                         sessionmanager.setName(username);
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                Intent home_intent = new Intent(MainActivity.this,HomeActivity.class);
                                home_intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK|Intent.FLAG_ACTIVITY_NEW_TASK);
                                load_diag.dismiss();
                                startActivity(home_intent);
                                Toast.makeText(MainActivity.this, "Vous êtes inscris avec succés!", Toast.LENGTH_LONG).show();
                                finish();
                            }
                        },4000);
                        sessionmanager.setLogin(true);
                    }else{
                        load_diag.startloadingdialog();
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                load_diag.dismiss();
                                new SweetAlertDialog(MainActivity.this, SweetAlertDialog.ERROR_TYPE)
                                        .setTitleText("Oops...")
                                        .setContentText("vérifiez validité de votre email et mot de passe!")
                                        .show();
                            }
                        },4000);
                    }
                }
            }
        });
    }

    public void GoToSignIn(View view) {
        Intent intent=new Intent(MainActivity.this,LoginActivity.class);
        startActivity(intent);
    }
}
