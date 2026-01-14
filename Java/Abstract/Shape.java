package Abstract;

public abstract class Shape {
    abstract double area();  //Metode abstracte,do te thote qe ne klasat femije te klases abstract duhet te implementohet.
    void display() {
        System.out.println("Kjo eshte nje forme");  //Metode konkrete,klasat e tjera e trashegojne.
    }
}
//Interface nderkohe,nje klase mund te kete dy prinder qe jane Abstract,pra mund te implementoje dy metoda.