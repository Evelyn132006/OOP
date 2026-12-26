package model;

import exceptions.DateInvalideException;

public class Sala {
    private String cod;
    private int capacitate;
    private String tip;

    public Sala(String cod, int capacitate, String tip) throws DateInvalideException {
        if (cod == null || cod.trim().isEmpty()) {
            throw new DateInvalideException("Codul salii nu poate fi gol.");
        }
        this.cod = cod.trim().toUpperCase();
        setCapacitate(capacitate);
        setTip(tip);
    }

    public Sala(String cod, String tip) throws DateInvalideException {
        this(cod, 40, tip);
    }

    public String getCod() {
        return cod;
    }

    public int getCapacitate() {
        return capacitate;
    }

    public void setCapacitate(int capacitate) throws DateInvalideException {
        if (capacitate <= 0 || capacitate > 40) {
            throw new DateInvalideException("Capacitatea salii trebuie sa fie intre 1 si 40.");
        }
        this.capacitate = capacitate;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) throws DateInvalideException {
        if (tip == null || tip.trim().isEmpty()) {
            throw new DateInvalideException("Tipul salii nu poate fi gol.");
        }
        this.tip = tip.trim();
    }

    @Override
    public String toString() {
        return cod + " (" + tip + ", " + capacitate + " locuri)";
    }
}