package view;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

///aici am folosit putin ai, nu am stiut cu butoanele cum functioneaza si cu librariile

public class ScoalaView extends JFrame {
    /// Paleta roz (fundal, antet, tabele)
    private static final Color ROZ_FUNDAL = new Color(255, 240, 245);
    private static final Color ROZ_CARD = new Color(255, 224, 235);
    private static final Color ROZ_ACCENT = new Color(214, 72, 128);
    private static final Color ROZ_SELECTIE = new Color(252, 214, 229);
    private static final Color ROZ_CONTUR = new Color(235, 166, 193);
    private static final Color ROZ_TEXT = new Color(92, 24, 52);

    /// Paleta galben pastel (butoanele de jos)
    private static final Color GALBEN_BUTON = new Color(255, 241, 168);
    private static final Color GALBEN_HOVER = new Color(255, 226, 117);
    private static final Color GALBEN_CONTUR = new Color(230, 191, 82);
    private static final Color GALBEN_TEXT = new Color(94, 65, 8);

    /// Paleta albastru pastel (butoanele din bara de sus)
    private static final Color ALBASTRU_BUTON = new Color(179, 224, 255);
    private static final Color ALBASTRU_HOVER = new Color(143, 205, 250);
    private static final Color ALBASTRU_CONTUR = new Color(110, 174, 222);
    private static final Color ALBASTRU_TEXT = new Color(20, 62, 102);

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
        aplicaTemaRoz();

