Zadatak 2

Napisati klasu Knjiga koja može da bude serijalizovana (može da bude sačuvana u fajl kao objekat) i ima:
- Privatni atribut naslov.
- Privatni atribut ISBN (String).
- Privatni atribut autor.
- Javne get i set metode za ove atribute. Nedozvoljene vrednosti za sva tri atributa su null String-ovi. U slučaju unosa ovih vrednosti, potrebno je baciti izuzetak sa odgovarajućom porukom.
- Redefinisanu metodu toString klase Object koja vraća String sa svim podacima o knjizi uz odgovarajući tekst.
- Redefinisanu equals metodu klase Object koja kao parametar dobija objekat klase Object. Metoda prvo proverava da li je uneti objekat klase Knjiga, pa ako nije baca izuzetak. Metoda vraća true ako su ISBN i ISBN unete knjige jednaki. Ako ISBN i ISBN unete knjige nisu jednaki metoda vraća false.

Napraviti klasu Biblioteka koja ima:
- Privatni atribut knjige koji predstavlja listu objekata klase Knjiga. Ovu listu je potrebno odmah inicijalizovati.
- Javnu metodu koja sa tastature učitava sve podatke o knjizi i dodaje novu knjigu u biblioteku. Dodavanje se vrši samo ako u biblioteci već ne postoji knjiga sa istim ISBN. Ako knjiga sa istim ISBN postoji, potrebno je baciti izuzetak sa odgovarajućom porukom.
- Javnu metodu koja upisuje (serijalizuje) sve knjige iz biblioteke u fajl „biblioteka.out“.
- Javnu metodu koja učitava (deserijalizuje) sve knjige iz fajla „biblioteka.out“ i puni biblioteku. Pre učitavanja je potrebno izbrisati listu knjiga biblioteke.
- Javnu metodu koja na ekranu ispisuje sadržaj biblioteke. Ako je biblioteka prazna, ispisuje se poruka o tome.

Napraviti klasu TestBiblioteka koja kreira jedan objekat klase Biblioteka i poziva njegove metode.