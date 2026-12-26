# Sistem de management al unei școli

## Autor
- Iluk Evelyn

## Descriere
Aplicație desktop realizată în **Java** cu interfață grafică **Java Swing**, structurată pe arhitectura **Model-View-Controller (MVC)**, pentru gestionarea activității unei școli: elevi, profesori, materii, săli, clase, note, absențe și orar.

## Funcționalități
- **Elevi, note și absențe:** adăugare elev, căutare după nume, afișarea detaliilor (note pe materii și absențe), mutare în altă clasă, ștergere, adăugare note și absențe (cu dată aleasă sau automat data curentă) și motivarea absențelor.
- **Raport evaluări:** afișarea centralizată a mediilor și calificativelor pentru clase, elevi și situațiile pe materii.
- **Resurse școlare:** adăugare și vizualizare profesori, materii, săli (capacitate între 1 și 40 de locuri, implicit 40) și clase (cu profesor diriginte).
- **Orar:** adăugare ore de curs cu sortare automată (Luni–Vineri, după ora de început), filtrare după clasă și detectare automată a conflictelor (sală, profesor sau clasă ocupată).
- **Statistici:** calcul automat al mediei pe materie, mediei generale a elevului, mediei clasei, calificativelor și mediei generale a școlii.

## Structura proiectului
```text
src/
── exceptions/
   ── DateInvalideException.java
   ── EntitateNegasitaException.java
── model/
   ── Persoana.java          (clasă abstractă)
   ── Evaluabil.java         (interfață)
   ── Elev.java              (extends Persoana, implements Evaluabil)
   ── Profesor.java          (extends Persoana)
   ── Clasa.java             (implements Evaluabil)
   ── SituatieMaterie.java   (implements Evaluabil)
   ── Materie.java
   ── Nota.java
   ── Absenta.java
   ── Sala.java
   ── OraCurs.java
   ── Orar.java
── service/
   ── ScoalaService.java
── view/
   ── ScoalaView.java
── controller/
   ── ScoalaController.java
── Main.java
```

## Concepte POO aplicate

- **Încapsulare:** atribute `private`, validări în constructori și setteri și returnarea copiilor listelor interne.
- **Moștenire și abstractizare:** clasa abstractă `Persoana`, extinsă de `Elev` și `Profesor`.
- **Polimorfism și interfețe:** interfața `Evaluabil`, implementată de `SituatieMaterie`, `Elev` și `Clasa`, utilizată prin referințe polimorfice (`Map<String, Evaluabil>`) în raportul de evaluări.
- **Supraîncărcare (*overloading*):** metodele `adaugaNotaElev` și `adaugaAbsentaElev` din `ScoalaService` (cu sau fără parametru de dată) și constructorul clasei `Sala` (capacitate implicită 40).
- **Suprascriere (*overriding*):** metodele din `Evaluabil`, `Persoana` și `toString()`.
- **Colecții generice și excepții personalizate:** `List`, `Map` (`LinkedHashMap`), `DateInvalideException` și `EntitateNegasitaException`.
- **Arhitectură MVC:** separarea clară între logica aplicației (`model`, `service`), interfața grafică (`view`) și gestionarea evenimentelor (`controller`).

## Cerințe, compilare și rulare

- **Clasa principală:** `Main` (`src/Main.java`)
- **Dependențe:** nu necesită biblioteci externe (Java Swing este inclus).

La pornire, aplicația încarcă câteva date demonstrative (profesori, materii, săli, clase, elevi, note, o absență și ore în orar), după care permite adăugarea, modificarea și ștergerea datelor direct din interfață.
