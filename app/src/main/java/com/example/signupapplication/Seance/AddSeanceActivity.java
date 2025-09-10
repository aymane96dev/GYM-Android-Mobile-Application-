package com.example.signupapplication.Seance;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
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

import com.example.signupapplication.LoginActivity;
import com.example.signupapplication.R;
import com.example.signupapplication.entities.Entraineur;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class AddSeanceActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    EditText edit_add;
    TextView date,hr_debut,hr_fin;
    String dateFormat;
    Spinner edit_coach;
    Button saveBtn;
    int id_ent;
    ArrayList<Entraineur> entraineurs=new ArrayList<>();;
    ArrayList<String> as=new ArrayList<>();
    ArrayList<Integer> id_as=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_seance);
        edit_add = findViewById(R.id.sea_name);
        edit_coach = findViewById(R.id.entraineur);
        date = findViewById(R.id.date);
        hr_debut = findViewById(R.id.hr_debut);
        hr_fin = findViewById(R.id.hr_fin);
        saveBtn = findViewById(R.id.savebtn);
        edit_coach.setOnItemSelectedListener(AddSeanceActivity.this);

        Calendar calendar= Calendar.getInstance();
        final int year1 = calendar.get(Calendar.YEAR);
        final int month1 = calendar.get(Calendar.MONTH);
        final int day1 = calendar.get(Calendar.DAY_OF_MONTH);
        final int hour = calendar.get(Calendar.HOUR_OF_DAY);
        final int minute1 = calendar.get(Calendar.MINUTE);

        String url = "https://isgamobileserver.000webhostapp.com/GetAllEntraineurs.php";
        SaveAsyncTask taskS = new SaveAsyncTask(2);
        taskS.execute(url);


        date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               DatePickerDialog datepicker= new DatePickerDialog(AddSeanceActivity.this,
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

                               date.setText(dateFormat);
                           }
                       }
               ,year1,month1,day1);
               datepicker.show();
            }
        });

        hr_debut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TimePickerDialog timepicker = new TimePickerDialog(AddSeanceActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if(hourOfDay<10){
                            if(minute<10){
                                hr_debut.setText("0"+hourOfDay+":0"+minute+":00");
                            }else{
                                hr_debut.setText("0"+hourOfDay+":"+minute+":00");
                            }
                        }else{
                            if(minute<10){
                                hr_debut.setText(hourOfDay+":0"+minute+":00");
                            }else{
                                hr_debut.setText(hourOfDay+":"+minute+":00");
                            }
                        }
                    }
                },hour,minute1,true);
                timepicker.show();
            }
        });

        hr_fin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TimePickerDialog timepicker = new TimePickerDialog(AddSeanceActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if(hourOfDay<10){
                            if(minute<10){
                                hr_fin.setText("0"+hourOfDay+":0"+minute+":00");
                            }else{
                                hr_fin.setText("0"+hourOfDay+":"+minute+":00");
                            }
                        }else{
                            if(minute<10){
                                hr_fin.setText(hourOfDay+":0"+minute+":00");
                            }else{
                                hr_fin.setText(hourOfDay+":"+minute+":00");
                            }
                        }
                    }
                },hour,minute1,true);
                timepicker.show();
            }
        });

        saveBtn.setOnClickListener(new View.OnClickListener() {
           @Override
            public void onClick(View v) {
                String type_seance= edit_add.getText().toString();
                String date_seance = date.getText().toString();
                String debut_seance = hr_debut.getText().toString();
                String fin_seance = hr_fin.getText().toString();
                int entraineur_id = id_ent;

                if(type_seance.equals("") || entraineur_id == 0 || date_seance.equals("Choississez la date de séance")
                   || debut_seance.equals("Choississez l'heure de début") || fin_seance.equals("Choississez l'heure de fin"))
                {
                    new SweetAlertDialog(AddSeanceActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/AjoutSeance.php?type="+type_seance+"&date="+date_seance+"&debut="+debut_seance+"&fin="+fin_seance+"&entraineur="+entraineur_id;
                    SaveAsyncTask taskS = new SaveAsyncTask(1);
                    taskS.execute(url);
                }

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


    class SaveAsyncTask extends AsyncTask<String,Void,String>{

        int operation;

        public SaveAsyncTask() { }
        public SaveAsyncTask(int operation)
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
                new SweetAlertDialog(AddSeanceActivity.this, SweetAlertDialog.ERROR_TYPE)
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
                            entraineurs.add(new Entraineur(obj.getInt("id"),obj.getString("nom"),obj.getString("prenom"),
                                    d1,obj.getDouble("salaire")));
                        }
                        for(Entraineur entraineur:entraineurs){
                            String nom_complet=entraineur.getPrenom()+" "+entraineur.getNom();
                            as.add(nom_complet);
                            int id=entraineur.getId();
                            id_as.add(id);
                        }
                            ArrayAdapter<String> entraints=new ArrayAdapter<String>(AddSeanceActivity.this,android.R.layout.simple_spinner_item,as);
                            entraints.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                            edit_coach.setAdapter(entraints);
                        } catch (JSONException | ParseException e) {
                            e.printStackTrace();
                        }
                }else{
                    if(s.equals("erreur d'insertion!!!") )
                    {
                        new SweetAlertDialog(AddSeanceActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("L'insertion a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(AddSeanceActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre séance a été inseré avec succés!")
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
