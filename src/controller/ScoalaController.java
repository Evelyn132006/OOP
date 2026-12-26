package controller;

import exceptions.DateInvalideException;
import exceptions.EntitateNegasitaException;
import model.Absenta;
import model.Clasa;
import model.Elev;
import model.Evaluabil;
import model.Materie;
import model.OraCurs;
import model.Persoana;
import model.Profesor;
import model.Sala;
import model.SituatieMaterie;
import service.ScoalaService;
import view.ScoalaView;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ScoalaController {
    private ScoalaService scoala;
    private ScoalaView view;

    public ScoalaController(ScoalaService scoala, ScoalaView view) {
        this.scoala = scoala;
        this.view = view;
        conecteazaEvenimente();
        actualizeazaTot();
    }

    private void conecteazaEvenimente() {
        view.onCautaElev(e -> cautaElevi());
        view.onArataTotiElevii(e -> arataTotiElevii());
        view.onAdaugaElev(e -> adaugaElev());
        view.onDetaliiElev(e -> afiseazaDetaliiElev());
        view.onAdaugaNota(e -> adaugaNota());
        view.onAdaugaAbsenta(e -> adaugaAbsenta());
        view.onMotiveazaAbsenta(e -> motiveazaAbsenta());
        view.onMutaElev(e -> mutaElev());
        view.onStergeElev(e -> stergeElev());
        view.onRaportEvaluari(e -> afiseazaRaportEvaluari());

        view.onAdaugaProfesor(e -> adaugaProfesor());
        view.onAdaugaMaterie(e -> adaugaMaterie());
        view.onAdaugaSala(e -> adaugaSala());
        view.onAdaugaClasa(e -> adaugaClasa());

        view.onFiltreazaOrar(e -> actualizeazaTabelOrar());
        view.onTotOrarul(e -> arataTotOrarul());
        view.onAdaugaOra(e -> adaugaOraInOrar());
    }

    ///Elevi, note si absente

    private void cautaElevi() {
        String text = view.getTextCautare();
        if (text.isEmpty()) {
            actualizeazaTabelElevi(scoala.getTotiElevii());
        } else {
            actualizeazaTabelElevi(scoala.cautaEleviDupaNume(text));
        }
    }

    private void arataTotiElevii() {
        view.setTextCautare("");
        actualizeazaTabelElevi(scoala.getTotiElevii());
    }

    private Integer getIdElevSelectatCuMesaj() {
        Integer id = view.getIdElevSelectat();
        if (id == null) {
            view.arataInformatie("Selecteaza mai intai un elev din tabel.");
        }
        return id;
    }

    private void adaugaElev() {
        String[] date = view.arataFormular(
                "Adauga elev",
                new String[]{"ID elev:", "Nume:", "Prenume:", "Email:", "Clasa (ex. 10A):"},
                null
        );
        if (date == null) return;

        try {
            int id = Integer.parseInt(date[0]);
            scoala.adaugaElev(new Elev(id, date[1], date[2], date[3], date[4]));
            actualizeazaTot();
            view.arataInformatie("Elev adaugat cu succes.");
        } catch (NumberFormatException ex) {
            view.arataEroare("ID-ul trebuie sa fie un numar intreg.");
        } catch (DateInvalideException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void afiseazaDetaliiElev() {
        Integer id = getIdElevSelectatCuMesaj();
        if (id == null) return;

        try {
            Elev elev = scoala.cautaElev(id);
            StringBuilder sb = new StringBuilder();
            sb.append(elev).append("\n\nNOTE PE MATERII:\n");

            List<SituatieMaterie> situatii = elev.getSituatiiMaterii();
            if (situatii.isEmpty()) {
                sb.append(" - Fara note.\n");
            } else {
                for (SituatieMaterie s : situatii) {
                    sb.append(" - ").append(s).append("\n");
                }
            }

            sb.append("\nABSENTE:\n");
            List<Absenta> absente = elev.getAbsente();
            if (absente.isEmpty()) {
                sb.append(" - Fara absente.\n");
            } else {
                for (int i = 0; i < absente.size(); i++) {
                    sb.append(" ").append(i + 1).append(". ").append(absente.get(i)).append("\n");
                }
            }

            view.arataTextLung("Detalii elev #" + id, sb.toString());
        } catch (EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void adaugaNota() {
        Integer id = getIdElevSelectatCuMesaj();
        if (id == null) return;

        String[] date = view.arataFormular(
                "Adauga nota pentru elev #" + id,
                new String[]{"Cod materie (ex. MAT):", "Nota (1-10):", "Data (AAAA-LL-ZZ, gol = azi):", "Observatie:"},
                new String[]{"", "", "", "Test"}
        );
        if (date == null) return;

        try {
            int valoare = Integer.parseInt(date[1]);
            if (date[2].isEmpty()) {
                // Foloseste metoda supraincarcata (data curenta)
                scoala.adaugaNotaElev(id, date[0], valoare, date[3]);
            } else {
                LocalDate data = LocalDate.parse(date[2]);
                scoala.adaugaNotaElev(id, date[0], valoare, data, date[3]);
            }
            actualizeazaTot();
            view.arataInformatie("Nota adaugata.");
        } catch (NumberFormatException ex) {
            view.arataEroare("Nota trebuie sa fie un numar intreg intre 1 si 10.");
        } catch (DateTimeParseException ex) {
            view.arataEroare("Format data invalid. Foloseste AAAA-LL-ZZ.");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void adaugaAbsenta() {
        Integer id = getIdElevSelectatCuMesaj();
        if (id == null) return;

        String[] date = view.arataFormular(
                "Adauga absenta pentru elev #" + id,
                new String[]{"Cod materie (ex. MAT):", "Data (AAAA-LL-ZZ, gol = azi):"},
                new String[]{"", ""}
        );
        if (date == null) return;

        try {
            if (date[1].isEmpty()) {
                /// Foloseste metoda supraincarcata (data curenta)
                scoala.adaugaAbsentaElev(id, date[0]);
            } else {
                LocalDate data = LocalDate.parse(date[1]);
                scoala.adaugaAbsentaElev(id, date[0], data);
            }
            actualizeazaTot();
            view.arataInformatie("Absenta adaugata.");
        } catch (DateTimeParseException ex) {
            view.arataEroare("Format data invalid. Foloseste AAAA-LL-ZZ.");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void motiveazaAbsenta() {
        Integer id = getIdElevSelectatCuMesaj();
        if (id == null) return;

        try {
            List<Absenta> absente = scoala.cautaElev(id).getAbsente();
            if (absente.isEmpty()) {
                view.arataInformatie("Acest elev nu are absente.");
                return;
            }
            String[] optiuni = new String[absente.size()];
            for (int i = 0; i < absente.size(); i++) {
                optiuni[i] = (i + 1) + ". " + absente.get(i);
            }
            int index = view.alegeOptiune("Motiveaza absenta", "Alege absenta:", optiuni);
            if (index == -1) return;

            scoala.motiveazaAbsentaElev(id, index);
            actualizeazaTot();
            view.arataInformatie("Absenta motivata.");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void mutaElev() {
        Integer id = getIdElevSelectatCuMesaj();
        if (id == null) return;

        String clasaNoua = view.cereText("Muta elev", "Clasa noua (ex. 10B):");
        if (clasaNoua == null) return;

        try {
            scoala.modificaClasaElev(id, clasaNoua);
            actualizeazaTot();
            view.arataInformatie("Elev mutat in clasa " + clasaNoua.trim().toUpperCase() + ".");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void stergeElev() {
        Integer id = getIdElevSelectatCuMesaj();
        if (id == null) return;

        if (!view.cereConfirmare("Confirmare stergere", "Sigur vrei sa stergi elevul cu ID-ul " + id + "?")) {
            return;
        }
        try {
            scoala.stergePersoana(id);
            actualizeazaTot();
            view.arataInformatie("Elev sters.");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void afiseazaRaportEvaluari() {
        Map<String, Evaluabil> raport = scoala.getRaportEvaluari();
        if (raport.isEmpty()) {
            view.arataInformatie("Nu exista clase sau elevi pentru raport.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("RAPORT EVALUARI (CLASE, ELEVI SI MATERII)\n\n");
        for (Map.Entry<String, Evaluabil> intrare : raport.entrySet()) {
            Evaluabil ev = intrare.getValue();
            sb.append(String.format("%s | medie: %.2f (%s)%n",
                    intrare.getKey(), ev.calculeazaMedia(), ev.obtineCalificativ()));
        }
        view.arataTextLung("Raport evaluari (Evaluabil)", sb.toString());
    }

    ///Profesori, materii, sali si clase

    private void adaugaProfesor() {
        String[] date = view.arataFormular(
                "Adauga profesor",
                new String[]{"ID profesor:", "Nume:", "Prenume:", "Email:", "Specializare:"},
                null
        );
        if (date == null) return;

        try {
            int id = Integer.parseInt(date[0]);
            scoala.adaugaProfesor(new Profesor(id, date[1], date[2], date[3], date[4]));
            actualizeazaTot();
            view.arataInformatie("Profesor adaugat.");
        } catch (NumberFormatException ex) {
            view.arataEroare("ID-ul trebuie sa fie un numar intreg.");
        } catch (DateInvalideException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void adaugaMaterie() {
        String[] date = view.arataFormular(
                "Adauga materie",
                new String[]{"Cod materie (ex. FIZ):", "Nume materie:", "Ore pe saptamana (1-10):"},
                null
        );
        if (date == null) return;

        try {
            int ore = Integer.parseInt(date[2]);
            scoala.adaugaMaterie(new Materie(date[0], date[1], ore));
            actualizeazaTot();
            view.arataInformatie("Materie adaugata.");
        } catch (NumberFormatException ex) {
            view.arataEroare("Numarul de ore trebuie sa fie un numar intreg.");
        } catch (DateInvalideException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void adaugaSala() {
        String[] date = view.arataFormular("Adauga sala", new String[]{"Cod sala (ex. B202):", "Capacitate (1-40, gol = 40):", "Tip sala:"}, null);
        if (date == null) return;

        try {
            /// Daca capacitatea ramane goala, foloseste constructorul supraincarcat cu 40 implicit
            Sala sala = date[1].isEmpty() ? new Sala(date[0], date[2]) : new Sala(date[0], Integer.parseInt(date[1]), date[2]);
            scoala.adaugaSala(sala);
            actualizeazaTot();
            view.arataInformatie("Sala adaugata.");
        } catch (NumberFormatException ex) {
            view.arataEroare("Capacitatea trebuie sa fie un numar intreg.");
        } catch (DateInvalideException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    private void adaugaClasa() {
        String[] date = view.arataFormular(
                "Adauga clasa",
                new String[]{"Nume clasa (ex. 11A):", "ID profesor diriginte:"},
                null
        );
        if (date == null) return;

        try {
            int idDiriginte = Integer.parseInt(date[1]);
            Profesor diriginte = scoala.cautaProfesor(idDiriginte);
            scoala.adaugaClasa(new Clasa(date[0], diriginte));
            actualizeazaTot();
            view.arataInformatie("Clasa adaugata.");
        } catch (NumberFormatException ex) {
            view.arataEroare("ID-ul dirigintelui trebuie sa fie un numar intreg.");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    ///Orar

    private void arataTotOrarul() {
        view.setFiltruClasaOrar("");
        actualizeazaTabelOrar();
    }

    private void adaugaOraInOrar() {
        String[] date = view.arataFormular(
                "Adauga ora in orar",
                new String[]{
                        "Zi (Luni-Vineri):", "Ora inceput (8-19):", "Ora sfarsit (9-20):",
                        "Cod materie:", "ID profesor:", "Cod sala:", "Nume clasa:"
                },
                new String[]{"Luni", "8", "9", "", "", "", ""}
        );
        if (date == null) return;

        try {
            int start = Integer.parseInt(date[1]);
            int sfarsit = Integer.parseInt(date[2]);
            int idProf = Integer.parseInt(date[4]);
            scoala.adaugaOraInOrar(date[0], start, sfarsit, date[3], idProf, date[5], date[6]);
            actualizeazaTabelOrar();
            view.arataInformatie("Ora adaugata in orar.");
        } catch (NumberFormatException ex) {
            view.arataEroare("Orele si ID-ul profesorului trebuie sa fie numere intregi.");
        } catch (DateInvalideException | EntitateNegasitaException ex) {
            view.arataEroare(ex.getMessage());
        }
    }

    ///Sincronizare cu View

    private void actualizeazaTot() {
        view.setMedieScoala("Media generala a scolii: "
                + String.format("%.2f", scoala.calculeazaMediaGeneralaScoala()));
        actualizeazaTabelElevi(scoala.getTotiElevii());
        actualizeazaResurse();
        actualizeazaTabelOrar();
    }

    private void actualizeazaTabelElevi(List<Elev> elevi) {
        List<Object[]> randuri = new ArrayList<>();
        for (Elev e : elevi) {
            randuri.add(new Object[]{
                    e.getId(),
                    e.getNume(),
                    e.getPrenume(),
                    e.getClasa(),
                    String.format("%.2f", e.calculeazaMedia()),
                    e.obtineCalificativ(),
                    e.getNumarAbsenteNemotivate()
            });
        }
        view.actualizeazaTabelElevi(randuri);
    }

    private void actualizeazaResurse() {
        StringBuilder sb = new StringBuilder();
        sb.append("PROFESORI\n");
        for (Persoana p : scoala.getToatePersoanele()) {
            if (p instanceof Profesor) {
                sb.append(" - ").append(p).append("\n");
            }
        }
        sb.append("\nMATERII\n");
        for (Materie m : scoala.getToateMateriile()) {
            sb.append(" - ").append(m).append("\n");
        }
        sb.append("\nSALI\n");
        for (Sala s : scoala.getToateSalile()) {
            sb.append(" - ").append(s).append("\n");
        }
        sb.append("\nCLASE\n");
        for (Clasa c : scoala.getToateClasele()) {
            sb.append(" - ").append(c).append("\n");
        }
        view.setTextResurse(sb.toString());
    }

    private void actualizeazaTabelOrar() {
        String filtru = view.getFiltruClasaOrar();
        List<OraCurs> ore = filtru.isEmpty() ? scoala.getOrarComplet() : scoala.getOrarClasa(filtru);
        List<Object[]> randuri = new ArrayList<>();
        for (OraCurs o : ore) {
            randuri.add(new Object[]{
                    o.getZi(),
                    o.getOraStart() + ":00 - " + o.getOraSfarsit() + ":00",
                    o.getClasa(),
                    o.getMaterie().getNume(),
                    o.getProfesor().getNume() + " " + o.getProfesor().getPrenume(),
                    o.getSala().getCod()
            });
        }
        view.actualizeazaTabelOrar(randuri);
    }
}