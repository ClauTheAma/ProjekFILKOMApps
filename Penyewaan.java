public class Penyewaan {

    private Mobil mobil;
    private int lamaSewa;
    private int biaya;
    private Karyawan supir;

    public Penyewaan(Mobil mobil, int lamaSewa, int biaya, Karyawan supir) {
        this.mobil = mobil;
        this.lamaSewa = lamaSewa;
        this.biaya = biaya;
        this.supir = supir;
    }

    public void printInfo() {
        System.out.println("Mobil:");
        mobil.printInfo();

        System.out.println("Supir:");
        supir.printInfo();

        System.out.println("Lama Sewa: " + lamaSewa + " hari");
        System.out.println("Total Biaya: Rp " + biaya);

        System.out.println("--------------------------");
    }
}
