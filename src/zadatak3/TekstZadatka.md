Zadatak 3

Napraviti javnu klasu Motocikl koja može da bude serijalizovana i ima:
- Privatni atribut marka.
- Privatni atribut model.
- Privatni atribut kubikaza koja predstavlja broj kubika motocikla (ceo broj).
- Odgovarajuće javne get i set metode za ove atribute. Nedozvoljene vrednosti, a atribute marka i model su null String-ovi, a kubikaža mora biti veća od nule. U slučaju unosa ovih nedozvoljenih vrednosti, potrebno je baciti izuzetak sa odgovarajućom porukom.
- Redefinisanu toString metodu klase Object koja vraća String sa svim podacima o motociklu uz odgovarajuću poruku.
- Redefinisanu equals metodu klase Object koja kao parametar dobija objekat klase Object. Metoda prvo proverava da li je unet objekat klase Motocikl, pa ako nije, baca izuzetak sa odgovarajućom porukom. Ova metoda vraća true ako je vrednost atributa marka, model i kubikaza jednaka marki, modelu i kubikazi motocikla koji je unet kao parametar. U suprotnom, metoda vraća false.

Napraviti javnu klasu BazaMotocikala koja ima:
- Privatni atribut motocikli koji predstavlja listu objekata klase Motocikl.
- Javni konstruktor koji inicijalizuje atribut motocikli.
- Javnu metodu unesiUBazu koja kao parametar prima objekat klase Motocikl i unosi ga u listu. Unošenje se vrši samo ako uneta vrednost nije null i ako u bazi već ne postoji isti motocikl. U suprotnom, baca se izuzetak sa odgovarajućom porukom.
- Javnu metodu koja upisuje (serijalizuje) sve motocikle iz baze u fajl „motocikli.out“.
- Javnu metodu koja učitava (deserijalizuje) sve motocikle iz fajla „motocikli.out“ i puni bazu. Pre učitavanja je potrebno izbrisati bazu.
- Javnu metodu ispisi koja na ekranu ispisuje podatke o svim motociklima.

Napraviti klasu TestBazaMotocikala koja kreira objekat klase BazaMotockala i poziva njegove metode.