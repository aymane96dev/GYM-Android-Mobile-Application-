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
import com.example.signupapplication.entities.Materiel;

import java.text.DateFormat;
import java.util.ArrayList;

public class Adap_Materiel extends ArrayAdapter<Materiel> {

    int res;
    Context ctx;
    ArrayList<Materiel> ams;

    public Adap_Materiel(@NonNull Context context, int resource, @NonNull ArrayList<Materiel> objects) {
        super(context, resource, objects);
        this.res=resource;
        this.ctx=context;
        this.ams=objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = ((Activity) ctx).getLayoutInflater();
        View view=inflater.inflate(res,parent,false);
        TextView txt_id = view.findViewById(R.id.txt_id_mat);
        TextView txt_nom= view.findViewById(R.id.txt_nom_mat);
        TextView txt_qte= view.findViewById(R.id.txt_qte_mat);
        ImageView imageview= view.findViewById(R.id.imagegym);

        Materiel materiel = ams.get(position);
        txt_id.setText("id de matériel : "+String.valueOf(materiel.getId()));
        txt_nom.setText("le nom de matériel : "+materiel.getNom());
        txt_qte.setText("la quantité : "+String.valueOf(materiel.getQte()));
        return view;
    }

}
