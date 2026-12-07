package zadatak2.resenja;

public class TestBiblioteka {

    public static void main(String[] args) {
        Biblioteka b = new Biblioteka();

        b.ucitajKnjiguSaTastature();
        b.ucitajKnjiguSaTastature();
        b.ucitajKnjiguSaTastature();
        b.upisiUFajlSerijalizacijom();
        b.ispisi();

        b.ucitajIzFajlaDeserijalizacijom();
        b.ispisi();
    }
}