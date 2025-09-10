package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import com.example.signupapplication.Adherent.ListAdherentActivity;
import com.example.signupapplication.entities.Entraineur;
import com.example.signupapplication.entities.Seance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class EditEntraineurActivity extends AppCompatActivity {

    EditText txt_nom,txt_prenom,txt_salaire;
    TextView txt_date;
    Button btn_update,btn_delete;
    String dateFormat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_entraineur);
        txt_nom = findViewById(R.id.nom_entrain);
        txt_prenom = findViewById(R.id.prénom_entrain);
        txt_date = findViewById(R.id.date_entrain);
        txt_salaire = findViewById(R.id.salaire_entrain);
        btn_update = findViewById(R.id.updatebtn_ent);
        btn_delete = findViewById(R.id.deletebtn_ent);
        Bundle bundle= getIntent().getExtras();

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);
        final Entraineur entraineur= (Entraineur) bundle.getSerializable("entraineur");

        if(bundle != null){
            txt_nom.setText(entraineur.getNom());
            SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd");
            txt_date.setText(format.format(entraineur.getDate_naissance()));
            txt_prenom.setText(entraineur.getPrenom());
            txt_salaire.setText(String.valueOf(entraineur.getSalaire()));
        }

        txt_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datepicker= new DatePickerDialog(EditEntraineurActivity.this,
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

        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String coach_nom = txt_nom.getText().toString();
                String coach_prenom = txt_prenom.getText().toString();
                String coach_date = txt_date.getText().toString();
                String coach_salaire = txt_salaire.getText().toString();

                if(coach_nom.equals("") || coach_prenom.equals("") || coach_salaire.equals("") || coach_date.equals(""))
                {
                    new SweetAlertDialog(EditEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/UpdateEntraineur.php?id="+entraineur.getId()+"&nom="+coach_nom+"&prenom="+coach_prenom+"&date="+coach_date+"&salaire="+coach_salaire;
                    CoachAsyncTask taskS=new CoachAsyncTask(2);
                    taskS.execute(url);
                }
            }
        });

        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SweetAlertDialog(EditEntraineurActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Voulez-vous continuer?")
                        .setContentText("Voulez-vous supprimer cet entraineur?")
                        .setConfirmText("Confirmer")
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                String url = "https://isgamobileserver.000webhostapp.com/DeleteEntraineur.php?id="+entraineur.getId();
                                CoachAsyncTask taskS1 = new CoachAsyncTask(1);
                                taskS1.execute(url);
                            }
                        })
                        .setCancelButton("Annuler", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
                            }
                        })
                        .show();
            }
        });
    }

    class CoachAsyncTask extends AsyncTask<String,Void,String> {

        int operation;
        public CoachAsyncTask() {
            super();
        }

        public CoachAsyncTask(int operation)
        {
            this.operation=operation;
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
                new SweetAlertDialog(EditEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(operation == 2){
                    if(s.equals("problème de modification"))
                    {
                        new SweetAlertDialog(EditEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La modification a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(EditEntraineurActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre entraineur a été modifiée avec succés!")
                                .show();
                    }
                }else{
                    if(s.equals("problème de suppression") )
                    {
                        new SweetAlertDialog(EditEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La suppression a échouée !")
                                .show();
                    }else{
                        Intent OutIntent= new Intent(EditEntraineurActivity.this, ListEntraineurActivity.class);
                        startActivity(OutIntent);
                        finish();
                    }
                }

            }
        }

        @Override
        protected void onProgressUpdate(Void... values) {
            super.onProgressUpdate(values);
        }

    }
}
