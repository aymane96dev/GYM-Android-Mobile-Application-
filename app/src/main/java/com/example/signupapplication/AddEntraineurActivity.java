package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class AddEntraineurActivity extends AppCompatActivity {

    EditText txt_nom,txt_prenom,txt_salaire;
    TextView txt_date;
    Button btn_save;
    String dateFormat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_entraineur);
        txt_nom = findViewById(R.id.coach_nom);
        txt_prenom = findViewById(R.id.coach_prenom);
        txt_date = findViewById(R.id.coach_date);
        txt_salaire = findViewById(R.id.coach_salaire);
        btn_save = findViewById(R.id.coach_savebtn);

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);

        txt_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datepicker= new DatePickerDialog(AddEntraineurActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                month = month +1;
                                if(dayOfMonth<10){
                                    if(month<10){
                                        dateFormat = year+"-0"+month+"-0"+dayOfMonth;
                                    }else{
                                        dateFormat = year+"-"+month+"-0"+dayOfMonth;
                                    }
                                }else{
                                    if(month<10){
                                        dateFormat = year+"-0"+month+"-"+dayOfMonth;
                                    }else{
                                        dateFormat = year+"-"+month+"-"+dayOfMonth;
                                    }
                                }

                                txt_date.setText(dateFormat);
                            }
                        }
                        ,year1,month1,day1);
                datepicker.show();
            }
        });

        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String coach_nom = txt_nom.getText().toString();
                String coach_prenom = txt_prenom.getText().toString();
                String coach_date = txt_date.getText().toString();
                String coach_salaire = txt_salaire.getText().toString();

                if(coach_nom.equals("") || coach_prenom.equals("") || coach_salaire.equals("") || coach_date.equals("Choississez la date de naissance"))
                {
                    new SweetAlertDialog(AddEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/AddEntraineur.php?nom="+coach_nom+"&prenom="+coach_prenom+"&date="+coach_date+"&salaire="+coach_salaire;
                    CoachAsyncTask taskS = new CoachAsyncTask();
                    taskS.execute(url);
                }
            }
        });
    }

    class CoachAsyncTask extends AsyncTask<String,Void,String> {

        public CoachAsyncTask() {
            super();
        }

        @Override
        protected String doInBackground(String... strings) {
            String s=null;
            try {
                URL url=new URL(strings[0]);
                HttpURLConnection cnx= (HttpURLConnection) url.openConnection();
                InputStream in = cnx.getInputStream();
                BufferedReader read= new BufferedReader(new InputStreamReader(in));
                s = read.readLine();

            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                //e.printStackTrace();
            }
            return s;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();

        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(AddEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(s.equals("erreur d'insertion!!!") )
                {
                    new SweetAlertDialog(AddEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("L'insertion a échouée !")
                            .show();
                }else{
                    new SweetAlertDialog(AddEntraineurActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                            .setTitleText("Succés!")
                            .setContentText("Votre entraineur a été ajouté avec succés!")
                            .show();
                }

            }
        }

        @Override
        protected void onProgressUpdate(Void... values) {
            super.onProgressUpdate(values);
        }

    }
}
