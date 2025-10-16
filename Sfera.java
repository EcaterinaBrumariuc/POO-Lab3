public class Sfera extends Figura3D {
    private double raza;

    public Sfera(double raza) {
        super("Sfera");
        this.raza = raza;
    }

    public double getRaza() {
        return raza;
    }

    public void setRaza(double raza) {
        this.raza = raza;
    }

    public double calculVolum() {
        return (4.0 / 3.0) * Math.PI * Math.pow(raza, 3);
    }

    public void afisareInfo() {
        System.out.println("Figura: " + getNume() + ", Raza: " + raza + ", Volum: " + calculVolum());
    }
}
