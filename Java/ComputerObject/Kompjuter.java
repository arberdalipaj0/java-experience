package ComputerObject;

public class Kompjuter {
    String firma;
    int vitprodhimi;
    double cmimi;
    int shpejtsia;

    Kompjuter(String firma, int vitprodhimi, double cmimi, int shpejtsia) {
        this.firma = firma;
        this.vitprodhimi = vitprodhimi;
        this.cmimi = cmimi;
        this.shpejtsia = shpejtsia;
    }

    //Get dhe Set
    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    public int getVitprodhimi() {
        return vitprodhimi;
    }

    public void setVitprodhimi(int vitprodhimi) {
        this.vitprodhimi = vitprodhimi;
    }

    public double getCmimi() {
        return cmimi;
    }

    public void setCmimi(double cmimi) {
        this.cmimi = cmimi;
    }

    public int getShpejtsia() {
        return shpejtsia;
    }

    public void setShpejtsia(int shpejtsia) {
        this.shpejtsia = shpejtsia;
    }

    public boolean krahaso(Kompjuter k) {
        if (this.firma.equals(k.firma) && this.shpejtsia == k.shpejtsia) {
            return true;
        }
        return false;
    }

    public Kompjuter krahaso1(Kompjuter k) {
        if (this.shpejtsia > k.shpejtsia) {
            return this;
        }
        return k;
    }
}
