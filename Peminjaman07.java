public class Peminjaman07 {
  Mahasiswa07 mhs;
  Buku07 buku;
  int lamaPinjam;
  int batasPinjam = 5;
  int terlambat;
  int denda;

  Peminjaman07(Mahasiswa07 mhs, Buku07 buku, int lamaPinjam) {
    this.mhs = mhs;
    this.buku = buku;
    this.lamaPinjam = lamaPinjam;
    this.terlambat = 0;
    this.denda = 0;
    hitungDenda();
  }

  String getNimMahasiswa() {
    return mhs.getNim();
  }

  int getDenda() {
    return denda;
  }

  int getTerlambat() {
    return terlambat;
  }

  int getLamaPinjam() {
    return lamaPinjam;
  }

  Mahasiswa07 getMahasiswa() {
    return mhs;
  }

  Buku07 getBuku() {
    return buku;
  }

  void hitungDenda() {
    if (lamaPinjam>batasPinjam) {
      terlambat = lamaPinjam-batasPinjam;
      denda = terlambat*2000;
    } else {
      terlambat = 0;
      denda = 0;
    }
  }

  void tampilPeminjaman() {
    System.out.println(mhs.getNama()+" | "+buku.getJudul()+
      " | Lama: "+lamaPinjam+
      " | Terlambat: "+terlambat+
      " | Denda: "+denda);
  }
}
