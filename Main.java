import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Karyawan[] karyawan = new Karyawan[7];
        Mobil[] mobil = new Mobil[7];
        Travel[] travel = new Travel[7];
        Penyewaan[] pemesanan = new Penyewaan[7];

        int jumlahKaryawan = 0;
        int jumlahMobil = 0;
        int jumlahTravel = 0;
        int jumlahPemesanan = 0;

        while (true) {
            System.out.println("=== FILKOM Tour and Travel ===");
            System.out.println("1. Input Karyawan");
            System.out.println("2. Input Mobil");
            System.out.println("3. Lihat Karyawan");
            System.out.println("4. Lihat Mobil");
            System.out.println("5. Pemesanan Travel");
            System.out.println("6. Penyewaan Mobil");
            System.out.println("7. Lihat History Travel");
            System.out.println("8. Lihat History Penyewaan");
            System.out.println("9. Hapus Data");
            System.out.println("10. Keluar");
            System.out.print("Masukkan Pilihan Anda: ");

            int pilih;
            if (input.hasNextInt()) {
                pilih = input.nextInt();
                input.nextLine();
            } else {
                input.nextLine();
                System.out.println("Masukkan angka yang valid!");
                continue;
            }

            if (pilih == 10) {
                System.out.println("Berhasil Keluar dari Aplikasi.");
                break;
            }

            // ======================================
            // 1. INPUT KARYAWAN
            // ======================================
            if (pilih == 1) {

                int jumlah;
                while (true) {
                    System.out.print("Masukkan jumlah data karyawan: ");
                    if (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Masukkan angka yang valid.");
                        continue;
                    }
                    jumlah = input.nextInt();
                    input.nextLine();

                    if (jumlahKaryawan == 0 && jumlah < 3) {
                        System.out.println("Input pertama minimal 3.");
                        continue;
                    }
                    if (jumlahKaryawan + jumlah > 7) {
                        System.out.println("Melebihi kapasitas. Sisa kuota: " + (7 - jumlahKaryawan));
                        continue;
                    }
                    break;
                }

                for (int i = 0; i < jumlah; i++) {
                    Karyawan k = new Karyawan();

                    System.out.println("Data Karyawan ke-" + (jumlahKaryawan + 1));

                    System.out.print("Nama: ");
                    k.setNama(input.nextLine());

                    System.out.print("Alamat: ");
                    k.setAlamat(input.nextLine());

                    System.out.print("No Telp: ");
                    k.setNoTelp(input.nextLine());

                    System.out.println("Pilih Jenis Kelamin:");
                    System.out.println("1. Laki-laki");
                    System.out.println("2. Perempuan");
                    System.out.print("Pilih: ");
                    int jk = input.nextInt();
                    input.nextLine();

                    k.setJenisKelamin(jk == 1 ? "Laki-laki" : "Perempuan");

                    // kategori valid
                    String kategori = "";
                    while (true) {
                        System.out.println("Pilih Kategori Karyawan:");
                        System.out.println("1. Supir Travel");
                        System.out.println("2. Supir Rentcar");
                        System.out.println("3. Admin");
                        System.out.print("Pilih: ");
                        int kt = input.nextInt();
                        input.nextLine();

                        if (kt == 1) kategori = "Supir Travel";
                        else if (kt == 2) kategori = "Supir Rentcar";
                        else if (kt == 3) kategori = "Admin";
                        else {
                            System.out.println("Kategori tidak valid.");
                            continue;
                        }
                        break;
                    }

                    k.setKategori(kategori);

                    System.out.println("=== Daftar Behaviour Karyawan ===");
                    System.out.println("1. makan");
                    System.out.println("2. minum");
                    System.out.println("3. jaga shift");
                    System.out.println("4. bermain");
                    System.out.println("5. membersihkan");

                    System.out.print("Jumlah behaviour: ");
                    int b = input.nextInt();
                    input.nextLine();

                    String[] list = new String[b];
                    for (int x = 0; x < b; x++) {
                        System.out.print("Pilih behaviour ke-" + (x + 1) + ": ");
                        int pilihB = input.nextInt();
                        input.nextLine();

                        if (pilihB == 1) list[x] = "makan";
                        else if (pilihB == 2) list[x] = "minum";
                        else if (pilihB == 3) list[x] = "jaga shift";
                        else if (pilihB == 4) list[x] = "bermain";
                        else if (pilihB == 5) list[x] = "membersihkan";
                        else list[x] = "tidak diketahui";
                    }

                    k.setBehaviour(list);

                    karyawan[jumlahKaryawan] = k;
                    jumlahKaryawan++;
                }

            }

            // ======================================
            // 2. INPUT MOBIL
            // ======================================
            else if (pilih == 2) {
                int jumlah;
                while (true) {
                    System.out.print("Masukkan jumlah data mobil: ");
                    if (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Masukkan angka yang valid.");
                        continue;
                    }
                    jumlah = input.nextInt();
                    input.nextLine();

                    if (jumlahMobil == 0 && jumlah < 3) {
                        System.out.println("Input pertama minimal 3.");
                        continue;
                    }
                    if (jumlahMobil + jumlah > 7) {
                        System.out.println("Melebihi kapasitas. Sisa kuota: " + (7 - jumlahMobil));
                        continue;
                    }
                    break;
                }

                for (int i = 0; i < jumlah; i++) {
                    Mobil m = new Mobil();

                    System.out.println("Data Mobil ke-" + (jumlahMobil + 1));

                    System.out.print("No Plat: ");
                    m.setNoPlat(input.nextLine());

                    System.out.print("Merk: ");
                    m.setMerk(input.nextLine());

                    System.out.print("Warna: ");
                    m.setWarna(input.nextLine());

                    System.out.print("Tahun: ");
                    m.setTahun(input.nextInt());
                    input.nextLine();

                    System.out.print("Biaya Sewa per Hari: ");
                    m.setBiayaSewa(input.nextInt());
                    input.nextLine();

                    System.out.println("=== Behaviour Mobil ===");
                    System.out.println("1. maju");
                    System.out.println("2. mundur");
                    System.out.println("3. belok kiri");
                    System.out.println("4. belok kanan");
                    System.out.println("5. start engine");
                    System.out.println("6. stop engine");
                    System.out.println("7. parkir");
                    System.out.println("8. berjalan");

                    System.out.print("Jumlah behaviour: ");
                    int b = input.nextInt();
                    input.nextLine();

                    String[] list = new String[b];
                    for (int x = 0; x < b; x++) {
                        System.out.print("Pilih behaviour ke-" + (x + 1) + ": ");
                        int pilihB = input.nextInt();
                        input.nextLine();

                        if (pilihB == 1) list[x] = "maju";
                        else if (pilihB == 2) list[x] = "mundur";
                        else if (pilihB == 3) list[x] = "belok kiri";
                        else if (pilihB == 4) list[x] = "belok kanan";
                        else if (pilihB == 5) list[x] = "start engine";
                        else if (pilihB == 6) list[x] = "stop engine";
                        else if (pilihB == 7) list[x] = "parkir";
                        else if (pilihB == 8) list[x] = "berjalan";
                        else list[x] = "unknown";
                    }

                    m.setBehaviour(list);

                    mobil[jumlahMobil] = m;
                    jumlahMobil++;
                }
            }

            // ======================================
            // 3. LIHAT KARYAWAN
            // ======================================
            else if (pilih == 3) {
                if (jumlahKaryawan == 0) {
                    System.out.println("Belum ada data karyawan.");
                } else {
                    for (int i = 0; i < jumlahKaryawan; i++) {
                        System.out.println("Karyawan ke-" + (i + 1));
                        karyawan[i].printInfo();
                    }
                }
            }

            // ======================================
            // 4. LIHAT MOBIL
            // ======================================
            else if (pilih == 4) {
                if (jumlahMobil == 0) {
                    System.out.println("Belum ada data mobil.");
                } else {
                    for (int i = 0; i < jumlahMobil; i++) {
                        System.out.println("Mobil ke-" + (i + 1));
                        mobil[i].printInfo();
                    }
                }
            }

            // ======================================
            // 5. PEMESANAN TRAVEL
            // ======================================
            else if (pilih == 5) {

                if (jumlahMobil == 0 || jumlahKaryawan == 0) {
                    System.out.println("Data tidak lengkap (mobil / karyawan).");
                    continue;
                }

                String[] ruteList = {
                    "Surabaya - Malang",
                    "Madura - Malang",
                    "Banyuwangi - Malang",
                    "Situbondo - Malang",
                    "Tulungagung - Malang"
                };

                int[] hargaTravel = {200000, 230000, 300000, 280000, 220000};

                for (int i = 0; i < ruteList.length; i++) {
                    System.out.println((i + 1) + ". " + ruteList[i] + " (Rp " + hargaTravel[i] + ")");
                }

                System.out.print("Pilih rute: ");
                int r = input.nextInt();
                input.nextLine();

                if (r < 1 || r > ruteList.length) {
                    System.out.println("Rute tidak tersedia!");
                    continue;
                }

                // pilih supir travel
                System.out.println("=== Pilih Supir Travel ===");
                int indexSupir = -1;

                for (int i = 0; i < jumlahKaryawan; i++) {
                    if (karyawan[i].getKategori().equals("Supir Travel")) {
                        System.out.println((i + 1) + ". " + karyawan[i].getNama());
                    }
                }

                System.out.print("Pilih supir: ");
                indexSupir = input.nextInt() - 1;
                input.nextLine();

                if (indexSupir < 0 || indexSupir >= jumlahKaryawan ||
                    !karyawan[indexSupir].getKategori().equals("Supir Travel")) {
                    System.out.println("Supir tidak valid.");
                    continue;
                }

                // pilih mobil
                System.out.println("=== Pilih Mobil ===");
                for (int i = 0; i < jumlahMobil; i++) {
                    System.out.println((i + 1) + ". " + mobil[i].getNoPlat() + " (" + mobil[i].getWarna() + ")");
                }

                System.out.print("Pilih mobil: ");
                int m = input.nextInt() - 1;
                input.nextLine();

                if (m < 0 || m >= jumlahMobil) {
                    System.out.println("Mobil tidak tersedia!");
                    continue;
                }

                Travel t = new Travel(ruteList[r - 1], mobil[m], karyawan[indexSupir], hargaTravel[r - 1]);
                travel[jumlahTravel] = t;
                jumlahTravel++;

                System.out.println("=== Travel Berhasil Dipesan ===");
                t.printInfo();
            }

            // ======================================
            // 6. PENYEWAAN MOBIL
            // ======================================
            else if (pilih == 6) {

                if (jumlahMobil == 0 || jumlahKaryawan == 0) {
                    System.out.println("Data belum lengkap.");
                    continue;
                }

                System.out.println("=== Pilih Supir Rentcar ===");
                int indexSupir = -1;
                for (int i = 0; i < jumlahKaryawan; i++) {
                    if (karyawan[i].getKategori().equals("Supir Rentcar")) {
                        System.out.println((i + 1) + ". " + karyawan[i].getNama());
                    }
                }

                System.out.print("Pilih supir: ");
                indexSupir = input.nextInt() - 1;
                input.nextLine();

                if (indexSupir < 0 || indexSupir >= jumlahKaryawan ||
                    !karyawan[indexSupir].getKategori().equals("Supir Rentcar")) {
                    System.out.println("Supir tidak valid.");
                    continue;
                }

                System.out.println("=== Daftar Mobil ===");
                for (int i = 0; i < jumlahMobil; i++) {
                    System.out.println((i + 1) + ". " + mobil[i].getNoPlat() + " (" + mobil[i].getWarna() + ")");
                }

                System.out.print("Pilih mobil: ");
                int m = input.nextInt() - 1;
                input.nextLine();

                if (m < 0 || m >= jumlahMobil) {
                    System.out.println("Mobil tidak valid!");
                    continue;
                }

                System.out.print("Masukkan lama sewa (hari): ");
                int hari = input.nextInt();
                input.nextLine();

                int biaya = hari * mobil[m].getBiayaSewa();

                Penyewaan p = new Penyewaan(mobil[m], hari, biaya, karyawan[indexSupir]);
                pemesanan[jumlahPemesanan] = p;
                jumlahPemesanan++;

                System.out.println("=== Penyewaan Berhasil ===");
                p.printInfo();
            }

            // ======================================
            // 7. HISTORY TRAVEL
            // ======================================
            else if (pilih == 7) {
                if (jumlahTravel == 0) {
                    System.out.println("Belum ada pemesanan travel.");
                } else {
                    for (int i = 0; i < jumlahTravel; i++) {
                        System.out.println("Travel ke-" + (i + 1));
                        travel[i].printInfo();
                    }
                }
            }

            // ======================================
            // 8. HISTORY PENYEWAAN
            // ======================================
            else if (pilih == 8) {
                if (jumlahPemesanan == 0) {
                    System.out.println("Belum ada penyewaan.");
                } else {
                    for (int i = 0; i < jumlahPemesanan; i++) {
                        System.out.println("Sewa ke-" + (i + 1));
                        pemesanan[i].printInfo();
                    }
                }
            }

            // ======================================
            // 9. HAPUS DATA
            // ======================================
            else if (pilih == 9) {

                System.out.println("1. Hapus Karyawan");
                System.out.println("2. Hapus Mobil");
                System.out.print("Pilih: ");
                int h = input.nextInt();
                input.nextLine();

                if (h == 1) {
                    if (jumlahKaryawan == 0) {
                        System.out.println("Tidak ada karyawan.");
                        continue;
                    }

                    for (int i = 0; i < jumlahKaryawan; i++) {
                        System.out.println((i + 1) + ". " + karyawan[i].getNama());
                    }

                    System.out.print("Pilih data yang ingin dihapus: ");
                    int del = input.nextInt() - 1;
                    input.nextLine();

                    if (del < 0 || del >= jumlahKaryawan) {
                        System.out.println("Index salah.");
                        continue;
                    }

                    for (int i = del; i < jumlahKaryawan - 1; i++) {
                        karyawan[i] = karyawan[i + 1];
                    }
                    jumlahKaryawan--;
                    System.out.println("Karyawan berhasil dihapus.");

                } else if (h == 2) {
                    if (jumlahMobil == 0) {
                        System.out.println("Tidak ada mobil.");
                        continue;
                    }

                    for (int i = 0; i < jumlahMobil; i++) {
                        System.out.println((i + 1) + ". " + mobil[i].getNoPlat() + " (" + mobil[i].getWarna() + ")");
                    }

                    System.out.print("Pilih data yang ingin dihapus: ");
                    int del = input.nextInt() - 1;
                    input.nextLine();

                    if (del < 0 || del >= jumlahMobil) {
                        System.out.println("Index salah.");
                        continue;
                    }

                    for (int i = del; i < jumlahMobil - 1; i++) {
                        mobil[i] = mobil[i + 1];
                    }
                    jumlahMobil--;
                    System.out.println("Mobil berhasil dihapus.");
                } else {
                    System.out.println("Pilihan tidak valid.");
                }
            }

            else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }
}
