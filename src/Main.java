import exceptions.DateInvalideException;
import model.Elev;
import model.Materie;
import model.Persoana;
import model.Profesor;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Elev elev1 = new Elev(1, "Popescu", "Ana", "ana.popescu@scoala.ro", "10A");
            Profesor prof1 = new Profesor(101, "Ionescu", "Vlad", "vlad.ionescu@scoala.ro", "Matematica");
            Materie mate = new Materie("MAT", "Matematica", 4);

            List<Persoana> persoane = new ArrayList<>();
            persoane.add(elev1);
            persoane.add(prof1);

            System.out.println("Persoane in scoala");
            for (Persoana p : persoane) {
                System.out.println(p);
            }

            System.out.println("Materie");
            System.out.println(mate);
        } catch (DateInvalideException e) {
            System.out.println("Eroare de validare: " + e.getMessage());
        }
    }
}