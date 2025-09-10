package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import com.example.signupapplication.entities.Adherent;
import com.example.signupapplication.entities.Materiel;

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
import java.util.Date;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class AddMaterielActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    EditText edit_nom,edit_quantite;
    Spinner spin_disp;
    Button btn_save;
    String[] dispos=new String[]{"disponible","indisponible"};
    ArrayAdapter<String> dis;
    int num_disp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_materiel);
        edit_nom= findViewById(R.id.materiel_nom);
        edit_quantite= findViewById(R.id.materiel_nbr);
        spin_disp= findViewById(R.id.disponbilite);
        btn_save= findViewById(R.id.mat_savebtn);
        spin_disp.setOnItemSelectedListener(AddMaterielActivity.this);
        dis=new ArrayAdapter<String>(AddMaterielActivity.this,android.R.layout.simple_spinner_item,dispos);
        dis.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin_disp.setAdapter(dis);

        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom_materiel = edit_nom.getText().toString();
                String nbr_materiel = edit_quantite.getText().toString();

                if(nom_materiel.equals("") || nbr_materiel.equals("") )
                {
                    new SweetAlertDialog(AddMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/AddMateriel.php?nom="+nom_materiel+
                            "&quantite="+nbr_materiel+"&disponibilite="+num_disp;
                    MaterielAsyncTask taskS = new MaterielAsyncTask();
                    taskS.execute(url);
                }
            }
        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        if(dis.getItem(position).equals("disponible") ){
            num_disp=1;
        }else{
            num_disp=0;
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    class MaterielAsyncTask extends AsyncTask<String,Void,String> {

        public MaterielAsyncTask() {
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
                new SweetAlertDialog(AddMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                    if(s.equals("erreur d'insertion!!!") )
                    {
                        new SweetAlertDialog(AddMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("L'insertion a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(AddMaterielActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre matériel a été ajouté avec succés!")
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
