package com.example.signupapplication.Adherent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import com.example.signupapplication.Adap_Adherent;
import com.example.signupapplication.AddAdherentActivity;
import com.example.signupapplication.EditAdherentActivity;
import com.example.signupapplication.R;
import com.example.signupapplication.Seance.AddSeanceActivity;
import com.example.signupapplication.Seance.Edit_Seance;
import com.example.signupapplication.Seance.ListSeanceActivity;
import com.example.signupapplication.entities.Adherent;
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

public class ListAdherentActivity extends AppCompatActivity {

    FloatingActionButton btn_add;
    ArrayList<Adherent> adhs;
    Adap_Adherent adh_adap;
    ListView lv_adhs;
    android.widget.SearchView searchbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_adherent);
        btn_add = findViewById(R.id.action_add);
        searchbar = findViewById(R.id.searchbar_adh);
        adhs=new ArrayList<>();
        adh_adap=new Adap_Adherent(ListAdherentActivity.this,R.layout.model_item_adherent,adhs);
        lv_adhs= findViewById(R.id.lvs_adhs);
        lv_adhs.setAdapter(adh_adap);

        Toast.makeText(ListAdherentActivity.this,"chargement en cours...",Toast.LENGTH_LONG).show();
        GetAllAdherents adherent_task=new GetAllAdherents();
        adherent_task.execute("https://isgamobileserver.000webhostapp.com/GetAllAdherents.php");

        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent_add = new Intent(ListAdherentActivity.this, AddAdherentActivity.class);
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
                ArrayList<Adherent> fil_adhs=new ArrayList<>();

                if(newText.equals("")){
                    GetAllAdherents adherent_task=new GetAllAdherents();
                    adherent_task.execute("https://isgamobileserver.000webhostapp.com/GetAllAdherents.php");
                }

                for(Adherent adherent:adhs){
                    if(String.valueOf(adherent.getId()).contains(newText) || adherent.getNom().contains(newText) || adherent.getPrenom().contains(newText) ){
                        fil_adhs.add(adherent);
                    }
                }

                adh_adap.clear();
                adh_adap.addAll(fil_adhs);
                adh_adap.notifyDataSetChanged();
                return true;
            }
        });

        lv_adhs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent edit_intent=new Intent(ListAdherentActivity.this, EditAdherentActivity.class);
                Bundle bundle=new Bundle();
                bundle.putSerializable("adherent",(Adherent)lv_adhs.getItemAtPosition(position));
                edit_intent.putExtras(bundle);
                startActivity(edit_intent);
            }
        });
    }

    class GetAllAdherents extends AsyncTask<String,Void,String> {


        public GetAllAdherents() {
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
            adhs.clear();
            adh_adap.notifyDataSetChanged();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            if( s == null){
                new SweetAlertDialog(ListAdherentActivity.this, SweetAlertDialog.ERROR_TYPE)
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
                        adhs.add(new Adherent(obj.getInt("id"),obj.getString("nom"), obj.getString("prenom")
                                ,obj.getString("adresse"),obj.getString("ville"),d1));
                    }
                    adh_adap.notifyDataSetChanged();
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
