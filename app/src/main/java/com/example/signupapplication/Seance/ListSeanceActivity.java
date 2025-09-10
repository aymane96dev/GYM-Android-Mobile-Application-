package com.example.signupapplication.Seance;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import com.example.signupapplication.Adap_Seance;
import com.example.signupapplication.R;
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

public class ListSeanceActivity extends AppCompatActivity {

    ArrayList<Seance> ars;
    Adap_Seance adapter;
    ListView lvs;
    FloatingActionButton FloatBtnAdd;
    android.widget.SearchView searchbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seance_list);
        FloatBtnAdd = findViewById(R.id.action_add);
        lvs = findViewById(R.id.lvs);
        searchbar= findViewById(R.id.searchbar);
        ars=new ArrayList<Seance>();
        adapter=new Adap_Seance(this,R.layout.model_item,ars);
        lvs.setAdapter(adapter);

        Toast.makeText(ListSeanceActivity.this,"chargement en cours...",Toast.LENGTH_LONG).show();
        GetAllSeances seances_task=new GetAllSeances();
        seances_task.execute("https://isgamobileserver.000webhostapp.com/GetAllSeances.php");

        FloatBtnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent_add = new Intent(ListSeanceActivity.this,AddSeanceActivity.class);
                startActivity(intent_add);
            }
        });

        lvs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent edit_intent=new Intent(ListSeanceActivity.this, Edit_Seance.class);
                Bundle bundle=new Bundle();
                bundle.putSerializable("seance",(Seance)lvs.getItemAtPosition(position));
                edit_intent.putExtras(bundle);
                startActivity(edit_intent);
            }
        });

        searchbar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                ArrayList<Seance> fil_ars=new ArrayList<>();

                if(newText.equals("")){
                    GetAllSeances seances_task=new GetAllSeances();
                    seances_task.execute("https://isgamobileserver.000webhostapp.com/GetAllSeances.php");
                }

                for(Seance seance:ars){
                    if(String.valueOf(seance.getId()).contains(newText) || seance.getDate().toString().contains(newText) || seance.getHrDebut().toString().contains(newText)){
                        fil_ars.add(seance);
                    }
                }

                adapter.clear();
                adapter.addAll(fil_ars);
                adapter.notifyDataSetChanged();
                return true;
            }
        });


    }


    class GetAllSeances extends AsyncTask<String,Void,String>{


        public GetAllSeances() {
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
            ars.clear();
            adapter.notifyDataSetChanged();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(ListSeanceActivity.this, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Oops...")
                        .setContentText("vous n'êtes pas connectés à internet !")
                        .show();
            }else {
                 try {
                   JSONArray tous_arg = new JSONArray(s);
                    for (int i = 0; i < tous_arg.length(); i++) {
                        JSONObject obj = tous_arg.getJSONObject(i);
                        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                        SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
                        SimpleDateFormat df2 = new SimpleDateFormat("HH:mm:ss");
                        Date d1 = df.parse(obj.getString("date"));
                        Date d2 = df1.parse(obj.getString("heure_debut"));
                        Date d3 = df2.parse(obj.getString("heure_fin"));
                        ars.add(new Seance(obj.getInt("id"), obj.getString("type_activite"),
                                d1,d2,d3,obj.getInt("entraineur")));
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
