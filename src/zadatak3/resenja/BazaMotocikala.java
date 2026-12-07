package zadatak3.resenja;

import java.io.*;
import java.util.*;

public class BazaMotocikala {

    private LinkedList<Motocikl> motocikli;

    public BazaMotocikala(){
        motocikli = new LinkedList <Motocikl> ();
    }

    public void unesiUBazu(Motocikl m1){
        if (m1==null) throw new RuntimeException("Motocikl je null");

        if (motocikli.contains(m1))
            throw new RuntimeException("Taj motocikl se vec nalazi u bazi");
        motocikli.add(m1);
    }

    public void upisiUFajlSerijalizacijom(){
        try(FileOutputStream fOut =new FileOutputStream("motocikli.out");
            BufferedOutputStream bOut = new BufferedOutputStream(fOut);
            ObjectOutputStream out = new ObjectOutputStream(bOut)) {

            for(int i=0;i<motocikli.size();i++)
                out.writeObject(motocikli.get(i));
        }catch(Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }

    public void ucitajIzFajlaDeserijalizacijom(){
        try(FileInputStream fIn = new FileInputStream("motocikli.out");
            BufferedInputStream bIn = new BufferedInputStream(fIn);
            ObjectInputStream in = new ObjectInputStream(bIn)) {

            motocikli.clear();
            try{
                while (true){
                    Motocikl m = (Motocikl)(in.readObject());
                    motocikli.add(m);
                }
            }catch(EOFException e){}
        }catch(Exception e){
            System.out.println("Greska: "+e.getMessage());
        }
    }

    public void ispisi(){
        for (int i=0; i<motocikli.size();i++)
            System.out.println(motocikli.get(i));
    }
}
