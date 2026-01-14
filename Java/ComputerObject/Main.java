package ComputerObject;

public class Main {
    public static void main(String[] args) {
        Kompjuter komp1=new Kompjuter("Hp",2014,300,50);
        Kompjuter komp2=new Kompjuter("Apple",2016,400,49);
        System.out.println("Te dhenat per comp1: ");
        System.out.println("Firma: "+komp1.firma);
        System.out.println("Vitprodhimi: "+komp1.vitprodhimi);
        System.out.println("Cmimi: "+komp1.cmimi);
        System.out.println("Shpejtesia: "+komp1.shpejtsia);
        System.out.println("                  ");
        System.out.println("Te dhenat per comp2: ");
        System.out.println("Firma: "+komp2.firma);
        System.out.println("Vitprodhimi: "+komp2.vitprodhimi);
        System.out.println("Cmimi: "+komp2.cmimi);
        System.out.println("Shpejtesia: "+komp2.shpejtsia);
        System.out.println("Kompjuteri 1 eshte = me komp2? "+komp1.krahaso(komp2));
        System.out.println("Kush eshte me i shpejte komp1 apo komp2? ");
        System.out.println("Kompjuteri me i shpejte eshte: "+komp1.krahaso1(komp2));
    }
}
