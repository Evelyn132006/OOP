package model;

import exceptions.DateInvalideException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Orar {
    private List<OraCurs> ore;

    public Orar() {
        this.ore = new ArrayList<>();
    }

    public void adaugaOra(OraCurs oraNoua) throws DateInvalideException {
        if (oraNoua == null) {
            throw new DateInvalideException("Ora de curs nu poate fi goala.");
        }
        for (OraCurs existenta : ore) {
            if (existenta.seSuprapuneCaTimp(oraNoua)) {
                if (existenta.getSala().getCod().equalsIgnoreCase(oraNoua.getSala().getCod())) {
                    throw new DateInvalideException("Conflict de orar: sala " + oraNoua.getSala().getCod() + " este deja ocupata " + oraNoua.getZi() + " (" + existenta.getOraStart() + ":00-" + existenta.getOraSfarsit() + ":00).");
                }
                if (existenta.getProfesor().getId() == oraNoua.getProfesor().getId()) {
                    throw new DateInvalideException("Conflict de orar: profesorul " + oraNoua.getProfesor().getNume() + " " + oraNoua.getProfesor().getPrenume() + " are deja ora in acest interval.");
                }
                if (existenta.getClasa().equalsIgnoreCase(oraNoua.getClasa())) {
                    throw new DateInvalideException("Conflict de orar: clasa " + oraNoua.getClasa() + " are deja ora in acest interval.");
                }
            }
        }
        ore.add(oraNoua);
        // Sortare dupa doua criterii: ziua saptamanii (Luni-Vineri), apoi ora de inceput(la linia asta am folosit ai, nu am stiut exact cum sa sortez)
        ore.sort(Comparator.comparingInt(OraCurs::getOrdineZi).thenComparingInt(OraCurs::getOraStart));
    }

    public List<OraCurs> getOre() {
        return new ArrayList<>(ore);
    }

    public List<OraCurs> getOrePentruClasa(String clasa) {
        List<OraCurs> rezultat = new ArrayList<>();
        if (clasa == null || clasa.trim().isEmpty()) {
            return rezultat;
        }
        String tinta = clasa.trim();
        for (OraCurs o : ore) {
            if (o.getClasa().equalsIgnoreCase(tinta)) {
                rezultat.add(o);
            }
        }
        return rezultat;
    }

    public List<OraCurs> getOrePentruProfesor(int idProfesor) {
        List<OraCurs> rezultat = new ArrayList<>();
        for (OraCurs o : ore) {
            if (o.getProfesor().getId() == idProfesor) {
                rezultat.add(o);
            }
        }
        return rezultat;
    }
}