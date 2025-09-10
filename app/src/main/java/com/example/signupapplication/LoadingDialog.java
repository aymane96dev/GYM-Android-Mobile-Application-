package com.example.signupapplication;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;

public class LoadingDialog {

    private Activity myactivity;
    private AlertDialog dialog;


    public LoadingDialog(Activity myactivity) {
        this.myactivity = myactivity;
    }

    public void startloadingdialog(){
        AlertDialog.Builder builder= new AlertDialog.Builder(myactivity);
        LayoutInflater inflater= myactivity.getLayoutInflater();
        builder.setView(inflater.inflate(R.layout.custom_loading,null));
        builder.setCancelable(false);

        dialog = builder.create();
        dialog.show();
    }

    public void dismiss(){
        dialog.dismiss();
    }
}
