package zadatak3.resenja;

public class TestBazaMotocikala {

    public static void main(String[] args) {
        BazaMotocikala b = new BazaMotocikala();

        Motocikl m1 = new Motocikl();
        m1.setMarka("Honda");
        m1.setModel("CB 750 F");
        m1.setKubikaza(748);

        Motocikl m2 = new Motocikl();
        m2.setMarka("Kawasaki");
        m2.setModel("ER 5");
        m2.setKubikaza(498);

        b.unesiUBazu(m1);
        b.unesiUBazu(m2);
        b.ispisi();

        b.upisiUFajlSerijalizacijom();
        b.ucitajIzFajlaDeserijalizacijom();
        b.ispisi();
    }
}