        setTitle("Sistem de Management al Scolii");
        setSize(1200, 700);
        setMinimumSize(new Dimension(820, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(ROZ_FUNDAL);

        add(creeazaAntet(), BorderLayout.NORTH);

        JTabbedPane taburi = new JTabbedPane();
        taburi.setBackground(ROZ_CARD);
        taburi.setForeground(ROZ_TEXT);
        taburi.setFont(new Font("SansSerif", Font.BOLD, 12));
        taburi.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        taburi.addTab("Elevi & Note", creeazaTabElevi());
        taburi.addTab("Profesori, Materii, Sali, Clase", creeazaTabResurse());
        taburi.addTab("Orar", creeazaTabOrar());
        add(taburi, BorderLayout.CENTER);
    }

    private void aplicaTemaRoz() {
        UIManager.put("Panel.background", ROZ_FUNDAL);
        UIManager.put("OptionPane.background", ROZ_FUNDAL);
        UIManager.put("OptionPane.messageForeground", ROZ_TEXT);
        UIManager.put("Label.foreground", ROZ_TEXT);
        UIManager.put("TabbedPane.selected", ROZ_SELECTIE);
        UIManager.put("TabbedPane.background", ROZ_CARD);
        UIManager.put("TabbedPane.foreground", ROZ_TEXT);
        UIManager.put("TabbedPane.contentAreaColor", ROZ_FUNDAL);
        UIManager.put("TabbedPane.focus", ROZ_CONTUR);
        UIManager.put("Button.background", ROZ_SELECTIE);
        UIManager.put("Button.foreground", ROZ_TEXT);
        UIManager.put("Button.focus", ROZ_CONTUR);
        UIManager.put("ComboBox.background", Color.WHITE);
        UIManager.put("ComboBox.foreground", ROZ_TEXT);
        UIManager.put("ComboBox.selectionBackground", ROZ_SELECTIE);
        UIManager.put("ComboBox.selectionForeground", ROZ_TEXT);
    }

    private JPanel creeazaAntet() {
        JPanel antet = new JPanel(new BorderLayout());
        antet.setBackground(ROZ_ACCENT);
        antet.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        JLabel titlu = new JLabel("Sistem de Management al Scolii");
        titlu.setFont(new Font("SansSerif", Font.BOLD, 18));
        titlu.setForeground(Color.WHITE);

        labelMedieScoala = new JLabel("Media generala a scolii: 0.00");
        labelMedieScoala.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelMedieScoala.setForeground(Color.WHITE);

        antet.add(titlu, BorderLayout.WEST);
        antet.add(labelMedieScoala, BorderLayout.EAST);
        return antet;
    }

    private JPanel creeazaTabElevi() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(ROZ_FUNDAL);
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));

        JPanel baraCautare = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        baraCautare.setBackground(ROZ_FUNDAL);
        JLabel etichetaCautare = new JLabel("Cauta elev dupa nume:");
        etichetaCautare.setForeground(ROZ_TEXT);
        etichetaCautare.setFont(new Font("SansSerif", Font.BOLD, 12));

        campCautare = new JTextField(20);
        stilizeazaCamp(campCautare);
        btnCauta = creeazaButonAlbastru("Cauta");
        btnArataToti = creeazaButonAlbastru("Arata toti");

        baraCautare.add(etichetaCautare);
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
        stilizeazaTabel(tabelElevi);
        tabelElevi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(creeazaScroll(tabelElevi), BorderLayout.CENTER);

        JPanel panouButoane = new JPanel(new GridLayout(2, 4, 8, 8));
        panouButoane.setBackground(ROZ_FUNDAL);
        btnAdaugaElev = creeazaButonGalben("Adauga elev");
        btnDetaliiElev = creeazaButonGalben("Detalii elev");
        btnAdaugaNota = creeazaButonGalben("Adauga nota");
        btnAdaugaAbsenta = creeazaButonGalben("Adauga absenta");
        btnMotiveazaAbsenta = creeazaButonGalben("Motiveaza absenta");
        btnMutaElev = creeazaButonGalben("Muta in alta clasa");
        btnStergeElev = creeazaButonGalben("Sterge elev");
        btnRaportEvaluari = creeazaButonGalben("Raport evaluari");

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
        panel.setBackground(ROZ_FUNDAL);
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));

        zonaResurse = new JTextArea();
        zonaResurse.setEditable(false);
        zonaResurse.setBackground(Color.WHITE);
        zonaResurse.setForeground(ROZ_TEXT);
        zonaResurse.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        zonaResurse.setMargin(new Insets(10, 10, 10, 10));
        panel.add(creeazaScroll(zonaResurse), BorderLayout.CENTER);

        JPanel panouButoane = new JPanel(new GridLayout(1, 4, 8, 8));
        panouButoane.setBackground(ROZ_FUNDAL);
        btnAdaugaProfesor = creeazaButonGalben("Adauga profesor");
        btnAdaugaMaterie = creeazaButonGalben("Adauga materie");
        btnAdaugaSala = creeazaButonGalben("Adauga sala");
        btnAdaugaClasa = creeazaButonGalben("Adauga clasa");

        panouButoane.add(btnAdaugaProfesor);
        panouButoane.add(btnAdaugaMaterie);
        panouButoane.add(btnAdaugaSala);
        panouButoane.add(btnAdaugaClasa);
        panel.add(panouButoane, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel creeazaTabOrar() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(ROZ_FUNDAL);
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));

        JPanel baraFiltru = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        baraFiltru.setBackground(ROZ_FUNDAL);
        JLabel etichetaFiltru = new JLabel("Filtreaza dupa clasa (ex. 10A):");
        etichetaFiltru.setForeground(ROZ_TEXT);
        etichetaFiltru.setFont(new Font("SansSerif", Font.BOLD, 12));

        campFiltruClasa = new JTextField(10);
        stilizeazaCamp(campFiltruClasa);
        btnFiltreazaOrar = creeazaButonAlbastru("Filtreaza");
        btnTotOrarul = creeazaButonAlbastru("Tot orarul");

        baraFiltru.add(etichetaFiltru);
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
        stilizeazaTabel(tabelOrar);
        panel.add(creeazaScroll(tabelOrar), BorderLayout.CENTER);

        JPanel jos = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jos.setBackground(ROZ_FUNDAL);
        btnAdaugaOra = creeazaButonGalben("Adauga ora in orar");
        jos.add(btnAdaugaOra);
        panel.add(jos, BorderLayout.SOUTH);
        return panel;
    }

    ///Stilizare componente

    private JButton creeazaButonGalben(String text) {
        return creeazaButon(text, GALBEN_BUTON, GALBEN_HOVER, GALBEN_TEXT, GALBEN_CONTUR);
    }

    private JButton creeazaButonAlbastru(String text) {
        return creeazaButon(text, ALBASTRU_BUTON, ALBASTRU_HOVER, ALBASTRU_TEXT, ALBASTRU_CONTUR);
    }

    private JButton creeazaButon(String text, Color fundal, Color hover, Color textColor, Color contur) {
        JButton btn = new JButton(text);
        btn.setUI(new BasicButtonUI());
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBackground(fundal);
        btn.setForeground(textColor);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(true);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(contur, 1),
                BorderFactory.createEmptyBorder(7, 14, 7, 14)
        ));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(fundal);
            }
        });
        return btn;
    }

    private void stilizeazaTabel(JTable tabel) {
        tabel.setRowHeight(26);
        tabel.setBackground(Color.WHITE);
        tabel.setForeground(ROZ_TEXT);
        tabel.setSelectionBackground(ROZ_SELECTIE);
        tabel.setSelectionForeground(ROZ_TEXT);
        tabel.setGridColor(ROZ_CARD);
        tabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JTableHeader header = tabel.getTableHeader();
        header.setBackground(ROZ_ACCENT);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setOpaque(true);
    }

    private void stilizeazaCamp(JTextField camp) {
        camp.setBackground(Color.WHITE);
        camp.setForeground(ROZ_TEXT);
        camp.setCaretColor(ROZ_ACCENT);
        camp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROZ_CONTUR, 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
    }

    private JScrollPane creeazaScroll(Component component) {
        JScrollPane scroll = new JScrollPane(component);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(ROZ_CONTUR, 1));
        return scroll;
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
        panel.setBackground(ROZ_FUNDAL);
        JTextField[] campuri = new JTextField[etichete.length];
        for (int i = 0; i < etichete.length; i++) {
            JLabel label = new JLabel(etichete[i]);
            label.setForeground(ROZ_TEXT);
            panel.add(label);
            String initial = (valoriImplicite != null && i < valoriImplicite.length && valoriImplicite[i] != null)
                    ? valoriImplicite[i] : "";
            campuri[i] = new JTextField(initial, 16);
            stilizeazaCamp(campuri[i]);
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
        combo.setBackground(Color.WHITE);
        combo.setForeground(ROZ_TEXT);
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBackground(ROZ_FUNDAL);
        JLabel label = new JLabel(mesaj);
        label.setForeground(ROZ_TEXT);
        panel.add(label);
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
        text.setBackground(Color.WHITE);
        text.setForeground(ROZ_TEXT);
        text.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        text.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, creeazaScroll(text), titlu, JOptionPane.INFORMATION_MESSAGE);
    }

    public void arataInformatie(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Informatie", JOptionPane.INFORMATION_MESSAGE);
    }

    public void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}