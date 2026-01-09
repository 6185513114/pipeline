package com.example.demo;

public class Employe {
    private String nom;
    private float salaire;

    public Employe() {}
    public Employe(String nom, float salaire) {
        this.nom = nom; this.salaire = salaire;
    }

    public String getNom(){ return nom; }
    public void setNom(String nom){ this.nom = nom; }

    public float getSalaire(){ return salaire; }
    public void setSalaire(float salaire){
        if (salaire < 0) throw new IllegalArgumentException("Salaire négatif interdit");
        this.salaire = salaire;
    }
}