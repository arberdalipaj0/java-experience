package Super;

public class Main {
    //Super ->I referohet klases prind.Perdoret ne konstruktor ose overriden methods.
    public static void main(String[] args) {
Person person=new Person("Arber","Dalipi");
person.showName();
Student student=new Student("Arber","Dalipi",3.00);
student.showGpa();
    }
}
