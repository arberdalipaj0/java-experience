package AuthorBooks;

public class Main {
    public static void main(String[] args) {
        Author autor1 = new Author("George Orwell", 47, "Male");
        System.out.println("Te dhenat per autorin e pare: ");
        System.out.println("                       ");
        System.out.println("Emri: " + autor1.getEmri());
        System.out.println("Mosha: "+autor1.getMosha());
        System.out.println("Gjinia: "+autor1.getGjinia());
        autor1.setEmri("Marcel Proust");
        Books book=new Books(autor1,"Animal Farm",7);
        book.setName("In search of lost times");
        System.out.println("                              ");
        System.out.println("Te dhenat per librin: ");
        System.out.println("                               ");
        System.out.println("Autori: "+book.getAuthor().getEmri());
        System.out.println("Emri i librit: "+book.getName());
        System.out.println("Cmimi: "+book.getPrice()+" $");


    }
}
