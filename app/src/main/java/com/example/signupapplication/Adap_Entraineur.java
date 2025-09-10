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
import com.example.signupapplication.entities.Entraineur;

import java.util.ArrayList;

public class Adap_Entraineur extends ArrayAdapter<Entraineur> {

    int res;
    Context ctx;
    ArrayList<Entraineur> ars;

    public Adap_Entraineur(@NonNull Context context, int resource, @NonNull ArrayList<Entraineur> objects) {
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
        ImageView imageview= view.findViewById(R.id.imagegym);

        Entraineur entraineur = ars.get(position);
        txt_id.setText("id : "+String.valueOf(entraineur.getId()));
        txt_nom.setText("Nom de l'adhérent : "+entraineur.getNom());
        txt_prenom.setText("Prénom de l'adhérent : "+entraineur.getPrenom());
        return view;
    }

}
