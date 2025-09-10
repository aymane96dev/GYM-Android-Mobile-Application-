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

import com.example.signupapplication.Adherent.ListAdherentActivity;
import com.example.signupapplication.Seance.ListSeanceActivity;
import com.example.signupapplication.entities.Adherent;
import com.example.signupapplication.entities.Entraineur;
import com.example.signupapplication.entities.Seance;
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

public class ListEntraineurActivity extends AppCompatActivity {

    ArrayList<Entraineur> aes;
    Adap_Entraineur adapter;
    ListView lvs;
    FloatingActionButton add_ent_btn;
    android.widget.SearchView searchbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_entraineur);
        add_ent_btn = findViewById(R.id.action_add);
        lvs= findViewById(R.id.lvs_entrains);
        searchbar = findViewById(R.id.searchbar_ent);
        aes=new ArrayList<>();
        adapter=new Adap_Entraineur(ListEntraineurActivity.this,R.layout.model_item_entraineur,aes);
        lvs.setAdapter(adapter);

        Toast.makeText(ListEntraineurActivity.this,"chargement en cours...",Toast.LENGTH_LONG).show();
        GetAllEntraineurs seances_task=new GetAllEntraineurs();
        seances_task.execute("https://isgamobileserver.000webhostapp.com/GetAllEntraineurs.php");

        add_ent_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent_add = new Intent(ListEntraineurActivity.this, AddEntraineurActivity.class);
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
                ArrayList<Entraineur> fil_aes=new ArrayList<>();

                if(newText.equals("")){
                    GetAllEntraineurs seances_task=new GetAllEntraineurs();
                    seances_task.execute("https://isgamobileserver.000webhostapp.com/GetAllEntraineurs.php");
                }

                for(Entraineur entraineur:aes){
                    if(String.valueOf(entraineur.getId()).contains(newText) || entraineur.getNom().contains(newText) || entraineur.getPrenom().contains(newText)){
                        fil_aes.add(entraineur);
                    }
                }

                adapter.clear();
                adapter.addAll(fil_aes);
                adapter.notifyDataSetChanged();
                return true;
            }
        });

        lvs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent edit_intent=new Intent(ListEntraineurActivity.this, EditEntraineurActivity.class);
                Bundle bundle=new Bundle();
                bundle.putSerializable("entraineur",(Entraineur)lvs.getItemAtPosition(position));
                edit_intent.putExtras(bundle);
                startActivity(edit_intent);
            }
        });
    }

    class GetAllEntraineurs extends AsyncTask<String,Void,String> {


        public GetAllEntraineurs() {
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
            aes.clear();
            adapter.notifyDataSetChanged();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(ListEntraineurActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }else {
                 try {
                   JSONArray tous_arg = new JSONArray(s);
                    for (int i = 0; i < tous_arg.length(); i++) {
                        JSONObject obj = tous_arg.getJSONObject(i);
                        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                        Date d1 = df.parse(obj.getString("date_naissance"));
                        aes.add(new Entraineur(obj.getInt("id"),obj.getString("nom"),obj.getString("prenom"),
                                d1,obj.getDouble("salaire")));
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
