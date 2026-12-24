package model;

import exceptions.DateInvalideException;

public class Materie{
    private String cod;
    private String nume;
    private int orePeSaptamana;

    public Materie(String cod, String nume, int orePeSaptamana) throws DateInvalideException{
        if(cod==null || cod.trim().isEmpty())
            throw new DateInvalideException("Codul materiei nu poate fi gol.");
        this.cod=cod.trim().toUpperCase();;
        setNume(nume);
        setOrePeSaptamana(orePeSaptamana);
    }

    public String getCod(){
        return cod;
    }

    public String getNume(){
        return nume;
    }

    public void setNume(String nume) throws DateInvalideException{
        if(nume==null || nume.trim().isEmpty())
            throw new DateInvalideException("Numele materiei nu poate fi gol.");
        this.nume=nume.trim();
    }

    public int getOrePeSaptamana(){
        return orePeSaptamana;
    }

    public void setOrePeSaptamana(int orePeSaptamana) throws DateInvalideException{
        if (orePeSaptamana <= 0 || orePeSaptamana > 10) {
            throw new DateInvalideException("Numarul de ore pe saptamana trebuie sa fie intre 1 si 10.");
        }
        this.orePeSaptamana = orePeSaptamana;
    }

    @Override
    public String toString(){
        return cod + " - " + nume + " (" + orePeSaptamana + " ore/sapt.)";
    }
}
