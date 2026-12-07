package zadatak3.resenja;

import java.io.Serializable;

public class Motocikl implements Serializable{

    private String marka;
    private String model;
    private int kubikaza;

    public int getKubikaza() {
        return kubikaza;
    }

    public void setKubikaza(int kubikaza) {
        if (kubikaza <= 0)
            throw new RuntimeException("Kubikaza mora biti veca od nule");

        this.kubikaza = kubikaza;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        if (marka == null)
            throw new RuntimeException("Marka ne sme biti null");
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null)
            throw new RuntimeException("Model ne sme biti null");
        this.model = model;
    }

    public String toString(){
        return "Marka: "+marka+" Model: "+model+" Kubikaza: "+kubikaza;
    }

    public boolean equals(Object o){
        if (!(o instanceof Motocikl))
            throw new RuntimeException("Morate uneti objekat klase Motocikl");
        Motocikl m = (Motocikl)(o);
        if (marka.equals(m.getMarka())&&
                (model.equals(m.getModel()))&&
                kubikaza == m.getKubikaza()) return true;
        else return false;
    }
}
