public class Kelompok {
    private int idKelompok;
    private String namaKelompok;
    private String ketuaKelompok;
    private int jumlahAnggota;

    public Kelompok(int idKelompok, String namaKelompok, String ketuaKelompok, int jumlahAnggota) {
        this.idKelompok = idKelompok;
        this.namaKelompok = namaKelompok;
        this.ketuaKelompok = ketuaKelompok;
        this.jumlahAnggota = jumlahAnggota;
    }

    public int getIdKelompok() {
        return idKelompok;
    }

    public String getNamaKelompok() {
        return namaKelompok;
    }

    public String getKetuaKelompok() {
        return ketuaKelompok;
    }

    public int getJumlahAnggota() {
        return jumlahAnggota;
    }
}
