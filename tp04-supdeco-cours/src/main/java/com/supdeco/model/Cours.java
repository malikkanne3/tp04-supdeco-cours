package com.supdeco.model;

import java.io.Serializable;

/** Modèle : un cours de Supdeco. */
public class Cours implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;            // 0 = pas encore enregistré
    private String code;
    private String intitule;
    private int credits;
    private String enseignant;

    public Cours() {
    }

    public Cours(int id, String code, String intitule, int credits, String enseignant) {
        this.id = id;
        this.code = code;
        this.intitule = intitule;
        this.credits = credits;
        this.enseignant = enseignant;
    }

    /** Constructeur de copie (le DAO ne partage jamais ses objets internes). */
    public Cours(Cours autre) {
        this(autre.id, autre.code, autre.intitule, autre.credits, autre.enseignant);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getIntitule() { return intitule; }
    public void setIntitule(String intitule) { this.intitule = intitule; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public String getEnseignant() { return enseignant; }
    public void setEnseignant(String enseignant) { this.enseignant = enseignant; }

    @Override
    public String toString() {
        return code + " - " + intitule + " (" + credits + " crédits, " + enseignant + ")";
    }
}
