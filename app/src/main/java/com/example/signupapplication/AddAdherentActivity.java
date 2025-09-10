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

import com.example.signupapplication.Adherent.ListAdherentActivity;
import com.example.signupapplication.Seance.AddSeanceActivity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class AddAdherentActivity extends AppCompatActivity {

    EditText adht_nom,adht_prenom,adht_adresse,adht_ville;
    TextView adht_date;
    Button save_btn;
    String dateFormat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_adherent);
        adht_nom = findViewById(R.id.adht_nom);
        adht_prenom = findViewById(R.id.adht_prenom);
        adht_adresse = findViewById(R.id.adht_adresse);
        adht_ville = findViewById(R.id.adht_ville);
        adht_date = findViewById(R.id.adht_date);
        save_btn = findViewById(R.id.adht_savebtn);

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);

        adht_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datepicker= new DatePickerDialog(AddAdherentActivity.this,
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

                                adht_date.setText(dateFormat);
                            }
                        }
                        ,year1,month1,day1);
                datepicker.show();
            }
        });

        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String adherent_nom = adht_nom.getText().toString();
                String adherent_prenom = adht_prenom.getText().toString();
                String adherent_adresse = adht_adresse.getText().toString();
                String adherent_ville = adht_ville.getText().toString();
                String adherent_date = adht_date.getText().toString();

                if(adherent_nom.equals("") || adherent_prenom.equals("") || adherent_adresse.equals("")
                        || adherent_ville.equals("") || adherent_date.equals("Choississez la date de naissance "))
                {
                    new SweetAlertDialog(AddAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/AddAdherent.php?nom="+adherent_nom+"&prenom="+adherent_prenom+"&adresse="+adherent_adresse+"&ville="+adherent_ville+"&date="+adherent_date;
                    AdhtAsyncTask taskS = new AdhtAsyncTask();
                    taskS.execute(url);
                }
            }
        });
    }

    class AdhtAsyncTask extends AsyncTask<String,Void,String> {

        public AdhtAsyncTask() {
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
                new SweetAlertDialog(AddAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(s.equals("erreur d'insertion!!!") )
                {
                    new SweetAlertDialog(AddAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("L'insertion a échouée !")
                            .show();
                }else{
                    new SweetAlertDialog(AddAdherentActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                            .setTitleText("Succés!")
                            .setContentText("Votre adhérent a été ajouté avec succés!")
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
