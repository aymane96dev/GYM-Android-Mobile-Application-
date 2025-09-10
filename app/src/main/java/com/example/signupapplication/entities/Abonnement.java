package com.example.signupapplication.entities;

import java.io.Serializable;
import java.util.Date;

public class Abonnement implements Serializable {

    private int id;
    private String duree;
    private Date dateDebut;
    private Date dateFin;
    private Double tarif;
    private int id_adherent;

    public Abonnement() {
    }

    public Abonnement(String duree, Date dateDebut, Date dateFin, Double tarif,int id_adherent) {
        this.duree = duree;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.tarif = tarif;
        this.id_adherent = id_adherent;
    }

    public Abonnement(int id, String duree, Date dateDebut, Date dateFin, Double tarif, int id_adherent) {
        this.id = id;
        this.duree = duree;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.tarif = tarif;
        this.id_adherent = id_adherent;
    }

    public int getId() {
        return id;
    }

    public String getDuree() {
        return duree;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public Double getTarif() {
        return tarif;
    }

    public int getId_adherent() {
        return id_adherent;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public void setTarif(Double tarif) {
        this.tarif = tarif;
    }

    public void setId_adherent(int id_adherent) {
        this.id_adherent = id_adherent;
    }

    @Override
    public String toString() {
        return "Abonnement{" +
                "id=" + id +
                ", duree='" + duree + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", tarif=" + tarif +
                ", id_adherent=" + id_adherent +
                '}';
    }
}
