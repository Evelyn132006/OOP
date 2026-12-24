package model;

import exceptions.DateInvalideException;

public class Profesor extends Persoana{
    private String specializare;
    public Profesor(int id, String nume, String prenume, String email, String specializare) throws DateInvalideException {
        super(id,nume,prenume,email);
        setSpecializare(specializare);
    }

    public String getSpecializare(){
        return specializare;
    }

    public void setSpecializare(String specializare) throws DateInvalideException{
        if(specializare==null || specializare.trim().isEmpty())
            throw new DateInvalideException("Specializrea nu poate fi goala.");
        this.specializare=specializare.trim();
    }

    @Override
    public String getRol(){
        return "Profesor";
    }

    @Override
    public String toString(){
        return super.toString() + " - specializare " + specializare;
    }
}

