package model;

import exceptions.DateInvalideException;

import java.time.LocalDate;

public class Absenta {
    private Materie materie;
    private LocalDate data;
    private boolean motivata;

    public Absenta(Materie materie, LocalDate data) throws DateInvalideException {
        if (materie == null) {
            throw new DateInvalideException("Materia absentei nu poate fi goala.");
        }
        if (data == null) {
            throw new DateInvalideException("Data absentei nu poate fi goala.");
        }
        this.materie = materie;
        this.data = data;
        this.motivata = false;
    }

    public Materie getMaterie() {
        return materie;
    }

    public LocalDate getData() {
        return data;
    }

    public boolean isMotivata() {
        return motivata;
    }

    public void motiveaza() {
        this.motivata = true;
    }

    @Override
    public String toString() {
        String stare = motivata ? "motivata" : "nemotivata";
        return materie.getNume() + " - " + data + " (" + stare + ")";
    }
}