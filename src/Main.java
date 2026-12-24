import exceptions.DateInvalideException;
import model.Absenta;
import model.Elev;
import model.Evaluabil;
import model.Materie;
import model.Nota;
import model.SituatieMaterie;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Elev elev1 = new Elev(1, "Popescu", "Ana", "ana.popescu@scoala.ro", "10A");
            Materie mate = new Materie("MAT", "Matematica", 4);
            Materie romana = new Materie("ROM", "Limba romana", 3);

            // Adaugam note la doua materii
            elev1.adaugaNota(mate, new Nota(8, LocalDate.of(2026, 10, 12), "Test"));
            elev1.adaugaNota(mate, new Nota(10, LocalDate.of(2026, 11, 20), "Lucrare"));
            elev1.adaugaNota(romana, new Nota(8, LocalDate.of(2026, 12, 5), "Eseu"));

            // Adaugam doua absente si motivam una
            Absenta abs1 = new Absenta(mate, LocalDate.of(2026, 11, 3));
            Absenta abs2 = new Absenta(romana, LocalDate.of(2026, 11, 10));
            abs1.motiveaza();
            elev1.adaugaAbsenta(abs1);
            elev1.adaugaAbsenta(abs2);

            System.out.println("Elev");
            System.out.println(elev1);

            System.out.println("Situatii pe materii");
            for (SituatieMaterie s : elev1.getSituatiiMaterii()) {
                System.out.println(" - " + s);
            }

            System.out.println("Absente");
            for (Absenta a : elev1.getAbsente()) {
                System.out.println(" - " + a);
            }

            List<Evaluabil> evaluabile = new ArrayList<>();
            evaluabile.add(elev1);
            evaluabile.addAll(elev1.getSituatiiMaterii());

            System.out.println("Test polimorfism Evaluabil");
            for (Evaluabil ev : evaluabile) {
                System.out.println("Medie: " + String.format("%.2f", ev.calculeazaMedia())
                        + " (" + ev.obtineCalificativ() + ")");
            }
        } catch (DateInvalideException e) {
            System.out.println("Eroare de validare: " + e.getMessage());
        }
    }
}