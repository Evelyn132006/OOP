package service;

import exceptions.DateInvalideException;
import exceptions.EntitateNegasitaException;
import model.Absenta;
import model.Clasa;
import model.Elev;
import model.Materie;
import model.Nota;
import model.OraCurs;
import model.Orar;
import model.Persoana;
import model.Profesor;
import model.Sala;
import model.Evaluabil;
import model.SituatieMaterie;
import java.util.LinkedHashMap;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;



public class ScoalaService {
    private Map<Integer, Persoana> persoane = new TreeMap<>();
    private Map<String, Materie> materii = new TreeMap<>();
    private Map<String, Sala> sali = new TreeMap<>();
    private Map<String, Clasa> clase = new TreeMap<>();
    private Orar orar = new Orar();

    ///Elevi si profesori

    public void adaugaElev(Elev elev) throws DateInvalideException {
        if (elev == null) {
            throw new DateInvalideException("Elevul nu poate fi gol.");
        }
        if (persoane.containsKey(elev.getId())) {
            throw new DateInvalideException("Exista deja o persoana cu ID-ul " + elev.getId() + ".");
        }
        String codClasa = elev.getClasa().trim().toUpperCase();
        Clasa clasa = clase.get(codClasa);
        if (clasa != null) {
            clasa.adaugaElev(elev);
        } else {
            elev.setClasa(codClasa);
        }
        persoane.put(elev.getId(), elev);
    }

    public void adaugaProfesor(Profesor profesor) throws DateInvalideException {
        if (profesor == null) {
            throw new DateInvalideException("Profesorul nu poate fi gol.");
        }
        if (persoane.containsKey(profesor.getId())) {
            throw new DateInvalideException("Exista deja o persoana cu ID-ul " + profesor.getId() + ".");
        }
        persoane.put(profesor.getId(), profesor);
    }

    public Elev cautaElev(int id) throws EntitateNegasitaException {
        Persoana p = persoane.get(id);
        if (!(p instanceof Elev)) {
            throw new EntitateNegasitaException("Nu exista niciun elev cu ID-ul " + id + ".");
        }
        return (Elev) p;
    }

    public Profesor cautaProfesor(int id) throws EntitateNegasitaException {
        Persoana p = persoane.get(id);
        if (!(p instanceof Profesor)) {
            throw new EntitateNegasitaException("Nu exista niciun profesor cu ID-ul " + id + ".");
        }
        return (Profesor) p;
    }

    public void modificaClasaElev(int idElev, String clasaNoua)
            throws EntitateNegasitaException, DateInvalideException {
        Elev elev = cautaElev(idElev);
        if (clasaNoua == null || clasaNoua.trim().isEmpty()) {
            throw new DateInvalideException("Clasa noua nu poate fi goala.");
        }
        String codVechi = elev.getClasa().trim().toUpperCase();
        String codNou = clasaNoua.trim().toUpperCase();

        Clasa clasaVeche = clase.get(codVechi);
        if (clasaVeche != null) {
            clasaVeche.eliminaElev(idElev);
        }
        elev.setClasa(codNou);
        Clasa clasaNouaObj = clase.get(codNou);
        if (clasaNouaObj != null) {
            clasaNouaObj.adaugaElev(elev);
        }
    }

    public Persoana stergePersoana(int id) throws EntitateNegasitaException, DateInvalideException {
        Persoana p = persoane.get(id);
        if (p == null) {
            throw new EntitateNegasitaException("Nu exista nicio persoana cu ID-ul " + id + ".");
        }
        if (p instanceof Profesor) {
            for (Clasa c : clase.values()) {
                if (c.getDiriginte().getId() == id) {
                    throw new DateInvalideException("Profesorul este diriginte la clasa " + c.getNume() + ".");
                }
            }
            if (!orar.getOrePentruProfesor(id).isEmpty()) {
                throw new DateInvalideException("Profesorul are ore in orar si nu poate fi sters.");
            }
        }
        if (p instanceof Elev) {
            for (Clasa c : clase.values()) {
                c.eliminaElev(id);
            }
        }
        return persoane.remove(id);
    }

    public List<Persoana> getToatePersoanele() {
        return new ArrayList<>(persoane.values());
    }

    public List<Elev> getTotiElevii() {
        List<Elev> rezultat = new ArrayList<>();
        for (Persoana p : persoane.values()) {
            if (p instanceof Elev) {
                rezultat.add((Elev) p);
            }
        }
        return rezultat;
    }

    ///Materii, sali si clase

    public void adaugaMaterie(Materie materie) throws DateInvalideException {
        if (materie == null || materii.containsKey(materie.getCod())) {
            throw new DateInvalideException("Materia este goala sau exista deja.");
        }
        materii.put(materie.getCod(), materie);
    }

    public Materie cautaMaterie(String cod) throws EntitateNegasitaException {
        String cheie = (cod == null) ? "" : cod.trim().toUpperCase();
        Materie m = materii.get(cheie);
        if (m == null) {
            throw new EntitateNegasitaException("Nu exista nicio materie cu codul " + cheie + ".");
        }
        return m;
    }

    public List<Materie> getToateMateriile() {
        return new ArrayList<>(materii.values());
    }

    public void adaugaSala(Sala sala) throws DateInvalideException {
        if (sala == null || sali.containsKey(sala.getCod())) {
            throw new DateInvalideException("Sala este goala sau exista deja.");
        }
        sali.put(sala.getCod(), sala);
    }

