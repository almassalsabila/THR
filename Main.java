import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Presentasi> daftarPresentasi = new ArrayList<>();

        int pilihan;

        do {
            System.out.println("\n=== SISTEM JADWAL PRESENTASI KELOMPOK ===");
            System.out.println("1. Tambah Data Presentasi");
            System.out.println("2. Tampilkan Data Presentasi");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.print("ID Kelompok: ");
                    int idKel = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama Kelompok: ");
                    String namaKel = input.nextLine();

                    System.out.print("Ketua Kelompok: ");
                    String ketua = input.nextLine();

                    System.out.print("Jumlah Anggota: ");
                    int jumlah = input.nextInt();
                    input.nextLine();

                    Kelompok kelompok = new Kelompok(idKel, namaKel, ketua, jumlah);

                    System.out.print("ID Presentasi: ");
                    int idPres = input.nextInt();
                    input.nextLine();

                    System.out.print("Topik Presentasi: ");
                    String topik = input.nextLine();

                    System.out.print("Tanggal Presentasi: ");
                    String tanggal = input.nextLine();

                    System.out.print("Jam Presentasi: ");
                    String jam = input.nextLine();

                    System.out.print("Ruangan: ");
                    String ruangan = input.nextLine();

                    JadwalPresentasi jadwal = new JadwalPresentasi(tanggal, jam, ruangan);

                    Presentasi p = new Presentasi(idPres, topik, kelompok, jadwal);

                    daftarPresentasi.add(p);

                    System.out.println("Data berhasil ditambahkan!");
                    break;

                case 2:

                    if (daftarPresentasi.isEmpty()) {
                        System.out.println("Belum ada data presentasi.");
                    } else {
                        for (Presentasi pr : daftarPresentasi) {
                            System.out.println("----------------------------");
                            pr.tampilPresentasi();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 3);

        input.close();
    }
}