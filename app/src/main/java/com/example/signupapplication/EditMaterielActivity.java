package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.signupapplication.entities.Abonnement;
import com.example.signupapplication.entities.Materiel;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class EditMaterielActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    EditText txt_nom,txt_qte;
    Spinner dropdown_mat;
    Button btn_update,btn_delete;
    String[] dispos=new String[]{"disponible","indisponible"};
    ArrayAdapter<String> dis;
    int num_disp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_materiel);
        txt_nom= findViewById(R.id.edit_nom_mat);
        txt_qte= findViewById(R.id.edit_nbr_mat);
        dropdown_mat= findViewById(R.id.edit_disponbilite);
        btn_update= findViewById(R.id.updatebtn_mat);
        btn_delete= findViewById(R.id.deletebtn_mat);
        dropdown_mat.setOnItemSelectedListener(EditMaterielActivity.this);
        Bundle bundle= getIntent().getExtras();
        final Materiel materiel= (Materiel) bundle.getSerializable("materiel");
        dis=new ArrayAdapter<String>(EditMaterielActivity.this,android.R.layout.simple_spinner_item,dispos);
        dis.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdown_mat.setAdapter(dis);

        if(bundle != null){
            txt_nom.setText(materiel.getNom());
            txt_qte.setText(String.valueOf(materiel.getQte()));
            if(materiel.getDispo()==1)
                dropdown_mat.setSelection(dis.getPosition("disponible"));
            else
                dropdown_mat.setSelection(dis.getPosition("indisponible"));
        }

        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mat_nom = txt_nom.getText().toString();
                String mat_qte = txt_qte.getText().toString();

                if(mat_nom.equals("") || mat_qte.equals("") )
                {
                    new SweetAlertDialog(EditMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Oops...")
                            .setContentText("Un champ est vide!")
                            .show();
                }else{
                    String url = "https://isgamobileserver.000webhostapp.com/UpdateMateriel.php?id="+materiel.getId()+"&nom="+mat_nom+
                            "&quantite="+mat_qte+"&disponibilite="+num_disp;
                    MaterielAsyncTask taskS=new MaterielAsyncTask(2);
                    taskS.execute(url);
                }
            }
        });

        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SweetAlertDialog(EditMaterielActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Voulez-vous continuer?")
                        .setContentText("Voulez-vous supprimer ce matériel?")
                        .setConfirmText("Confirmer")
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                String url = "https://isgamobileserver.000webhostapp.com/DeleteMateriel.php?id="+materiel.getId();
                                MaterielAsyncTask taskS=new MaterielAsyncTask(1);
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

        int operation;
        public MaterielAsyncTask() {
            super();
        }

        public MaterielAsyncTask(int operation)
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
                new SweetAlertDialog(EditMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }
            else{
                if(operation == 2){
                    if(s.equals("problème de modification"))
                    {
                        new SweetAlertDialog(EditMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La modification a échouée !")
                                .show();
                    }else{
                        new SweetAlertDialog(EditMaterielActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Succés!")
                                .setContentText("Votre matériel a été modifiée avec succés!")
                                .show();
                    }
                }else{
                    if(s.equals("problème de suppression") )
                    {
                        new SweetAlertDialog(EditMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Oops...")
                                .setContentText("La suppression a échouée !")
                                .show();
                    }else{
                        Intent OutIntent= new Intent(EditMaterielActivity.this, ListMaterielActivity.class);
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