    public Sala cautaSala(String cod) throws EntitateNegasitaException {
        String cheie = (cod == null) ? "" : cod.trim().toUpperCase();
        Sala s = sali.get(cheie);
        if (s == null) {
            throw new EntitateNegasitaException("Nu exista nicio sala cu codul " + cheie + ".");
        }
        return s;
    }

    public List<Sala> getToateSalile() {
        return new ArrayList<>(sali.values());
    }

    public void adaugaClasa(Clasa clasa) throws DateInvalideException {
        if (clasa == null || clase.containsKey(clasa.getNume())) {
            throw new DateInvalideException("Clasa este goala sau exista deja.");
        }
        clase.put(clasa.getNume(), clasa);
    }

    public Clasa cautaClasa(String nume) throws EntitateNegasitaException {
        String cheie = (nume == null) ? "" : nume.trim().toUpperCase();
        Clasa c = clase.get(cheie);
        if (c == null) {
            throw new EntitateNegasitaException("Nu exista clasa " + cheie + ".");
        }
        return c;
    }

    public List<Clasa> getToateClasele() {
        return new ArrayList<>(clase.values());
    }

    ///Note, absente si orar

    public void adaugaNotaElev(int idElev, String codMaterie, int valoare, LocalDate data, String observatie)
            throws EntitateNegasitaException, DateInvalideException {
        Elev elev = cautaElev(idElev);
        Materie materie = cautaMaterie(codMaterie);
        elev.adaugaNota(materie, new Nota(valoare, data, observatie));
    }

    public void adaugaAbsentaElev(int idElev, String codMaterie, LocalDate data)
            throws EntitateNegasitaException, DateInvalideException {
        Elev elev = cautaElev(idElev);
        Materie materie = cautaMaterie(codMaterie);
        elev.adaugaAbsenta(new Absenta(materie, data));
    }

    public void motiveazaAbsentaElev(int idElev, int indexAbsenta)
            throws EntitateNegasitaException, DateInvalideException {
        List<Absenta> absente = cautaElev(idElev).getAbsente();
        if (indexAbsenta < 0 || indexAbsenta >= absente.size()) {
            throw new DateInvalideException("Indexul absentei este invalid.");
        }
        absente.get(indexAbsenta).motiveaza();
    }

    public void adaugaOraInOrar(String zi, int oraStart, int oraSfarsit, String codMaterie,
                                int idProfesor, String codSala, String numeClasa)
            throws EntitateNegasitaException, DateInvalideException {
        orar.adaugaOra(new OraCurs(
                zi, oraStart, oraSfarsit,
                cautaMaterie(codMaterie),
                cautaProfesor(idProfesor),
                cautaSala(codSala),
                cautaClasa(numeClasa).getNume()
        ));
    }

    public List<OraCurs> getOrarComplet() {
        return orar.getOre();
    }

    public List<OraCurs> getOrarClasa(String numeClasa) {
        return orar.getOrePentruClasa(numeClasa);
    }

    ///Cautare si medie generala

    public double calculeazaMediaGeneralaScoala() {
        double suma = 0.0;
        int numarEleviCuNote = 0;
        for (Elev e : getTotiElevii()) {
            double medie = e.calculeazaMedia();
            if (medie > 0.0) {
                suma += medie;
                numarEleviCuNote++;
            }
        }
        return numarEleviCuNote == 0 ? 0.0 : suma / numarEleviCuNote;
    }

    public List<Elev> cautaEleviDupaNume(String text) {
        List<Elev> rezultat = new ArrayList<>();
        if (text == null || text.trim().isEmpty()) {
            return rezultat;
        }
        String cautat = text.trim().toLowerCase();
        for (Elev e : getTotiElevii()) {
            String numeComplet = (e.getNume() + " " + e.getPrenume()).toLowerCase();
            if (numeComplet.contains(cautat)) {
                rezultat.add(e);
            }
        }
        return rezultat;
    }

    ///Metode supraincarcate (folosesc automat data de azi)

    public void adaugaNotaElev(int idElev, String codMaterie, int valoare, String observatie)
            throws EntitateNegasitaException, DateInvalideException {
        adaugaNotaElev(idElev, codMaterie, valoare, LocalDate.now(), observatie);
    }

    public void adaugaAbsentaElev(int idElev, String codMaterie)
            throws EntitateNegasitaException, DateInvalideException {
        adaugaAbsentaElev(idElev, codMaterie, LocalDate.now());
    }

    ///Raport polimorfic folosind interfata Evaluabil

    public Map<String, Evaluabil> getRaportEvaluari() {
        Map<String, Evaluabil> raport = new LinkedHashMap<>();
        for (Clasa c : clase.values()) {
            raport.put("Clasa " + c.getNume(), c);
        }
        for (Elev e : getTotiElevii()) {
            String numeComplet = e.getNume() + " " + e.getPrenume();
            raport.put("Elev #" + e.getId() + " - " + numeComplet, e);
            for (SituatieMaterie s : e.getSituatiiMaterii()) {
                String numeMaterie = s.toString().split(" \\| ")[0];
                raport.put("   -> #" + e.getId() + " " + numeComplet + " - " + numeMaterie, s);
            }
        }
        return raport;
    }
}