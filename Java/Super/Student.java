package Super;

public class Student extends Person{
    double gpa;
    Student(String emri,String mbiemri,double gpa) {
        super(emri,mbiemri);
        this.gpa=gpa;
    }
    void showGpa() {
        System.out.println("Gpa e "+emri+" eshte "+gpa);
    }
}
