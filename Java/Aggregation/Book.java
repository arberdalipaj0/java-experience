package Aggregation;

public class Book {
    String title;
    int pages;
    Book(String title,int pages) {
        this.title=title;
        this.pages=pages;
    }
    public void display() {
        System.out.println("Titulli: "+title+" ,Numri i faqeve: "+pages);
    }
}
