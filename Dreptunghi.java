public class Dreptunghi extends Figura2D {
    private double lungime;
    private double latime;

    public Dreptunghi(double lungime, double latime) {
        super("Dreptunghi");
        this.lungime = lungime;
        this.latime = latime;
    }

    public double getLungime() {
        return lungime;
    }

    public void setLungime(double lungime) {
        this.lungime = lungime;
    }

    public double getLatime() {
        return latime;
    }

    public void setLatime(double latime) {
        this.latime = latime;
    }

    public double calculArie() {
        return lungime * latime;
    }

    public void afisareInfo() {
        System.out.println("Figura: " + getNume() + ", Lungime: " + lungime + ", Lățime: " + latime + ", Aria: " + calculArie());
    }
}
