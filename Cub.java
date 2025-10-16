public class Cub extends Figura3D {
    private double latura;

    public Cub(double latura) {
        super("Cub");
        this.latura = latura;
    }

    public double getLatura() {
        return latura;
    }

    public void setLatura(double latura) {
        this.latura = latura;
    }

    public double calculVolum() {
        return latura * latura * latura;
    }

    public void afisareInfo() {
        System.out.println("Figura: " + getNume() + ", Latura: " + latura + ", Volum: " + calculVolum());
    }
}
