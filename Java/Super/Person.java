package Super;

public class Person {
    String emri;
    String mbiemri;
    Person(String emri,String mbiemri) {
        this.emri=emri;
        this.mbiemri=mbiemri;
    }
    void showName() {
        System.out.println("Ju jeni "+emri+ "  " +mbiemri);
    }
}
