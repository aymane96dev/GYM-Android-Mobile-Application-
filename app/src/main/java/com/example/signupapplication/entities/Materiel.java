package com.example.signupapplication.entities;

import java.io.Serializable;
import java.util.Date;

public class Materiel implements Serializable {

    private int id;
    private String nom;
    private int qte;
    private int dispo;

    public Materiel() {
    }

    public Materiel(int id, String nom, int qte, int dispo) {
        this.id = id;
        this.nom = nom;
        this.qte = qte;
        this.dispo = dispo;
    }

    public Materiel(String nom, int qte, int dispo) {
        this.nom = nom;
        this.qte = qte;
        this.dispo = dispo;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getQte() {
        return qte;
    }

    public int getDispo() {
        return dispo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public void setDispo(int dispo) {
        this.dispo = dispo;
    }
}
