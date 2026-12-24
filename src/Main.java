import exceptions.DateInvalideException;
import model.Evaluabil;
import model.Materie;
import model.Nota;
import model.SituatieMaterie;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            Materie mate = new Materie("MAT", "Matematica", 4);
            SituatieMaterie situatieMate = new SituatieMaterie(mate);

            Nota nota1 = new Nota(8, LocalDate.of(2026, 10, 12), "Test initial");
            Nota nota2 = new Nota(10, LocalDate.of(2026, 11, 20), "Lucrare scrisa");
            Nota nota3 = new Nota(9, LocalDate.of(2026, 12, 5), "Raspuns oral");

            situatieMate.adaugaNota(nota1);
            situatieMate.adaugaNota(nota2);
            situatieMate.adaugaNota(nota3);

            Evaluabil evaluare = situatieMate;
            System.out.println("Situatie materie");
            System.out.println(evaluare);
            System.out.println("Media: " + String.format("%.2f", evaluare.calculeazaMedia()));
            System.out.println("Calificativ: " + evaluare.obtineCalificativ());

            Nota notaInvalida = new Nota(11, LocalDate.of(2026, 12, 10), "Test gresit");
            System.out.println(notaInvalida);
        } catch (DateInvalideException e) {
            System.out.println("Eroare de validare: " + e.getMessage());
        }
    }
}