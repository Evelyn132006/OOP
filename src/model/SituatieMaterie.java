package model;

import exceptions.DateInvalideException;

import java.util.ArrayList;
import java.util.List;

public class SituatieMaterie implements Evaluabil {
    private Materie materie;
    private List<Nota> note;

    public SituatieMaterie(Materie materie) throws DateInvalideException {
        if (materie == null) {
            throw new DateInvalideException("Materia nu poate fi goala.");
        }
        this.materie = materie;
        this.note = new ArrayList<>();
    }

    public Materie getMaterie() {
        return materie;
    }

    public List<Nota> getNote() {
        return new ArrayList<>(note);
    }

    public void adaugaNota(Nota nota) throws DateInvalideException {
        if (nota == null) {
            throw new DateInvalideException("Nota nu poate fi goala.");
        }
        note.add(nota);
    }

    @Override
    public double calculeazaMedia() {
        if (note.isEmpty()) {
            return 0.0;
        }
        int suma = 0;
        for (Nota n : note) {
            suma += n.getValoare();
        }
        return (double) suma / note.size();
    }

    @Override
    public String obtineCalificativ() {
        if (note.isEmpty()) {
            return "Fara note";
        }
        double medie = calculeazaMedia();
        if (medie < 5.0) {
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
    public String toString() {
        return materie.getNume() + " | note: " + note + " | medie: " + String.format("%.2f", calculeazaMedia()) + " (" + obtineCalificativ() + ")";
    }
}