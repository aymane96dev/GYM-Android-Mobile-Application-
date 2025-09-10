package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import com.example.signupapplication.entities.Entraineur;
import com.example.signupapplication.entities.Materiel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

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
import java.util.Date;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ListMaterielActivity extends AppCompatActivity {

    ArrayList<Materiel> ams;
    Adap_Materiel adapteur;
    ListView lvs;
    FloatingActionButton btn_add;
    android.widget.SearchView searchbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_materiel);
        btn_add = findViewById(R.id.action_add);
        lvs = findViewById(R.id.lvs_materiel);
        searchbar = findViewById(R.id.searchbar_mat);
        ams=new ArrayList<>();
        adapteur=new Adap_Materiel(ListMaterielActivity.this,R.layout.model_item_materiel,ams);
        lvs.setAdapter(adapteur);

        Toast.makeText(ListMaterielActivity.this,"chargement en cours...",Toast.LENGTH_LONG).show();
        GetAllMateriels seances_task=new GetAllMateriels();
        seances_task.execute("https://isgamobileserver.000webhostapp.com/GetAllMateriels.php");

        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent_add = new Intent(ListMaterielActivity.this, AddMaterielActivity.class);
                startActivity(intent_add);
            }
        });

        searchbar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                ArrayList<Materiel> fil_aes=new ArrayList<>();

                if(newText.equals("")){
                    GetAllMateriels seances_task=new GetAllMateriels();
                    seances_task.execute("https://isgamobileserver.000webhostapp.com/GetAllMateriels.php");
                }

                for(Materiel materiel:ams){
                    if(String.valueOf(materiel.getId()).contains(newText) || materiel.getNom().contains(newText) || String.valueOf(materiel.getQte()).contains(newText)){
                        fil_aes.add(materiel);
                    }
                }

                adapteur.clear();
                adapteur.addAll(fil_aes);
                adapteur.notifyDataSetChanged();
                return true;
            }
        });

        lvs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent edit_intent=new Intent(ListMaterielActivity.this, EditMaterielActivity.class);
                Bundle bundle=new Bundle();
                bundle.putSerializable("materiel",(Materiel)lvs.getItemAtPosition(position));
                edit_intent.putExtras(bundle);
                startActivity(edit_intent);
            }
        });
    }

    class GetAllMateriels extends AsyncTask<String,Void,String> {


        public GetAllMateriels() {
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
                e.printStackTrace();
            }
            return s;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            ams.clear();
            adapteur.notifyDataSetChanged();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(ListMaterielActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }else {
                try {
                    JSONArray tous_arg = new JSONArray(s);
                    for (int i = 0; i < tous_arg.length(); i++) {
                        JSONObject obj = tous_arg.getJSONObject(i);
                        ams.add(new Materiel(obj.getInt("id"),obj.getString("nom"),obj.getInt("quantité"),
                                obj.getInt("disponibilité")));
                    }
                    adapteur.notifyDataSetChanged();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override
        protected void onProgressUpdate(Void... values) {
            super.onProgressUpdate(values);
        }
    }
}
