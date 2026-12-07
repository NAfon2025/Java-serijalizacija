package zadatak1.resenja;

import java.io.*;

public class IspitniRok {

    // S obzirom da ovu metodu pozivaju druge metode za upisivanje podataka
    // o studentu u dati fajl, umesto da 'interno' razresava izuzetke
    // (koristeci catch blok), metoda baca izuzetak ukoliko dodje do nekog
    // problema pri upisivanju u fajl.
    public void upisiStudenta1(Student s, String nazivFajla)
            throws Exception {
        //Otvaranje fajla za upis celih objekata postupkom
        //serijalizacije.
        try(FileOutputStream fOut = new FileOutputStream(nazivFajla);
            BufferedOutputStream bOut = new BufferedOutputStream(fOut);
            ObjectOutputStream out = new ObjectOutputStream(bOut)) {

            //Student (objekat klase Student) se upisuje u
            //fajl (serijalizuje) pozivanjem metode
            //writeObject.
            out.writeObject(s);
        }
    }

    public void upisiStudenta2(String nazivFajla){
        //ovde ne koristimo try-with-resources jer
        //ulazni tok od tastature ne treba zatvarati.
        try{
            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(System.in));

            Student s = new Student();

            System.out.print("Unesite ime i prezime studenta:");
            s.setImePrezime(br.readLine());

            System.out.print("Unesite broj poena studenta:");
            s.setPoeni(Integer.parseInt(br.readLine()));

            // poziv prethodne metode za upis podataka o
            // studentu u fajl
            upisiStudenta1(s, nazivFajla);

        }catch(Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }

    // S obzirom da ovu metodu pozivaju druge metode za ucitavanje podataka
    // o studentu iz datog fajla, umesto da 'interno' razresava izuzetke
    // (koristeci catch blok), metoda baca izuzetak ukoliko dodje do nekog
    // problema pri ucitavanju iz fajla.
    public Student ucitajStudenta(String nazivFajla) throws Exception {

        //Otvaranje fajla za ucitavanje celih objekata
        //postupkom deserijalizacije.
        try(FileInputStream fIn = new FileInputStream(nazivFajla);
            BufferedInputStream bIn = new BufferedInputStream(fIn);
            ObjectInputStream in = new ObjectInputStream(bIn)) {

            //Student (objekat klase Student) se ucitava iz
            //fajla (deserijalizuje) pozivanjem metode readObject.
            //Metoda readObject vraca objekat klase Object
            //pa je potrebno izvrsiti konverziju u klasu
            //Student.
            return (Student)(in.readObject());
        }
    }

    public void ucitajIIspisiStudente(String fNaziv1, String fNaziv2){
        try {
            //Ucitavanje drugog studenta iz prvog fajla
            Student s1 = ucitajStudenta(fNaziv1);

            //Ucitavanje drugog studenta iz drugog fajla
            Student s2 = ucitajStudenta(fNaziv2);

            System.out.println(s1);
            System.out.println(s2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ucitajIIspisiProsek(String fNaziv1, String fNaziv2){
        try{
            Student s1 = ucitajStudenta(fNaziv1);
            Student s2 = ucitajStudenta(fNaziv2);

            int prosek = (s1.getPoeni()+s2.getPoeni())/2;
            System.out.println("Prosecan broj poena je: "+prosek);
        } catch (Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }
}
