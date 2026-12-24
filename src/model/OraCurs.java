package model;

import exceptions.DateInvalideException;

import java.util.List;

public class OraCurs {
    private static final List<String> ZILE_VALIDE = List.of("Luni", "Marti", "Miercuri", "Joi", "Vineri");

    private String zi;
    private int oraStart;
    private int oraSfarsit;
    private Materie materie;
    private Profesor profesor;
    private Sala sala;
    private String clasa;

    public OraCurs(String zi, int oraStart, int oraSfarsit, Materie materie,
                   Profesor profesor, Sala sala, String clasa) throws DateInvalideException {
        setZi(zi);
        setIntervalOrar(oraStart, oraSfarsit);
        if (materie == null) {
            throw new DateInvalideException("Materia orei nu poate fi goala.");
        }
        if (profesor == null) {
            throw new DateInvalideException("Profesorul orei nu poate fi gol.");
        }
        if (sala == null) {
            throw new DateInvalideException("Sala orei nu poate fi goala.");
        }
        if (clasa == null || clasa.trim().isEmpty()) {
            throw new DateInvalideException("Clasa nu poate fi goala.");
        }
        this.materie = materie;
        this.profesor = profesor;
        this.sala = sala;
        this.clasa = clasa.trim().toUpperCase();
    }

    public String getZi() {
        return zi;
    }

    public void setZi(String zi) throws DateInvalideException {
        if (zi == null || zi.trim().isEmpty()) {
            throw new DateInvalideException("Ziua nu poate fi goala.");
        }
        String curat = zi.trim();
        for (String ziValida : ZILE_VALIDE) {
            if (ziValida.equalsIgnoreCase(curat)) {
                this.zi = ziValida;
                return;
            }
        }
        throw new DateInvalideException("Zi invalida. Foloseste: Luni, Marti, Miercuri, Joi sau Vineri.");
    }

    public int getOraStart() {
        return oraStart;
    }

    public int getOraSfarsit() {
        return oraSfarsit;
    }

    public void setIntervalOrar(int oraStart, int oraSfarsit) throws DateInvalideException {
        if (oraStart < 8 || oraSfarsit > 20 || oraStart >= oraSfarsit) {
            throw new DateInvalideException(
                    "Interval orar invalid (intre 8 si 20, iar ora de inceput < ora de sfarsit).");
        }
        this.oraStart = oraStart;
        this.oraSfarsit = oraSfarsit;
    }

    public Materie getMaterie() {
        return materie;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public Sala getSala() {
        return sala;
    }

    public String getClasa() {
        return clasa;
    }

    public int getOrdineZi() {
        return ZILE_VALIDE.indexOf(zi);
    }

    public boolean seSuprapuneCaTimp(OraCurs alta) {
        if (alta == null || !this.zi.equalsIgnoreCase(alta.zi)) {
            return false;
        }
        return this.oraStart < alta.oraSfarsit && alta.oraStart < this.oraSfarsit;
    }

    @Override
    public String toString() {
        return zi + " " + oraStart + ":00-" + oraSfarsit + ":00" + " | Clasa " + clasa + " | " + materie.getNume() + " | Prof. " + profesor.getNume() + " " + profesor.getPrenume() + " | Sala " + sala.getCod();
    }
}