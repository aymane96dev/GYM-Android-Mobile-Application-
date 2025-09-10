package com.example.signupapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.signupapplication.Adherent.ListAdherentActivity;
import com.example.signupapplication.Seance.ListSeanceActivity;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class HomeActivity extends AppCompatActivity {

    Button btn_logout;
    CardView card_out,card_seance,card_adherent,card_entraineur,card_abonne,card_materiel;
    SessionManager sessionmanager;
    TextView name;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        card_out = findViewById(R.id.card_out);
        card_seance = findViewById(R.id.card_seance);
        sessionmanager = new SessionManager(HomeActivity.this);
        name= findViewById(R.id.name);
        card_adherent = findViewById(R.id.card_adherent);
        card_entraineur = findViewById(R.id.entraineur);
        card_abonne = findViewById(R.id.card_abonne);
        card_materiel = findViewById(R.id.card_materiel);

        String username= sessionmanager.getName();
        name.setText(username);
        card_out.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SweetAlertDialog(HomeActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Êtes-vous sûr?")
                        .setContentText("Voulez-vous se déconnecter")
                        .setConfirmText("Confirmer")
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sessionmanager.setLogin(false);
                                Intent OutIntent= new Intent(HomeActivity.this,LoginActivity.class);
                                startActivity(OutIntent);
                                finish();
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
        card_seance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             Intent seance_intent=new Intent(HomeActivity.this, ListSeanceActivity.class);
             startActivity(seance_intent);
            }
        });
        card_adherent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent adherent_intent=new Intent(HomeActivity.this, ListAdherentActivity.class);
                startActivity(adherent_intent);
            }
        });
        card_entraineur.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent entraineur_intent=new Intent(HomeActivity.this, ListEntraineurActivity.class);
                startActivity(entraineur_intent);
            }
        });
        card_abonne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent abonnement_intent=new Intent(HomeActivity.this, ListAbonneActivity.class);
                startActivity(abonnement_intent);
            }
        });
        card_materiel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent materiel_intent=new Intent(HomeActivity.this, ListMaterielActivity.class);
                startActivity(materiel_intent);
            }
        });
    }

}
