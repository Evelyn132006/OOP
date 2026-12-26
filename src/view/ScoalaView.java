package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

///aici am folosit putin ai, nu am stiut cu butoanele cum functioneaza si cu librariile

public class ScoalaView extends JFrame {
    private JLabel labelMedieScoala;

    /// Tab 1: Elevi
    private JTextField campCautare;
    private JButton btnCauta;
    private JButton btnArataToti;
    private DefaultTableModel modelElevi;
    private JTable tabelElevi;
    private JButton btnAdaugaElev;
    private JButton btnDetaliiElev;
    private JButton btnAdaugaNota;
    private JButton btnAdaugaAbsenta;
    private JButton btnMotiveazaAbsenta;
    private JButton btnMutaElev;
    private JButton btnStergeElev;
    private JButton btnRaportEvaluari;

    /// Tab 2: Resurse
    private JTextArea zonaResurse;
    private JButton btnAdaugaProfesor;
    private JButton btnAdaugaMaterie;
    private JButton btnAdaugaSala;
    private JButton btnAdaugaClasa;

    /// Tab 3: Orar
    private JTextField campFiltruClasa;
    private JButton btnFiltreazaOrar;
    private JButton btnTotOrarul;
    private DefaultTableModel modelOrar;
    private JTable tabelOrar;
    private JButton btnAdaugaOra;

    public ScoalaView() {
        setTitle("Sistem de Management al Scolii");
        setSize(1200, 700);
        setMinimumSize(new Dimension(820, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(creeazaAntet(), BorderLayout.NORTH);

        JTabbedPane taburi = new JTabbedPane();
        taburi.addTab("Elevi & Note", creeazaTabElevi());
        taburi.addTab("Profesori, Materii, Sali, Clase", creeazaTabResurse());
        taburi.addTab("Orar", creeazaTabOrar());
        add(taburi, BorderLayout.CENTER);
    }

    private JPanel creeazaAntet() {
        JPanel antet = new JPanel(new BorderLayout());
        antet.setBorder(BorderFactory.createEmptyBorder(10, 14, 4, 14));

        JLabel titlu = new JLabel("Sistem de Management al Scolii");
        titlu.setFont(new Font("SansSerif", Font.BOLD, 18));

        labelMedieScoala = new JLabel("Media generala a scolii: 0.00");
        labelMedieScoala.setFont(new Font("SansSerif", Font.BOLD, 14));

        antet.add(titlu, BorderLayout.WEST);
        antet.add(labelMedieScoala, BorderLayout.EAST);
        return antet;
    }

    private JPanel creeazaTabElevi() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));

        JPanel baraCautare = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        baraCautare.add(new JLabel("Cauta elev dupa nume:"));
        campCautare = new JTextField(20);
        btnCauta = new JButton("Cauta");
        btnArataToti = new JButton("Arata toti");

        baraCautare.add(campCautare);
        baraCautare.add(btnCauta);
        baraCautare.add(btnArataToti);
        panel.add(baraCautare, BorderLayout.NORTH);

