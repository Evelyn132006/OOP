package model;

import exceptions.DateInvalideException;

public abstract class Persoana {
    private int id;
    private String nume;
    private String prenume;
    private String email;

    public Persoana(int id, String nume, String prenume, String email) throws DateInvalideException {
        if (id <= 0) {
            throw new DateInvalideException("ID-ul trebuie sa fie pozitiv.");
        }
        setNume(nume);
        setPrenume(prenume);
        setEmail(email);
        this.id = id;
    }

    public abstract String getRol();

    public int getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) throws DateInvalideException {
        if (nume == null || nume.trim().isEmpty()) {
            throw new DateInvalideException("Numele nu poate fi gol.");
        }
        this.nume = nume.trim();
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) throws DateInvalideException {
        if (prenume == null || prenume.trim().isEmpty()) {
            throw new DateInvalideException("Prenumele nu poate fi gol.");
        }
        this.prenume = prenume.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws DateInvalideException {
        if (email == null || !email.contains("@")) {
            throw new DateInvalideException("Email invalid: lipseste '@'.");
        }
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return getRol() + " #" + id + ": " + nume + " " + prenume + " (" + email + ")";
    }
}