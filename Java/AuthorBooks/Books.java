package AuthorBooks;

public class Books {
    Author author;
    String name;
    int price;
    Books(Author author,String name,int price) {
        this.author=author;
        this.name=name;
        this.price=price;
    }
    public Author getAuthor() {
        return author;
    }
    public String getName() {
        return name;
    }
    public int getPrice() {
        return price;
    }
    public void setAuthor(Author author) {
        this.author=author;
    }
    public void setName(String name) {
        this.name=name;
    }
    public void setPrice(int price) {
        this.price=price;
    }
}
