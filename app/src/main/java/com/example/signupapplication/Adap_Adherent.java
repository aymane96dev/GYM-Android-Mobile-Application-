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

import com.example.signupapplication.entities.Adherent;
import com.example.signupapplication.entities.Seance;

import java.text.DateFormat;
import java.util.ArrayList;

public class Adap_Adherent extends ArrayAdapter<Adherent> {

    int res;
    Context ctx;
    ArrayList<Adherent> ars;

    public Adap_Adherent(@NonNull Context context, int resource, @NonNull ArrayList<Adherent> objects) {
        super(context, resource, objects);
        this.res=resource;
        this.ctx=context;
        this.ars=objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = ((Activity) ctx).getLayoutInflater();
        View view=inflater.inflate(res,parent,false);
        TextView txt_id= view.findViewById(R.id.txt_id);
        TextView txt_nom= view.findViewById(R.id.txt_nom);
        TextView txt_prenom = view.findViewById(R.id.txt_prenom);
        ImageView imageview= view.findViewById(R.id.imageView);

        Adherent adherent = ars.get(position);
        txt_id.setText("id : "+String.valueOf(adherent.getId()));
        txt_nom.setText("Nom de l'adhérent : "+adherent.getNom());
        txt_prenom.setText("Prénom de l'adhérent : "+adherent.getPrenom());
        return view;
    }

}
