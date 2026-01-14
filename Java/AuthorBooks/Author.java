package AuthorBooks;

public class Author {
    private String emri;
    private int mosha;
    private String gjinia;
    public Author(String emri,int mosha,String gjinia) {
        this.emri=emri;
        this.mosha=mosha;
        this.gjinia=gjinia;
    }
    public String getEmri() {
        return emri;
    }
    public int getMosha() {
        return mosha;
    }
    public String getGjinia() {
        return gjinia;
    }
    public void setEmri(String emri) {
        this.emri=emri;
    }
    public void setMosha(int mosha) {
        this.mosha=mosha;
    }
    public void setGjinia(String gjinia) {
        this.gjinia=gjinia;
    }
}
