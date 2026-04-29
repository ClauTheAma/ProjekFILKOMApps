public class Mobil {

    private String noPlat;
    private String merk;
    private String warna;
    private int tahun;
    private int biayaSewa;
    private String[] behaviour;

    public void setNoPlat(String noPlat) {
        this.noPlat = noPlat;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public void setTahun(int tahun) {
        this.tahun = tahun;
    }

    public void setBiayaSewa(int biayaSewa) {
        this.biayaSewa = biayaSewa;
    }

    public void setBehaviour(String[] behaviour) {
        this.behaviour = behaviour;
    }

    public String getNoPlat() {
        return noPlat;
    }

    public String getWarna() {
        return warna;
    }

    public int getBiayaSewa() {
        return biayaSewa;
    }

    public void printInfo() {

        System.out.println("No Plat: " + noPlat);
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
        System.out.println("Tahun: " + tahun);
        System.out.println("Biaya Sewa per Hari: Rp " + biayaSewa);

        if (behaviour == null || behaviour.length == 0) {
            System.out.println("Behaviour: Tidak ada behaviour.");
        } else {
            System.out.print("Behaviour: ");
            for (int i = 0; i < behaviour.length; i++) {
                System.out.print(behaviour[i]);
                if (i < behaviour.length - 1) System.out.print(", ");
            }
            System.out.println();
        }

        System.out.println("--------------------------");
    }
}
