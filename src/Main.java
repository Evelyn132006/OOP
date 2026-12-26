import controller.ScoalaController;
import exceptions.DateInvalideException;
import exceptions.EntitateNegasitaException;
import model.Clasa;
import model.Elev;
import model.Materie;
import model.Profesor;
import model.Sala;
import service.ScoalaService;
import view.ScoalaView;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        ScoalaService scoala = new ScoalaService();
        incarcaDateDemo(scoala);

        SwingUtilities.invokeLater(() -> {
            ScoalaView view = new ScoalaView();
            new ScoalaController(scoala, view);
            view.setVisible(true);
        });
    }

    private static void incarcaDateDemo(ScoalaService scoala) {
        try {
            Profesor profMate = new Profesor(101, "Ionescu", "Vlad", "vlad.ionescu@scoala.ro", "Matematica");
            Profesor profInfo = new Profesor(102, "Marin", "Ioana", "ioana.marin@scoala.ro", "Informatica");
            scoala.adaugaProfesor(profMate);
            scoala.adaugaProfesor(profInfo);

            scoala.adaugaMaterie(new Materie("MAT", "Matematica", 4));
            scoala.adaugaMaterie(new Materie("ROM", "Limba romana", 3));
            scoala.adaugaMaterie(new Materie("INFO", "Informatica", 3));

            scoala.adaugaSala(new Sala("A101", "Sala curs"));
            scoala.adaugaSala(new Sala("L1", 24, "Laborator informatica"));

            scoala.adaugaClasa(new Clasa("10A", profMate));
            scoala.adaugaClasa(new Clasa("10B", profInfo));

            scoala.adaugaElev(new Elev(1, "Popescu", "Ana", "ana.popescu@scoala.ro", "10A"));
            scoala.adaugaElev(new Elev(2, "Dumitrescu", "Mihai", "mihai.dumitrescu@scoala.ro", "10A"));
            scoala.adaugaElev(new Elev(3, "Vasilescu", "Elena", "elena.vasilescu@scoala.ro", "10B"));

            scoala.adaugaNotaElev(1, "MAT", 8, LocalDate.of(2026, 10, 12), "Test");
            scoala.adaugaNotaElev(1, "MAT", 10, LocalDate.of(2026, 11, 20), "Lucrare");
            scoala.adaugaNotaElev(1, "ROM", 8, LocalDate.of(2026, 12, 5), "Eseu");
            scoala.adaugaNotaElev(2, "MAT", 10, LocalDate.of(2026, 11, 15), "Lucrare");
            scoala.adaugaNotaElev(3, "ROM", 6, "Test");

            scoala.adaugaAbsentaElev(3, "MAT");

            scoala.adaugaOraInOrar("Luni", 8, 9, "MAT", 101, "A101", "10A");
            scoala.adaugaOraInOrar("Marti", 10, 12, "INFO", 102, "L1", "10B");
        } catch (DateInvalideException | EntitateNegasitaException e) {
            System.out.println("Eroare la incarcarea datelor demo: " + e.getMessage());
        }
    }
}