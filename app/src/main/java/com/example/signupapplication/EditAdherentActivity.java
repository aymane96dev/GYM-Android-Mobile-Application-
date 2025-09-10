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
import com.example.signupapplication.Seance.Edit_Seance;
import com.example.signupapplication.Seance.ListSeanceActivity;
import com.example.signupapplication.entities.Adherent;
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

public class EditAdherentActivity extends AppCompatActivity {

    EditText txt_nom,txt_prenom,txt_adresse,txt_ville;
    TextView txt_date;
    Button btn_update,btn_delete;
    String dateFormat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_adherent);
        txt_nom = findViewById(R.id.nom_adherent);
        txt_prenom = findViewById(R.id.prénom_adherent);
        txt_adresse = findViewById(R.id.adresse_adherent);
        txt_ville = findViewById(R.id.ville_adherent);
        txt_date = findViewById(R.id.date_adherent);
        btn_update = findViewById(R.id.updatebtn);
        btn_delete = findViewById(R.id.deletebtn);

        Bundle bundle= getIntent().getExtras();
        final Adherent adherent= (Adherent) bundle.getSerializable("adherent");

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);
        final int hour = calendar.get(Calendar.HOUR_OF_DAY);
        final int minute1 = calendar.get(Calendar.MINUTE);

        if(bundle != null){
            txt_nom.setText(adherent.getNom());
            txt_prenom.setText(adherent.getPrenom());
            txt_adresse.setText(adherent.getAdresse());
            txt_ville.setText(adherent.getVille());
            SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd");
            txt_date.setText(format.format(adherent.getDate_naissance()));
        }

        txt_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datepicker= new DatePickerDialog(EditAdherentActivity.this,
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
                String nom=txt_nom.getText().toString();
                String date=txt_date.getText().toString();
                String prenom=txt_prenom.getText().toString();
                String adresse=txt_adresse.getText().toString();
                String ville=txt_ville.getText().toString();
                if(nom.equals("") || prenom.equals("") || adresse.equals("") || ville.equals("")){
                    new SweetAlertDialog(EditAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else {
                    String url1 = "https://isgamobileserver.000webhostapp.com/UpdateAdherent.php?id=" + adherent.getId() + "&nom="+nom+"&prenom="+prenom+"&adresse="+adresse+"&ville="+ville+"&date="+date;
                    UpdateAsyncTask taskS1 = new UpdateAsyncTask(2);
                    taskS1.execute(url1);
                }
            }
        });

        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SweetAlertDialog(EditAdherentActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Voulez-vous continuer?")
                        .setContentText("Voulez-vous supprimer cette adhérent?")
                        .setConfirmText("Confirmer")
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                String url = "https://isgamobileserver.000webhostapp.com/DeleteAdherent.php?id="+adherent.getId();
                                UpdateAsyncTask taskS1 = new UpdateAsyncTask(1);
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

    class UpdateAsyncTask extends AsyncTask<String,Void,String>{

        int operation;
        public UpdateAsyncTask(int oper) {
            this.operation = oper;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(EditAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(operation == 2){
                    if(s.equals("problème de modification"))
                    {
                        new SweetAlertDialog(EditAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La modification a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(EditAdherentActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre adhérent a été modifiée avec succés!")
                                .show();
                    }
                }else{
                    if(s.equals("problème de suppression") )
                    {
                        new SweetAlertDialog(EditAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La suppression a échouée !")
                                .show();
                    }else{
                        Intent OutIntent= new Intent(EditAdherentActivity.this, ListAdherentActivity.class);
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
                e.printStackTrace();
            }
            return s;
        }

    }
}
