public class Travel {

    private String rute;
    private Mobil mobil;
    private Karyawan supir;
    private int biaya;

    public Travel(String rute, Mobil mobil, Karyawan supir, int biaya) {
        this.rute = rute;
        this.mobil = mobil;
        this.supir = supir;
        this.biaya = biaya;
    }

    public void printInfo() {

        System.out.println("Rute: " + rute);
        System.out.println("Biaya: Rp " + biaya);

        System.out.println("\nMobil:");
        mobil.printInfo();

        System.out.println("Supir:");
        supir.printInfo();

        System.out.println("--------------------------");
    }
}
