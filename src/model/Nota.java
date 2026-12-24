package model;

import exceptions.DateInvalideException;

import java.time.LocalDate;

public class Nota {
    private int valoare;
    private LocalDate data;
    private String observatie;

    public Nota(int valoare, LocalDate data, String observatie) throws DateInvalideException {
        setValoare(valoare);
        setData(data);
        setObservatie(observatie);
    }

    public int getValoare() {
        return valoare;
    }

    public void setValoare(int valoare) throws DateInvalideException {
        if (valoare < 1 || valoare > 10) {
            throw new DateInvalideException("Nota trebuie sa fie intre 1 si 10.");
        }
        this.valoare = valoare;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) throws DateInvalideException {
        if (data == null) {
            throw new DateInvalideException("Data notei nu poate fi goala.");
        }
        this.data = data;
    }

    public String getObservatie() {
        return observatie;
    }

    public void setObservatie(String observatie) throws DateInvalideException {
        if (observatie == null || observatie.trim().isEmpty()) {
            throw new DateInvalideException("Observatia nu poate fi goala.");
        }
        this.observatie = observatie.trim();
    }

    @Override
    public String toString() {
        return valoare + " (" + data + " - " + observatie + ")";
    }
}
