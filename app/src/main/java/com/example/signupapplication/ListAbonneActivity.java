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

import com.example.signupapplication.entities.Abonnement;
import com.example.signupapplication.entities.Entraineur;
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

public class ListAbonneActivity extends AppCompatActivity {

    ArrayList<Abonnement> abs;
    Adap_Abonne adapter;
    ListView lvs;
    FloatingActionButton add_abo_btn;
    android.widget.SearchView searchbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_abonne);
        lvs = findViewById(R.id.lvs_abonnts);
        add_abo_btn = findViewById(R.id.action_add);
        searchbar = findViewById(R.id.searchbar_abo);
        abs=new ArrayList<>();
        adapter=new Adap_Abonne(ListAbonneActivity.this,R.layout.model_item_abonnement,abs);
        lvs.setAdapter(adapter);

        Toast.makeText(ListAbonneActivity.this,"chargement en cours...",Toast.LENGTH_LONG).show();
        GetAllAbonnements abo_task=new GetAllAbonnements();
        abo_task.execute("https://isgamobileserver.000webhostapp.com/GetAllAbonnements.php");

        add_abo_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent_add = new Intent(ListAbonneActivity.this, AddAbonneActivity.class);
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
                ArrayList<Abonnement> fil_abs=new ArrayList<>();

                if(newText.equals("")){
                    GetAllAbonnements abo_task=new GetAllAbonnements();
                    abo_task.execute("https://isgamobileserver.000webhostapp.com/GetAllAbonnements.php");
                }

                for(Abonnement abo:abs){
                    if(abo.getDuree().contains(newText) || abo.getDateDebut().toString().contains(newText)
                            || String.valueOf(abo.getTarif()).contains(newText)){
                        fil_abs.add(abo);
                    }
                }

                adapter.clear();
                adapter.addAll(fil_abs);
                adapter.notifyDataSetChanged();
                return true;
            }
        });

        lvs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent edit_intent=new Intent(ListAbonneActivity.this, EditAbonneActivity.class);
                Bundle bundle=new Bundle();
                bundle.putSerializable("abonnement",(Abonnement)lvs.getItemAtPosition(position));
                edit_intent.putExtras(bundle);
                startActivity(edit_intent);
            }
        });
    }

    class GetAllAbonnements extends AsyncTask<String,Void,String> {


        public GetAllAbonnements() {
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
            abs.clear();
            adapter.notifyDataSetChanged();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(ListAbonneActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }else {
                try {
                    JSONArray tous_arg = new JSONArray(s);
                    for (int i = 0; i < tous_arg.length(); i++) {
                        JSONObject obj = tous_arg.getJSONObject(i);
                        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                        SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
                        Date d1 = df.parse(obj.getString("date_debut"));
                        Date d2 = df.parse(obj.getString("date_fin"));
                        abs.add(new Abonnement(obj.getInt("id"), obj.getString("durée"),
                                d1,d2, obj.getDouble("tarif"),obj.getInt("id_adherent")));
                    }
                    adapter.notifyDataSetChanged();
                } catch (JSONException | ParseException e) {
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
