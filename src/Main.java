import exceptions.DateInvalideException;
import exceptions.EntitateNegasitaException;
import model.Clasa;
import model.Elev;
import model.Materie;
import model.OraCurs;
import model.Profesor;
import model.Sala;
import service.ScoalaService;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            ScoalaService scoala = new ScoalaService();

            Profesor profMate = new Profesor(101, "Ionescu", "Vlad", "vlad.ionescu@scoala.ro", "Matematica");
            Profesor profInfo = new Profesor(102, "Marin", "Ioana", "ioana.marin@scoala.ro", "Informatica");
            scoala.adaugaProfesor(profMate);
            scoala.adaugaProfesor(profInfo);

            scoala.adaugaMaterie(new Materie("MAT", "Matematica", 4));
            scoala.adaugaMaterie(new Materie("ROM", "Limba romana", 3));
            scoala.adaugaSala(new Sala("A101", 30, "Sala curs"));
            scoala.adaugaClasa(new Clasa("10A", profMate));
            scoala.adaugaClasa(new Clasa("10B", profInfo));

            scoala.adaugaElev(new Elev(1, "Popescu", "Ana", "ana.popescu@scoala.ro", "10A"));
            scoala.adaugaElev(new Elev(2, "Dumitrescu", "Mihai", "mihai.dumitrescu@scoala.ro", "10A"));

            scoala.adaugaNotaElev(1, "MAT", 8, LocalDate.of(2026, 10, 12), "Test");
            scoala.adaugaNotaElev(1, "MAT", 10, LocalDate.of(2026, 11, 20), "Lucrare");
            scoala.adaugaNotaElev(2, "ROM", 8, LocalDate.of(2026, 12, 5), "Eseu");

            scoala.adaugaAbsentaElev(1, "MAT", LocalDate.of(2026, 11, 3));
            scoala.motiveazaAbsentaElev(1, 0);

            scoala.adaugaOraInOrar("Luni", 8, 9, "MAT", 101, "A101", "10A");

            System.out.println("Elevi:");
            for (Elev e : scoala.getTotiElevii()) {
                System.out.println(" - " + e);
            }

            System.out.println("Media generala scoala: "
                    + String.format("%.2f", scoala.calculeazaMediaGeneralaScoala()));

            System.out.println("Cautare dupa 'pop':");
            for (Elev e : scoala.cautaEleviDupaNume("pop")) {
                System.out.println(" - " + e.getNume() + " " + e.getPrenume());
            }

            System.out.println("Orar:");
            for (OraCurs o : scoala.getOrarComplet()) {
                System.out.println(" - " + o);
            }

            // Mutare elev dintr-o clasa in alta
            scoala.modificaClasaElev(1, "10B");
            System.out.println("Dupa mutare: 10A are " + scoala.cautaClasa("10A").getNumarElevi()
                    + " elev(i), 10B are " + scoala.cautaClasa("10B").getNumarElevi() + " elev(i).");

            // Test EntitateNegasitaException
            scoala.cautaElev(999);
        } catch (DateInvalideException | EntitateNegasitaException e) {
            System.out.println("Eroare asteptata: " + e.getMessage());
        }
    }
}