package zadatak1.resenja;

public class TestIspitniRok {

    public static void main(String[] args) {
        IspitniRok ir = new IspitniRok();

        Student s1 = new Student();
        s1.setImePrezime("Zika Lazic");
        s1.setPoeni(100);

        try {
            ir.upisiStudenta1(s1, "student1.out");
            ir.upisiStudenta2("student2.out");

            ir.ucitajIIspisiStudente("student1.out", "student2.out");
            ir.ucitajIIspisiProsek("student1.out", "student2.out");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}