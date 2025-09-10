package com.example.signupapplication.entities;

import java.io.Serializable;
import java.util.Date;

public class Adherent implements Serializable {

    private int id;
    private String nom;
    private String prenom;
    private String adresse;
    private String ville;
    private Date date_naissance;

    public Adherent() {
    }

    public Adherent(String nom, String prenom, String adresse, String ville, Date date_naissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.ville = ville;
        this.date_naissance = date_naissance;
    }

    public Adherent(int id, String nom, String prenom, String adresse, String ville, Date date_naissance) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.ville = ville;
        this.date_naissance = date_naissance;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getVille() {
        return ville;
    }

    public Date getDate_naissance() {
        return date_naissance;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setDate_naissance(Date date_naissance) {
        this.date_naissance = date_naissance;
    }
}
