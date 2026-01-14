package Inheritance;

public class Main {
    //Inheritance ->Nje klase trashegon metodat dhe atributet e nje klase tjeter.(Child<-Parent)
    public static void main(String[] args) {
//Nese nje klase B ka trashegimi nga nje klase prind A nje metode apo variabel x,Dhe nese nje klase tjeter C ka trashegimi nga klasa B disa metoda apo variabla,klasa C do mund te trashegoje edhe metodat apo variablat e klases A.
Dog dog=new Dog();
Cat cat=new Cat();
dog.eat();
cat.eat();
System.out.println(dog.isAlive);

    }
}
