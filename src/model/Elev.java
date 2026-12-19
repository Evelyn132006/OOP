package model;

import exceptions.DateInvalideException;

public class Elev extends Persoana {
    private String clasa;

    public Elev(int id, String nume, String prenume, String email, String clasa)
            throws DateInvalideException {
        super(id, nume, prenume, email);
        setClasa(clasa);
    }

    public String getClasa() {
        return clasa;
    }

    public void setClasa(String clasa) throws DateInvalideException {
        if (clasa == null || clasa.trim().isEmpty()) {
            throw new DateInvalideException("Clasa nu poate fi goala.");
        }
        this.clasa = clasa.trim();
    }

    @Override
    public String getRol() {
        return "Elev";
    }

    @Override
    public String toString() {
        return super.toString() + " - clasa " + clasa;
    }
}