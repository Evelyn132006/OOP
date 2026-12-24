package model;

import exceptions.DateInvalideException;

import java.util.ArrayList;
import java.util.List;

public class Clasa implements Evaluabil {
    private String nume;
    private Profesor diriginte;
    private List<Elev> elevi;

    public Clasa(String nume, Profesor diriginte) throws DateInvalideException {
        if (nume == null || nume.trim().isEmpty()) {
            throw new DateInvalideException("Numele clasei nu poate fi gol.");
        }
        this.nume = nume.trim().toUpperCase();
        setDiriginte(diriginte);
        this.elevi = new ArrayList<>();
    }

    public String getNume() {
        return nume;
    }

    public Profesor getDiriginte() {
        return diriginte;
    }

    public void setDiriginte(Profesor diriginte) throws DateInvalideException {
        if (diriginte == null) {
            throw new DateInvalideException("Clasa trebuie sa aiba un diriginte.");
        }
        this.diriginte = diriginte;
    }

    public List<Elev> getElevi() {
        return new ArrayList<>(elevi);
    }

    public int getNumarElevi() {
        return elevi.size();
    }

    public void adaugaElev(Elev elev) throws DateInvalideException {
        if (elev == null) {
            throw new DateInvalideException("Elevul nu poate fi gol.");
        }
        for (Elev existent : elevi) {
            if (existent.getId() == elev.getId()) {
                throw new DateInvalideException("Elevul cu ID-ul " + elev.getId() + " este deja in clasa " + nume + ".");
            }
        }
        elev.setClasa(this.nume);
        elevi.add(elev);
    }

    public boolean eliminaElev(int idElev) {
        for (int i = 0; i < elevi.size(); i++) {
            if (elevi.get(i).getId() == idElev) {
                elevi.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public double calculeazaMedia() {
        double suma = 0.0;
        int eleviCuNote = 0;
        for (Elev e : elevi) {
            double medieElev = e.calculeazaMedia();
            if (medieElev > 0.0) {
                suma += medieElev;
                eleviCuNote++;
            }
        }
        if (eleviCuNote == 0) {
            return 0.0;
        }
        return suma / eleviCuNote;
    }

    @Override
    public String obtineCalificativ() {
        double medie = calculeazaMedia();
        if (medie == 0.0) {
            return "Fara note";
        } else if (medie < 5.0) {
            return "Slab";
        } else if (medie < 7.0) {
            return "Suficient";
        } else if (medie < 9.0) {
            return "Bine";
        } else {
            return "Foarte bine";
        }
    }

    @Override
    public String toString() {
        return "Clasa " + nume + " | Diriginte: " + diriginte.getNume() + " " + diriginte.getPrenume() + " | Elevi: " + elevi.size() + " | Medie clasa: " + String.format("%.2f", calculeazaMedia()) + " (" + obtineCalificativ() + ")";
    }
}