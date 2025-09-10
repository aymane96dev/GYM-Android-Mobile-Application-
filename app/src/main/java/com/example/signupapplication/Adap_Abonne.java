package com.example.signupapplication;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.signupapplication.entities.Abonnement;
import com.example.signupapplication.entities.Entraineur;

import java.text.DateFormat;
import java.util.ArrayList;

public class Adap_Abonne extends ArrayAdapter<Abonnement> {

    int res;
    Context ctx;
    ArrayList<Abonnement> abs;

    public Adap_Abonne(@NonNull Context context, int resource, @NonNull ArrayList<Abonnement> objects) {
        super(context, resource, objects);
        this.res=resource;
        this.ctx=context;
        this.abs=objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = ((Activity) ctx).getLayoutInflater();
        View view=inflater.inflate(res,parent,false);
        TextView txt_duree= view.findViewById(R.id.txt_duree);
        TextView txt_date_debut= view.findViewById(R.id.txt_datedbt);
        TextView txt_tarif = view.findViewById(R.id.txt_tarif);
        ImageView imageview= view.findViewById(R.id.imagegym);

        Abonnement abonnement = abs.get(position);
        txt_duree.setText("durée de l'abonnement : "+abonnement.getDuree());
        txt_date_debut.setText("la date de début : "+DateFormat.getDateInstance().format(abonnement.getDateDebut()));
        txt_tarif.setText("le tarif d'abonnement : "+String.valueOf(abonnement.getTarif()));
        return view;
    }

}
