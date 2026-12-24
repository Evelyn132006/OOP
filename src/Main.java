import exceptions.DateInvalideException;

import model.Clasa;
import model.Elev;
import model.Evaluabil;
import model.Materie;
import model.Nota;
import model.Profesor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Profesor diriginte = new Profesor(101, "Ionescu", "Vlad", "vlad.ionescu@scoala.ro", "Matematica");
            Clasa clasa10A = new Clasa("10A", diriginte);

            Materie mate = new Materie("MAT", "Matematica", 4);
            Materie romana = new Materie("ROM", "Limba romana", 3);

            Elev elev1 = new Elev(1, "Popescu", "Ana", "ana.popescu@scoala.ro", "10A");
            elev1.adaugaNota(mate, new Nota(8, LocalDate.of(2026, 10, 12), "Test"));
            elev1.adaugaNota(mate, new Nota(10, LocalDate.of(2026, 11, 20), "Lucrare"));
            elev1.adaugaNota(romana, new Nota(8, LocalDate.of(2026, 12, 5), "Eseu"));

            Elev elev2 = new Elev(2, "Dumitrescu", "Mihai", "mihai.dumitrescu@scoala.ro", "10A");
            elev2.adaugaNota(mate, new Nota(10, LocalDate.of(2026, 11, 15), "Lucrare"));

            Elev elev3 = new Elev(3, "Vasilescu", "Elena", "elena.vasilescu@scoala.ro", "10A");

            clasa10A.adaugaElev(elev1);
            clasa10A.adaugaElev(elev2);
            clasa10A.adaugaElev(elev3);

            System.out.println("Clasa");
            System.out.println(clasa10A);
            for (Elev e : clasa10A.getElevi()) {
                System.out.println(" - " + e);
            }

            // Polimorfism cu toate cele 3 implementari ale interfetei Evaluabil
            List<Evaluabil> evaluabile = new ArrayList<>();
            evaluabile.add(elev1);
            evaluabile.add(clasa10A);
            evaluabile.add(elev1.getSituatiiMaterii().get(0));

            System.out.println("Polimorfism Evaluabil (3 implementari)");
            for (Evaluabil ev : evaluabile) {
                System.out.println("Medie: " + String.format("%.2f", ev.calculeazaMedia()) + " (" + ev.obtineCalificativ() + ")");
            }

            // Test eliminare elev
            clasa10A.eliminaElev(3);
            System.out.println("Elevi ramasi dupa eliminare: " + clasa10A.getNumarElevi());

            // Test duplicat -> arunca DateInvalideException
            clasa10A.adaugaElev(elev1);
        } catch (DateInvalideException e) {
            System.out.println("Eroare de validare: " + e.getMessage());
        }
    }
}