package com.example.signupapplication.entities;

import java.io.Serializable;
import java.util.Date;

public class Entraineur implements Serializable {

    private int id;
    private String nom;
    private String prenom;
    private Date date_naissance;
    private Double salaire;

    public Entraineur() {
    }

    public Entraineur(String nom, String prenom, Date date_naissance, Double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.date_naissance = date_naissance;
        this.salaire = salaire;
    }

    public Entraineur(int id, String nom, String prenom, Date date_naissance, Double salaire) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.date_naissance = date_naissance;
        this.salaire = salaire;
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

    public Date getDate_naissance() {
        return date_naissance;
    }

    public Double getSalaire() {
        return salaire;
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

    public void setDate_naissance(Date date_naissance) {
        this.date_naissance = date_naissance;
    }

    public void setSalaire(Double salaire) {
        this.salaire = salaire;
    }
}
