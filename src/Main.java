import exceptions.DateInvalideException;
import model.Elev;
import model.Persoana;

public class Main {
    public static void main(String[] args) {
        try {
            Elev elev1 = new Elev(1, "Popescu", "Ana", "ana.popescu@scoala.ro", "10A");
            Elev elev2 = new Elev(2, "Ionescu", "Mihai", "mihai.ionescu@scoala.ro", "10A");

            // Referinta polimorfica: tinem un Elev intr-o variabila de tip Persoana
            Persoana p = elev1;
            System.out.println(p);
            System.out.println(elev2);

            elev1.setClasa("11A");
            System.out.println("Dupa mutare: " + elev1);

            // Test validare (declanseaza exceptia personalizata)
            Elev elevInvalid = new Elev(3, "", "Dan", "dan@scoala.ro", "9B");
            System.out.println(elevInvalid);
        } catch (DateInvalideException e) {
            System.out.println("Eroare de validare: " + e.getMessage());
        }
    }
}