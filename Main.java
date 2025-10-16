public class Main {
    public static void main(String[] args) {
        Cerc cerc = new Cerc(5);
        Dreptunghi dreptunghi = new Dreptunghi(4, 6);
        Cub cub = new Cub(3);
        Sfera sfera = new Sfera(2);

        cerc.afisareInfo();
        dreptunghi.afisareInfo();
        cub.afisareInfo();
        sfera.afisareInfo();
    }
}
