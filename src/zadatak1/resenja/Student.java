package zadatak1.resenja;

import java.io.Serializable;

public class Student implements Serializable {

    private String imePrezime;
    private int poeni;

    public String getImePrezime() {
        return imePrezime;
    }

    public void setImePrezime(String imePrezime) {
        if (imePrezime == null)
            throw new RuntimeException("Ime i prezime ne sme biti null");
        this.imePrezime = imePrezime;
    }

    public int getPoeni() {
        return poeni;
    }

    public void setPoeni(int poeni) {
        if (poeni<0 || poeni>100) throw new RuntimeException(
                "Broj poena mora biti u rasponu 1-100");
        this.poeni = poeni;
    }

    public String toString(){
        return "Ime i prezime: "+imePrezime+" Broj poena: "+poeni;
    }
}
