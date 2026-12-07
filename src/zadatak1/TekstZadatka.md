Zadatak 1

Napisati klasu Student koja može da bude serijalizovana (može da bude sačuvana u fajl kao objekat) i ima:
- Privatni atribut imePrezime.
- Privatni atribut poeni (ceo broj).
- Javne get i set metode za ove atribute. Nedozvoljene vrednosti za imePrezime je null String, a broj poena mora biti u rasponu 0-100. U slučaju unosa ovih vrednosti, potrebno je baciti izuzetak sa odgovarajućom porukom.
- Redefinisanu toString metodu klase Object koja vraća String sa svim podacima o studentu uz odgovarajuću poruku.

Napraviti klasu IspitniRok koja ima:
- Javnu metodu koja kao prvi parametar prima objekat klase Student i serijalizacijom ga upisuje u fajl čiji se naziv prosleđuje kao drugi parametar metode.
- Javnu metodu koja sa tastature učitava podatke o studentu i serijalizacijom ih upisuje u fajl čiji se naziv prosleđuje kao parametar metode.
- Javnu metodu koja deserijalizacijom učitava podatke o studentu iz fajla čiji se naziv prosleđuje kao parametar metode. Učitani objekat metoda vraća kao svoju povratnu vrednost.
- Javnu metodu koja deserijalizacijom učitava podatke o dva studenta iz fajlova čiji se nazivi prosleđuju kao parametri metode i ispisuje učitane podatke na ekranu.
- Javnu metodu koja deserijalizacijom učitava podatke o dva studenta iz fajlova čiji se nazivi prosleđuju kao parametri metode i ispisuje na ekranu prosečan broj poena.

Napraviti klasu TestIspitniRok koja kreira jedan objekat klase IspitniRok i testira njegove metode.