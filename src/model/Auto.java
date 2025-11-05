package model;

public class Auto {
    //dodaj 2 varijable
    //kreirati konstruktor, gettere, settere i metodu za ispis podataka
    //u glavnoj klasi Main, kreirati 2 objekta i ispisati podatke i promijeniti jedan od podataka te ponovno upisati
    private String automobil;
    private int godinaProizvodnje;

    public Auto(String automobil, int godinaProizvodnje) {
        this.automobil = automobil;
        this.godinaProizvodnje = godinaProizvodnje;
    }


    public void prikazPodataka() {
        System.out.println("Marka automobila je: " + automobil + ", a godina proizvodnje je: " + godinaProizvodnje);
    }

    public String getAutomobil() {
        return automobil;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setAutomobil(String automobil) {
        this.automobil = automobil;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
        System.out.println("Unijeli ste novu godinu proizvodnje: " + godinaProizvodnje);
    }
}
