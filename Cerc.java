public class Cerc extends Figura2D {
    private double raza;

    public Cerc(double raza) {
        super("Cerc");
        this.raza = raza;
    }

    public double getRaza() {
        return raza;
    }

    public void setRaza(double raza) {
        this.raza = raza;
    }

    public double calculArie() {
        return Math.PI * raza * raza;
    }

    public void afisareInfo() {
        System.out.println("Figura: " + getNume() + ", Raza: " + raza + ", Aria: " + calculArie());
    }
}
