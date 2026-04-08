public class Mahasiswa07 {
  String nim;
  String nama;
  String prodi;

  Mahasiswa07(String nim, String nama, String prodi) {
    this.nim = nim;
    this.nama = nama;
    this.prodi = prodi;
  }

  String getNim() {
    return nim;
  }

  String getNama() {
    return nama;
  }

  String getProdi() {
    return prodi;
  }

  void tampilMahasiswa() {
    System.out.println("NIM: "+nim+" | Nama: "+nama+" | Prodi: "+prodi);
  }
}
