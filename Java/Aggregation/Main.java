package Aggregation;

public class Main {
    //Aggregation ->Represents a "has-a" relationship between objects.
    //One object contains another object as part of its structure,but the contained object can also act independendntly
public static void main(String[] args) {
    Book book1=new Book("In search of lost times",1520);
    Book book2=new Book("Brothers Karamazov",673);
    Book book3=new Book("War and Peace",2300);
    Book[] books={book1,book2,book3};
    for(int i=0;i<books.length;i++) {
      books[i].display();
    }
Library librari=new Library("Libraria Lezha",books);  //Mban  objektin book.
}

}
