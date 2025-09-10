package com.example.signupapplication.Seance;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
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
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.signupapplication.R;
import com.example.signupapplication.entities.Entraineur;
import com.example.signupapplication.entities.Seance;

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

public class Edit_Seance extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    EditText txt_type;
    TextView txt_date,txt_debut,txt_fin;
    Spinner txt_entrai;
    Button btn_update,btn_delete;
    String dateFormat;
    int id_ent,id_selected,id_nom;
    ArrayList<Entraineur> entraineurs=new ArrayList<>();;
    ArrayList<String> as=new ArrayList<>();
    ArrayList<Integer> id_as=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit__seance);
        txt_type = findViewById(R.id.type_activity);
        txt_date = findViewById(R.id.date);
        txt_debut = findViewById(R.id.heure_debut);
        txt_fin = findViewById(R.id.heure_fin);
        txt_entrai = findViewById(R.id.entraineur);
        btn_update = findViewById(R.id.updatebtn);
        btn_delete = findViewById(R.id.deletebtn);
        Bundle bundle= getIntent().getExtras();
        txt_entrai.setOnItemSelectedListener(Edit_Seance.this);

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);
        final int hour = calendar.get(Calendar.HOUR_OF_DAY);
        final int minute1 = calendar.get(Calendar.MINUTE);
        final Seance seance= (Seance) bundle.getSerializable("seance");

        if(bundle != null){
           txt_type.setText(seance.getTypeActivite());
           SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd");
           txt_date.setText(format.format(seance.getDate()));
           txt_debut.setText(DateFormat.getTimeInstance().format(seance.getHrDebut()));
           txt_fin.setText(DateFormat.getTimeInstance().format(seance.getHrFin()));
           id_selected= seance.getEntraineur();
        }

        String url = "https://isgamobileserver.000webhostapp.com/GetAllEntraineurs.php";
        UpdateAsyncTask taskS = new UpdateAsyncTask(3);
        taskS.execute(url);

        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SweetAlertDialog(Edit_Seance.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Voulez-vous continuer?")
                        .setContentText("Voulez-vous supprimer cette séance?")
                        .setConfirmText("Confirmer")
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                String url = "https://isgamobileserver.000webhostapp.com/DeleteSeance.php?id="+seance.getId();
                                UpdateAsyncTask taskS = new UpdateAsyncTask(1);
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

        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String type=txt_type.getText().toString();
                String date=txt_date.getText().toString();
                String heure_debut=txt_debut.getText().toString();
                String heure_fin=txt_fin.getText().toString();
                if(type.equals("") || heure_debut.equals("") || heure_fin.equals("") || date.equals("") || id_ent == 0){
                    new SweetAlertDialog(Edit_Seance.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else {
                    String url1 = "https://isgamobileserver.000webhostapp.com/UpdateSeance.php?id=" + seance.getId() + "&type=" + type + "&date=" + date + "&debut=" + heure_debut + "&fin=" + heure_fin + "&entraineur=" + id_ent;
                    UpdateAsyncTask taskS1 = new UpdateAsyncTask(2);
                    taskS1.execute(url1);
                }
            }
        });

        txt_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datepicker= new DatePickerDialog(Edit_Seance.this,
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

        txt_debut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TimePickerDialog timepicker = new TimePickerDialog(Edit_Seance.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if(hourOfDay<10){
                            if(minute<10){
                                txt_debut.setText("0"+hourOfDay+":0"+minute+":00");
                            }else{
                                txt_debut.setText("0"+hourOfDay+":"+minute+":00");
                            }
                        }else{
                            if(minute<10){
                                txt_debut.setText(hourOfDay+":0"+minute+":00");
                            }else{
                                txt_debut.setText(hourOfDay+":"+minute+":00");
                            }
                        }
                    }
                },hour,minute1,true);
                timepicker.show();
            }
        });

        txt_fin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TimePickerDialog timepicker = new TimePickerDialog(Edit_Seance.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if(hourOfDay<10){
                            if(minute<10){
                                txt_fin.setText("0"+hourOfDay+":0"+minute+":00");
                            }else{
                                txt_fin.setText("0"+hourOfDay+":"+minute+":00");
                            }
                        }else{
                            if(minute<10){
                                txt_fin.setText(hourOfDay+":0"+minute+":00");
                            }else{
                                txt_fin.setText(hourOfDay+":"+minute+":00");
                            }
                        }
                    }
                },hour,minute1,true);
                timepicker.show();
            }
        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        id_ent = id_as.get(position);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    class UpdateAsyncTask extends AsyncTask<String,Void,String> {

        int operation;

        public UpdateAsyncTask() {
        }
        public UpdateAsyncTask(int operation) {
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
                e.printStackTrace();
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
            String nom_complet_sec="";
            if( s == null){
                new SweetAlertDialog(Edit_Seance.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(operation == 2){
                    if(s.equals("problème de modification"))
                    {
                        new SweetAlertDialog(Edit_Seance.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La modification a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(Edit_Seance.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre séance a été modifiée avec succés!")
                                .show();
                    }
                }else{
                    if(operation==3){
                        try {
                            JSONArray tous_arg = new JSONArray(s);
                            for (int i = 0; i < tous_arg.length(); i++) {
                                JSONObject obj = tous_arg.getJSONObject(i);
                                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                                Date d1 = df.parse(obj.getString("date_naissance"));
                                entraineurs.add(new Entraineur(obj.getInt("id"),obj.getString("nom"),obj.getString("prenom"),
                                        d1,obj.getDouble("salaire")));
                            }
                            for(Entraineur entraineur:entraineurs){
                                String nom_complet=entraineur.getPrenom()+" "+entraineur.getNom();
                                as.add(nom_complet);
                                int id=entraineur.getId();
                                id_as.add(id);
                                if(entraineur.getId() == id_selected){
                                    nom_complet_sec = nom_complet;
                                }
                            }
                            ArrayAdapter<String> entraints=new ArrayAdapter<String>(Edit_Seance.this,android.R.layout.simple_spinner_item,as);
                            entraints.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                            txt_entrai.setAdapter(entraints);
                            txt_entrai.setSelection(as.indexOf(nom_complet_sec));
                        } catch (JSONException | ParseException e) {
                            e.printStackTrace();
                        }
                    }

                else{
                    if(s.equals("problème de suppression") )
                    {
                        new SweetAlertDialog(Edit_Seance.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La suppression a échouée !")
                                .show();
                    }else{
                        Intent OutIntent= new Intent(Edit_Seance.this, ListSeanceActivity.class);
                        finish();
                        startActivity(OutIntent);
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
