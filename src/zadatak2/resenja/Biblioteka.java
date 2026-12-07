package zadatak2.resenja;

import java.io.*;
import java.util.LinkedList;

public class Biblioteka {

    private LinkedList<Knjiga> knjige = new LinkedList <Knjiga>();

    public void ucitajKnjiguSaTastature(){

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));
        try{
            Knjiga k = new Knjiga();

            System.out.print("Unesite naslov knjige: ");
            k.setNaslov(br.readLine());

            System.out.print("Unesite autora knjige: ");
            k.setAutor(br.readLine());

            System.out.print("Unesite ISBN knjige: ");
            k.setISBN(br.readLine());

            if (knjige.contains(k))
                throw new RuntimeException(
                        "Ta knjiga vec postoji u biblioteci");

            knjige.add(k);
        }catch (Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }

    public void upisiUFajlSerijalizacijom(){
        //Otvaranje fajla za upis celih objekata postupkom
        //serijalizacije.
        try(FileOutputStream fOut = new FileOutputStream("biblioteka.out");
        BufferedOutputStream bOut = new BufferedOutputStream(fOut);
        ObjectOutputStream out = new ObjectOutputStream(bOut)) {

            //Prolazi se kroz listu knjiga i svaka knjiga
            //(objekat klase Knjiga) se upisuje u fajl
            //(serijalizuje) pozivanjem metode writeObject.
            for(int i=0;i<knjige.size();i++)
                out.writeObject(knjige.get(i));

        }catch(Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }

    public void ucitajIzFajlaDeserijalizacijom(){
        //Otvaranje fajla za ucitavanje celih objekata
        //postupkom deserijalizacije.
        try(FileInputStream fIn = new FileInputStream("biblioteka.out");
            BufferedInputStream bIn = new BufferedInputStream(fIn);
            ObjectInputStream in = new ObjectInputStream(bIn)) {

            //Brisanje liste knjiga.
            knjige.clear();

            //Prolazi se kroz fajl i svaka knjiga
            //(objekat klase Knjiga) se ucitava iz fajla
            //(deserijalizuje) pozivanjem metode readObject.
            //Metoda readObject vraca objekat klase Object
            //pa je potrebno izvrsiti konverziju u klasu
            //Knjiga. Jedini nacin da se nadje kraj fajla
            //je da se saceka da metoda readObject baci
            //izuzetak. Zbog toga je while petlja za ucitavanje
            //uokvirena u try-catch blok.
            try{
                while (true){
                    Knjiga k = (Knjiga)(in.readObject());
                    knjige.add(k);
                }
            }catch(EOFException e){}

        }catch(Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }

    public void ispisi(){
        if (knjige.size() == 0)
            System.out.println("Bibilioteka je prazna");
        else{
            for (int i=0;i<knjige.size();i++)
                System.out.println(knjige.get(i));
        }
    }
}
