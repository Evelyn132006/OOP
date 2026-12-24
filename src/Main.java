import exceptions.DateInvalideException;
import model.Materie;
import model.OraCurs;
import model.Orar;
import model.Profesor;
import model.Sala;

public class Main {
    public static void main(String[] args) {
        try {
            Profesor profMate = new Profesor(101, "Ionescu", "Vlad", "vlad.ionescu@scoala.ro", "Matematica");
            Profesor profInfo = new Profesor(102, "Marin", "Ioana", "ioana.marin@scoala.ro", "Informatica");

            Materie mate = new Materie("MAT", "Matematica", 4);
            Materie info = new Materie("INFO", "Informatica", 3);

            Sala sala101 = new Sala("A101", 30, "Sala curs");
            Sala lab1 = new Sala("L1", 24, "Laborator informatica");

            Orar orar = new Orar();
            // Adaugam intentionat Marti inainte de Luni ca sa vedem sortarea automata
            orar.adaugaOra(new OraCurs("Marti", 10, 12, info, profInfo, lab1, "10A"));
            orar.adaugaOra(new OraCurs("Luni", 8, 9, mate, profMate, sala101, "10A"));
            orar.adaugaOra(new OraCurs("Luni", 9, 10, info, profInfo, lab1, "10B"));

            System.out.println("Orar complet (sortat)");
            for (OraCurs o : orar.getOre()) {
                System.out.println(" - " + o);
            }

            System.out.println("Orar clasa 10A");
            for (OraCurs o : orar.getOrePentruClasa("10A")) {
                System.out.println(" - " + o);
            }

            System.out.println("Orar prof. Marin (ID 102)");
            for (OraCurs o : orar.getOrePentruProfesor(102)) {
                System.out.println(" - " + o);
            }

            // Test conflict: aceeasi sala A101, Luni 8-9 => arunca DateInvalideException
            orar.adaugaOra(new OraCurs("Luni", 8, 9, info, profInfo, sala101, "10B"));
        } catch (DateInvalideException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
    }
}