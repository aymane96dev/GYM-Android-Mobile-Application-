package com.example.signupapplication;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.signupapplication.entities.Seance;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Adap_Seance extends ArrayAdapter<Seance> {

    int res;
    Context ctx;
    ArrayList<Seance> ars;

    public Adap_Seance(@NonNull Context context, int resource, @NonNull ArrayList<Seance> objects) {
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
        TextView txt_date= view.findViewById(R.id.txt_date);
        TextView txt_hrdebut = view.findViewById(R.id.txt_hrdebut);
        ImageView imageview= view.findViewById(R.id.imageView);

        Seance seance = ars.get(position);
        txt_id.setText("id : "+String.valueOf(seance.getId()));
        txt_date.setText("date : "+DateFormat.getDateInstance().format(seance.getDate()));
        txt_hrdebut.setText("heure de début : "+DateFormat.getTimeInstance().format(seance.getHrDebut()));
        return view;
    }

}
