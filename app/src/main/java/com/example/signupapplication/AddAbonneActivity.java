package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.signupapplication.Seance.AddSeanceActivity;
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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class AddAbonneActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    EditText txt_duree,txt_tarif;
    TextView txt_datedbt,txt_datefin;
    Spinner dropdown_adh;
    Button btn_save;
    String dateFormat;
    int id_abo;
    ArrayList<Adherent> adherents=new ArrayList<>();;
    ArrayList<String> abs=new ArrayList<>();
    ArrayList<Integer> id_abs=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_abonne);
        txt_duree = findViewById(R.id.duree_abo);
        txt_datedbt = findViewById(R.id.date_debut);
        txt_datefin = findViewById(R.id.date_fin);
        txt_tarif = findViewById(R.id.tarif_abo);
        dropdown_adh = findViewById(R.id.adherent);
        btn_save = findViewById(R.id.savebtn_abo);
        dropdown_adh.setOnItemSelectedListener(AddAbonneActivity.this);

        String url = "https://isgamobileserver.000webhostapp.com/GetAllAdherents.php";
        AbonneAsyncTask taskS = new AbonneAsyncTask(2);
        taskS.execute(url);

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);

        txt_datedbt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DatePickerDialog datepicker= new DatePickerDialog(AddAbonneActivity.this,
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
                DatePickerDialog datepicker= new DatePickerDialog(AddAbonneActivity.this,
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

        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String duree = txt_duree.getText().toString();
                String date_debut = txt_datedbt.getText().toString();
                String date_fin = txt_datefin.getText().toString();
                String tarif = txt_tarif.getText().toString();


                if(duree.equals("") || date_debut.equals("Choississez la date de début") || date_fin.equals("Choississez la date de fin") || tarif.equals(""))
                {
                    new SweetAlertDialog(AddAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/AddAbonnement.php?duree="+duree+
                            "&date_debut="+date_debut+"&date_fin="+date_fin+"&tarif="+tarif+"&id_adherent="+id_abo;
                    AbonneAsyncTask taskS = new AbonneAsyncTask(1);
                    taskS.execute(url);
                }
            }
        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        id_abo = id_abs.get(position);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    class AbonneAsyncTask extends AsyncTask<String,Void,String> {

        int operation;
        public AbonneAsyncTask() {
            super();
        }

        public AbonneAsyncTask(int operation) {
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
                new SweetAlertDialog(AddAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(operation==2){
                    try {
                        JSONArray tous_arg = new JSONArray(s);
                        for (int i = 0; i < tous_arg.length(); i++) {
                            JSONObject obj = tous_arg.getJSONObject(i);
                            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                            Date d1 = df.parse(obj.getString("date_naissance"));
                            adherents.add(new Adherent(obj.getInt("id"),obj.getString("nom"), obj.getString("prenom")
                                    ,obj.getString("adresse"),obj.getString("ville"),d1));
                        }
                        for(Adherent adherent:adherents){
                            String nom_complet=adherent.getPrenom()+" "+adherent.getNom();
                            abs.add(nom_complet);
                            int id=adherent.getId();
                            id_abs.add(id);
                        }
                        ArrayAdapter<String> entraints=new ArrayAdapter<String>(AddAbonneActivity.this,android.R.layout.simple_spinner_item,abs);
                        entraints.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        dropdown_adh.setAdapter(entraints);
                    } catch (JSONException | ParseException e) {
                        e.printStackTrace();
                    }
                }else{
                    if(s.equals("erreur d'insertion!!!") )
                    {
                        new SweetAlertDialog(AddAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("L'insertion a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(AddAbonneActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre abonnement a été ajouté avec succés!")
                                .show();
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