        String[] coloane = {"ID", "Nume", "Prenume", "Clasa", "Medie", "Calificativ", "Abs. nemotivate"};
        modelElevi = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelElevi = new JTable(modelElevi);
        tabelElevi.setRowHeight(24);
        tabelElevi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(tabelElevi), BorderLayout.CENTER);

        JPanel panouButoane = new JPanel(new GridLayout(2, 4, 8, 8));
        btnAdaugaElev = new JButton("Adauga elev");
        btnDetaliiElev = new JButton("Detalii elev");
        btnAdaugaNota = new JButton("Adauga nota");
        btnAdaugaAbsenta = new JButton("Adauga absenta");
        btnMotiveazaAbsenta = new JButton("Motiveaza absenta");
        btnMutaElev = new JButton("Muta in alta clasa");
        btnStergeElev = new JButton("Sterge elev");
        btnRaportEvaluari = new JButton("Raport evaluari");

        panouButoane.add(btnAdaugaElev);
        panouButoane.add(btnDetaliiElev);
        panouButoane.add(btnAdaugaNota);
        panouButoane.add(btnAdaugaAbsenta);
        panouButoane.add(btnMotiveazaAbsenta);
        panouButoane.add(btnMutaElev);
        panouButoane.add(btnStergeElev);
        panouButoane.add(btnRaportEvaluari);

        panel.add(panouButoane, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel creeazaTabResurse() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));

        zonaResurse = new JTextArea();
        zonaResurse.setEditable(false);
        zonaResurse.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        zonaResurse.setMargin(new Insets(10, 10, 10, 10));
        panel.add(new JScrollPane(zonaResurse), BorderLayout.CENTER);

        JPanel panouButoane = new JPanel(new GridLayout(1, 4, 8, 8));
        btnAdaugaProfesor = new JButton("Adauga profesor");
        btnAdaugaMaterie = new JButton("Adauga materie");
        btnAdaugaSala = new JButton("Adauga sala");
        btnAdaugaClasa = new JButton("Adauga clasa");

        panouButoane.add(btnAdaugaProfesor);
        panouButoane.add(btnAdaugaMaterie);
        panouButoane.add(btnAdaugaSala);
        panouButoane.add(btnAdaugaClasa);
        panel.add(panouButoane, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel creeazaTabOrar() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));

        JPanel baraFiltru = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        baraFiltru.add(new JLabel("Filtreaza dupa clasa (ex. 10A):"));
        campFiltruClasa = new JTextField(10);
        btnFiltreazaOrar = new JButton("Filtreaza");
        btnTotOrarul = new JButton("Tot orarul");

        baraFiltru.add(campFiltruClasa);
        baraFiltru.add(btnFiltreazaOrar);
        baraFiltru.add(btnTotOrarul);
        panel.add(baraFiltru, BorderLayout.NORTH);

        String[] coloane = {"Zi", "Interval", "Clasa", "Materie", "Profesor", "Sala"};
        modelOrar = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelOrar = new JTable(modelOrar);
        tabelOrar.setRowHeight(24);
        panel.add(new JScrollPane(tabelOrar), BorderLayout.CENTER);

        JPanel jos = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnAdaugaOra = new JButton("Adauga ora in orar");
        jos.add(btnAdaugaOra);
        panel.add(jos, BorderLayout.SOUTH);
        return panel;
    }

    ///Citire stare din interfata

    public String getTextCautare() {
        return campCautare.getText().trim();
    }

    public void setTextCautare(String text) {
        campCautare.setText(text);
    }

    public String getFiltruClasaOrar() {
        return campFiltruClasa.getText().trim();
    }

    public void setFiltruClasaOrar(String text) {
        campFiltruClasa.setText(text);
    }

    public Integer getIdElevSelectat() {
        int rand = tabelElevi.getSelectedRow();
        if (rand == -1) {
            return null;
        }
        return (Integer) modelElevi.getValueAt(rand, 0);
    }

    ///Actualizare afisaj

    public void setMedieScoala(String text) {
        labelMedieScoala.setText(text);
    }

    public void actualizeazaTabelElevi(List<Object[]> randuri) {
        modelElevi.setRowCount(0);
        for (Object[] rand : randuri) {
            modelElevi.addRow(rand);
        }
    }

    public void setTextResurse(String text) {
        zonaResurse.setText(text);
        zonaResurse.setCaretPosition(0);
    }

    public void actualizeazaTabelOrar(List<Object[]> randuri) {
        modelOrar.setRowCount(0);
        for (Object[] rand : randuri) {
            modelOrar.addRow(rand);
        }
    }

    ///Conectare butoane

    public void onCautaElev(ActionListener l) {
        btnCauta.addActionListener(l);
        campCautare.addActionListener(l);
    }

    public void onArataTotiElevii(ActionListener l) {
        btnArataToti.addActionListener(l);
    }

    public void onAdaugaElev(ActionListener l) {
        btnAdaugaElev.addActionListener(l);
    }

    public void onDetaliiElev(ActionListener l) {
        btnDetaliiElev.addActionListener(l);
    }

    public void onAdaugaNota(ActionListener l) {
        btnAdaugaNota.addActionListener(l);
    }

    public void onAdaugaAbsenta(ActionListener l) {
        btnAdaugaAbsenta.addActionListener(l);
    }

    public void onMotiveazaAbsenta(ActionListener l) {
        btnMotiveazaAbsenta.addActionListener(l);
    }

    public void onMutaElev(ActionListener l) {
        btnMutaElev.addActionListener(l);
    }

    public void onStergeElev(ActionListener l) {
        btnStergeElev.addActionListener(l);
    }

    public void onRaportEvaluari(ActionListener l) {
        btnRaportEvaluari.addActionListener(l);
    }

    public void onAdaugaProfesor(ActionListener l) {
        btnAdaugaProfesor.addActionListener(l);
    }

    public void onAdaugaMaterie(ActionListener l) {
        btnAdaugaMaterie.addActionListener(l);
    }

    public void onAdaugaSala(ActionListener l) {
        btnAdaugaSala.addActionListener(l);
    }

    public void onAdaugaClasa(ActionListener l) {
        btnAdaugaClasa.addActionListener(l);
    }

    public void onFiltreazaOrar(ActionListener l) {
        btnFiltreazaOrar.addActionListener(l);
        campFiltruClasa.addActionListener(l);
    }

    public void onTotOrarul(ActionListener l) {
        btnTotOrarul.addActionListener(l);
    }

    public void onAdaugaOra(ActionListener l) {
        btnAdaugaOra.addActionListener(l);
    }

    ///Ferestre popup reutilizabile

    public String[] arataFormular(String titlu, String[] etichete, String[] valoriImplicite) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField[] campuri = new JTextField[etichete.length];
        for (int i = 0; i < etichete.length; i++) {
            panel.add(new JLabel(etichete[i]));
            String initial = (valoriImplicite != null && i < valoriImplicite.length && valoriImplicite[i] != null)
                    ? valoriImplicite[i] : "";
            campuri[i] = new JTextField(initial, 16);
            panel.add(campuri[i]);
        }
        int optiune = JOptionPane.showConfirmDialog(this, panel, titlu,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (optiune != JOptionPane.OK_OPTION) {
            return null;
        }
        String[] rezultate = new String[etichete.length];
        for (int i = 0; i < etichete.length; i++) {
            rezultate[i] = campuri[i].getText().trim();
        }
        return rezultate;
    }

    public int alegeOptiune(String titlu, String mesaj, String[] optiuni) {
        JComboBox<String> combo = new JComboBox<>(optiuni);
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.add(new JLabel(mesaj));
        panel.add(combo);
        int optiune = JOptionPane.showConfirmDialog(this, panel, titlu,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (optiune != JOptionPane.OK_OPTION) {
            return -1;
        }
        return combo.getSelectedIndex();
    }

    public String cereText(String titlu, String mesaj) {
        return JOptionPane.showInputDialog(this, mesaj, titlu, JOptionPane.PLAIN_MESSAGE);
    }

    public boolean cereConfirmare(String titlu, String mesaj) {
        return JOptionPane.showConfirmDialog(this, mesaj, titlu,
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void arataTextLung(String titlu, String continut) {
        JTextArea text = new JTextArea(continut, 16, 62);
        text.setEditable(false);
        text.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        text.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(text), titlu, JOptionPane.INFORMATION_MESSAGE);
    }

    public void arataInformatie(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Informatie", JOptionPane.INFORMATION_MESSAGE);
    }

    public void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}