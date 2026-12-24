package model;

import exceptions.DateInvalideException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Elev extends Persoana implements Evaluabil {
    private String clasa;
    private Map<String, SituatieMaterie> situatiiMaterii;
    private List<Absenta> absente;

    public Elev(int id, String nume, String prenume, String email, String clasa)
            throws DateInvalideException {
        super(id, nume, prenume, email);
        setClasa(clasa);
        this.situatiiMaterii = new TreeMap<>();
        this.absente = new ArrayList<>();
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

    public void adaugaNota(Materie materie, Nota nota) throws DateInvalideException {
        if (materie == null) {
            throw new DateInvalideException("Materia nu poate fi goala.");
        }
        if (nota == null) {
            throw new DateInvalideException("Nota nu poate fi goala.");
        }
        String cod = materie.getCod();
        SituatieMaterie situatie = situatiiMaterii.get(cod);
        if (situatie == null) {
            situatie = new SituatieMaterie(materie);
            situatiiMaterii.put(cod, situatie);
        }
        situatie.adaugaNota(nota);
    }

    public void adaugaAbsenta(Absenta absenta) throws DateInvalideException {
        if (absenta == null) {
            throw new DateInvalideException("Absenta nu poate fi goala.");
        }
        absente.add(absenta);
    }

    public List<SituatieMaterie> getSituatiiMaterii() {
        return new ArrayList<>(situatiiMaterii.values());
    }

    public List<Absenta> getAbsente() {
        return new ArrayList<>(absente);
    }

    public int getNumarAbsenteNemotivate() {
        int contor = 0;
        for (Absenta a : absente) {
            if (!a.isMotivata()) {
                contor++;
            }
        }
        return contor;
    }

    @Override
    public double calculeazaMedia() {
        double sumaMedii = 0.0;
        int materiiCuNote = 0;
        for (SituatieMaterie s : situatiiMaterii.values()) {
            if (!s.getNote().isEmpty()) {
                sumaMedii += s.calculeazaMedia();
                materiiCuNote++;
            }
        }
        if (materiiCuNote == 0) {
            return 0.0;
        }
        return sumaMedii / materiiCuNote;
    }

    @Override
    public String obtineCalificativ() {
        double medie = calculeazaMedia();
        if (medie == 0.0) {
            return "Fara note";
        } else if (medie < 5.0) {
            return "Corigent";
        } else if (medie < 7.0) {
            return "Suficient";
        } else if (medie < 9.0) {
            return "Bine";
        } else {
            return "Foarte bine";
        }
    }

    @Override
    public String getRol() {
        return "Elev";
    }

    @Override
    public String toString() {
        return super.toString() + " - clasa " + clasa + " | medie generala: " + String.format("%.2f", calculeazaMedia()) + " (" + obtineCalificativ() + ")" + " | absente nemotivate: " + getNumarAbsenteNemotivate();
    }
}