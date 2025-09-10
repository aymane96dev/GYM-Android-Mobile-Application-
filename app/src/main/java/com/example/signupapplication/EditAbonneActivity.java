package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import com.example.signupapplication.Seance.Edit_Seance;
import com.example.signupapplication.entities.Abonnement;
import com.example.signupapplication.entities.Adherent;
import com.example.signupapplication.entities.Entraineur;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class EditAbonneActivity extends AppCompatActivity {

    EditText txt_duree,txt_tarif;
    TextView txt_datedbt,txt_datefin,txt_adherent;
    Button btn_update,btn_delete;
    String dateFormat;
    ArrayList<Adherent> adhts=new ArrayList<>();
    int id_abonne;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_abonne);
        txt_duree = findViewById(R.id.edit_duree_abo);
        txt_datedbt = findViewById(R.id.edit_date_debut);
        txt_datefin = findViewById(R.id.edit_date_fin);
        txt_tarif = findViewById(R.id.edit_tarif);
        txt_adherent = findViewById(R.id.adherent);
        btn_update = findViewById(R.id.updatebtn_abo);
        btn_delete = findViewById(R.id.deletebtn_abo);
        Bundle bundle= getIntent().getExtras();

        String url = "https://isgamobileserver.000webhostapp.com/GetAllAdherents.php";
        AbonneAsyncTask taskS = new AbonneAsyncTask(3);
        taskS.execute(url);

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);
        final Abonnement abonnement= (Abonnement) bundle.getSerializable("abonnement");

        if(bundle != null){
            txt_duree.setText(abonnement.getDuree());
            SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat format2=new SimpleDateFormat("yyyy-MM-dd");
            txt_datedbt.setText(format.format(abonnement.getDateDebut()));
            txt_datefin.setText(format.format(abonnement.getDateFin()));
            txt_tarif.setText(String.valueOf(abonnement.getTarif()));
            id_abonne = abonnement.getId_adherent();
        }

        txt_datedbt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DatePickerDialog datepicker= new DatePickerDialog(EditAbonneActivity.this,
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

                                txt_datedbt.setText(dateFormat);
                            }
                        }
                        ,year1,month1,day1);
                datepicker.show();
            }
        });

        txt_datefin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datepicker= new DatePickerDialog(EditAbonneActivity.this,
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

                                txt_datefin.setText(dateFormat);
                            }
                        }
                        ,year1,month1,day1);
                datepicker.show();
            }
        });

        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String abo_duree = txt_duree.getText().toString();
                String abo_datedbt = txt_datedbt.getText().toString();
                String abo_datefin = txt_datefin.getText().toString();
                String abo_tarif = txt_tarif.getText().toString();

                if(abo_duree.equals("") || abo_tarif.equals("") || abo_datedbt.equals("") || abo_datefin.equals(""))
                {
                    new SweetAlertDialog(EditAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/UpdateAbonnement.php?id="+abonnement.getId()+"&duree="+abo_duree+
                            "&date_debut="+abo_datedbt+"&date_fin="+abo_datefin+"&tarif="+abo_tarif+"&id_adherent="+abonnement.getId_adherent();
                    AbonneAsyncTask taskS=new AbonneAsyncTask(2);
                    taskS.execute(url);
                }
            }
        });

        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SweetAlertDialog(EditAbonneActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Voulez-vous continuer?")
                        .setContentText("Voulez-vous supprimer cet abonnement?")
                        .setConfirmText("Confirmer")
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                String url = "https://isgamobileserver.000webhostapp.com/DeleteAbonnement.php?id="+abonnement.getId();
                                AbonneAsyncTask taskS=new AbonneAsyncTask(1);
                                taskS.execute(url);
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

    class AbonneAsyncTask extends AsyncTask<String,Void,String> {

        int operation;
        public AbonneAsyncTask() {
            super();
        }

        public AbonneAsyncTask(int operation)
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
                new SweetAlertDialog(EditAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(operation == 2){
                    if(s.equals("problème de modification"))
                    {
                        new SweetAlertDialog(EditAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La modification a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(EditAbonneActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre abonnement a été modifiée avec succés!")
                                .show();
                    }
                }else {
                    if(operation==3){
                        try {
                            JSONArray tous_arg = new JSONArray(s);
                            for (int i = 0; i < tous_arg.length(); i++) {
                                JSONObject obj = tous_arg.getJSONObject(i);
                                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                                Date d1 = df.parse(obj.getString("date_naissance"));
                                adhts.add(new Adherent(obj.getInt("id"),obj.getString("nom"),obj.getString("prenom"),obj.getString("adresse"),
                                        obj.getString("ville"),d1));
                            }
                            for(Adherent adherent:adhts){
                                if(adherent.getId() == id_abonne){
                                    txt_adherent.setText(adherent.getPrenom()+" "+adherent.getNom());
                                }
                            }
                        } catch (JSONException | ParseException e) {
                            e.printStackTrace();
                        }
                    }else{
                        if(s.equals("problème de suppression") )
                        {
                            new SweetAlertDialog(EditAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                                    .setTitleText("Oops...")
                                    .setContentText("La suppression a échouée !")
                                    .show();
                        }else{
                            Intent OutIntent= new Intent(EditAbonneActivity.this,ListAbonneActivity.class);
                            startActivity(OutIntent);
                            finish();
                        }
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
