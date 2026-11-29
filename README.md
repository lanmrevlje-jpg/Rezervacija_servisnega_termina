# IT servis – Rezervacija termina

## 1. Opis projekta

Projekt predstavlja Android aplikacijo za rezervacijo termina v IT servisu. Uporabniku omogoča izbiro naprave, vrste posega, datuma in ure obiska ter vnos osebnih podatkov in opisa težave.

Namen aplikacije je omogočiti enostavno izpolnjevanje obrazca in potrjevanje rezervacije.

## 2. Uporabljene tehnologije

- **Android Studio** – razvojno okolje.
- **Java** – programski jezik za delovanje aplikacije.
- **XML** – izdelava uporabniškega vmesnika.
- **strings.xml** – shranjevanje besedil aplikacije.

## 3. Funkcionalnosti aplikacije

Aplikacija omogoča:

- Izbiro naprave.
- Izbiro vrste posega s pomočjo Spinner elementa.
- Izbiro datuma s pomočjo DatePickerDialog.
- Izbiro ure s pomočjo TimePickerDialog.
- Izbiro načina kontakta (e-pošta, telefonski klic ali SMS).
- Vnos imena, e-pošte in telefonske številke.
- Vnos opisa težave.
- Preverjanje pravilnosti in izpolnjenosti podatkov.
- Prikaz povzetka rezervacije.
- Potrditev ali preklic rezervacije.

## 4. Preverjanje podatkov

Pred potrditvijo rezervacije aplikacija preveri, ali so izpolnjena vsa obvezna polja.

Preveri tudi:
- Pravilnost oblike e-poštnega naslova.
- Ali je izbran datum.
- Ali je izbrana ura.
- Ali je izbran način kontakta.
- Ali izbrani termin ni v preteklosti.

Če podatki niso pravilno izpolnjeni, aplikacija uporabnika opozori z obvestilom Toast ali z opozorilom pri vnosnem polju.

## 5. Potrditev rezervacije

Ko uporabnik pravilno izpolni obrazec, se odpre pogovorno okno AlertDialog.

V njem se prikaže povzetek rezervacije, ki vsebuje:
- Izbrano napravo.
- Vrsto posega.
- Ime uporabnika.
- Datum in uro termina.
- Način kontakta.

Uporabnik lahko izbere:
- **POTRDI** – prikaže se obvestilo o uspešni oddaji rezervacije.
- **PREKLIČI** – pogovorno okno se zapre, uporabnik pa ostane na obrazcu.

## 6. Slike
<img width="205" height="430" alt="rezervacija1" src="https://github.com/user-attachments/assets/88677f0f-b890-4ca2-9bd4-2934f4902fdb" />
<img width="205" height="430" alt="rezervacija2" src="https://github.com/user-attachments/assets/d93c55cc-c304-4227-8ec8-190bd10e3322" />
<img width="205" height="430" alt="rezervacija3" src="https://github.com/user-attachments/assets/52fdc565-7fe7-4756-95c5-cd0d4ec90e48" />
<img width="205" height="430" alt="rezervacija4" src="https://github.com/user-attachments/assets/81d8e7ab-15f6-45d7-9d39-8db9b4f3e28d" />
<img width="205" height="430" alt="rezervacija5" src="https://github.com/user-attachments/assets/9f7285f6-9791-4675-9541-15fa16bdbcc3" />




