public class Karyawan {

    private String nama;
    private String alamat;
    private String noTelp;
    private String jenisKelamin;
    private String kategori;
    private String[] behaviour;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setBehaviour(String[] behaviour) {
        this.behaviour = behaviour;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public void printInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Alamat: " + alamat);
        System.out.println("No Telp: " + noTelp);
        System.out.println("Jenis Kelamin: " + jenisKelamin);
        System.out.println("Kategori: " + kategori);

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
