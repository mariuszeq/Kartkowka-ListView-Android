package com.example.myapplication;

public class GraKomputerowa {
    private String nazwa;
    private int pegi;
    private String platforma;
    private boolean czyPrzemoc;
    private double cena;

    public GraKomputerowa(String nazwa, int pegi, String platforma, boolean czyPrzemoc, double cena) {
        this.nazwa = nazwa;
        this.pegi = pegi;
        this.platforma = platforma;
        this.czyPrzemoc = czyPrzemoc;
        this.cena = cena;
    }

    @Override
    public String toString() {
        return "GraKomputerowa{" +
                "nazwa='" + nazwa + '\'' +
                ", pegi=" + pegi +
                ", platforma='" + platforma + '\'' +
                ", czyPrzemoc=" + czyPrzemoc +
                ", cena=" + cena +
                '}';
    }


    public String getPlatforma() {
        return platforma;
    }

    public void setPlatforma(String platforma) {
        this.platforma = platforma;
    }

    public int getPegi() {
        return pegi;
    }

    public void setPegi(int pegi) {
        this.pegi = pegi;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public boolean isCzyPrzemoc() {
        return czyPrzemoc;
    }

    public void setCzyPrzemoc(boolean czyPrzemoc) {
        this.czyPrzemoc = czyPrzemoc;
    }
}
