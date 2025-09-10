package com.example.signupapplication.entities;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

public class Seance implements Serializable {

    private int id;
    private String typeActivite;
    private Date date;
    private Date hrDebut;
    private Date hrFin;
    private int entraineur;

    public Seance() {
    }

    public Seance(String typeActivite, Date date, Date hrDebut, Date hrFin, int entraineur) {
        this.typeActivite = typeActivite;
        this.date = date;
        this.hrDebut = hrDebut;
        this.hrFin = hrFin;
        this.entraineur = entraineur;
    }

    public Seance(int id,String typeActivite, Date date, Date hrDebut, Date hrFin, int entraineur) {
        this.id = id;
        this.typeActivite = typeActivite;
        this.date = date;
        this.hrDebut = hrDebut;
        this.hrFin = hrFin;
        this.entraineur = entraineur;
    }

    public int getId() {
        return id;
    }

    public String getTypeActivite() {
        return typeActivite;
    }

    public Date getHrDebut() {
        return hrDebut;
    }

    public Date getHrFin() {
        return hrFin;
    }

    public int getEntraineur() {
        return entraineur;
    }

    public Date getDate() {
        return date;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setTypeActivite(String typeActivite) {
        this.typeActivite = typeActivite;
    }

    public void setHrDebut(Date hrDebut) {
        this.hrDebut = hrDebut;
    }

    public void setHrFin(Date hrFin) {
        this.hrFin = hrFin;
    }

    public void setEntraineur(int entraineur) {
        this.entraineur = entraineur;
    }

    @Override
    public String toString() {
        return "Seance{" +
                "id=" + id +
                ", typeActivite='" + typeActivite + '\'' +
                ", date=" + date +
                ", hrDebut=" + hrDebut +
                ", hrFin=" + hrFin +
                ", entraineur='" + entraineur + '\'' +
                '}';
    }
}
