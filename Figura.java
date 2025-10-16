public class Figura {
    private String nume;

    public Figura(String nume) {
        this.nume = nume;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void afisareInfo() {
        System.out.println("Figura: " + nume);
    }
}
