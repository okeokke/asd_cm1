public class Buku07 {
  String kodeBuku;
  String judul;
  int tahunTerbit;

  Buku07(String kodeBuku, String judul, int tahunTerbit) {
    this.kodeBuku = kodeBuku;
    this.judul = judul;
    this.tahunTerbit = tahunTerbit;
  }

  String getKodeBuku() {
    return kodeBuku;
  }

  String getJudul() {
    return judul;
  }

  int getTahunTerbit() {
    return tahunTerbit;
  }

  void tampilBuku() {
    System.out.println("Kode: "+kodeBuku+" | Judul: "+judul+" | Tahun: "+tahunTerbit);
  }
}
