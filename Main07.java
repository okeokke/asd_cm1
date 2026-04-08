import java.util.Scanner;

public class Main07 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int pilihan;

    Mahasiswa07[] daftarMahasiswa = new Mahasiswa07[3];
    daftarMahasiswa[0] = new Mahasiswa07("22001", "Andi", "Teknik Informatika");
    daftarMahasiswa[1] = new Mahasiswa07("22002", "Budi", "Teknik Informatika");
    daftarMahasiswa[2] = new Mahasiswa07("22003", "Citra", "Sistem Informasi Bisnis");

    Buku07[] daftarBuku = new Buku07[4];
    daftarBuku[0] = new Buku07("B001", "Algoritma", 2020);
    daftarBuku[1] = new Buku07("B002", "Basis Data", 2019);
    daftarBuku[2] = new Buku07("B003", "Pemrograman", 2021);
    daftarBuku[3] = new Buku07("B004", "Fisika", 2024);

    Peminjaman07[] daftarPeminjaman = new Peminjaman07[5];
    daftarPeminjaman[0] = new Peminjaman07(daftarMahasiswa[0], daftarBuku[0], 7);
    daftarPeminjaman[1] = new Peminjaman07(daftarMahasiswa[1], daftarBuku[1], 3);
    daftarPeminjaman[2] = new Peminjaman07(daftarMahasiswa[2], daftarBuku[2], 10);
    daftarPeminjaman[3] = new Peminjaman07(daftarMahasiswa[2], daftarBuku[3], 6);
    daftarPeminjaman[4] = new Peminjaman07(daftarMahasiswa[0], daftarBuku[1], 4);

    do {
      System.out.println("=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
      System.out.println("1. Tampilkan Mahasiswa");
      System.out.println("2. Tampilkan Buku");
      System.out.println("3. Tampilkan Peminjaman");
      System.out.println("4. Urutkan Berdasarkan Denda");
      System.out.println("5. Cari Berdasarkan NIM");
      System.out.println("0. Keluar");
      System.out.print("Pilih: ");
      pilihan = sc.nextInt(); sc.nextLine();
      System.out.println();

      switch (pilihan) {
        case 1:
          tampilkanMahasiswa(daftarMahasiswa);
          break;
        case 2:
          tampilkanBuku(daftarBuku);
          break;
        case 3:
          tampilkanPeminjaman(daftarPeminjaman);
          break;
        case 4:
          urutkanDenda(daftarPeminjaman);
          break;
        case 5:
          cariPeminjamanByNIM(daftarPeminjaman, sc);
          break;
        case 0:
          System.out.println("Terima kasih!");
          break;
        default:
          System.out.println("Pilihan tidak valid!");
      }
      System.out.println();
    } while (pilihan!=0);

    sc.close();
  }

  static void tampilkanMahasiswa(Mahasiswa07[] daftarMahasiswa) {
    System.out.println("Daftar Mahasiswa:");
    for (int i=0; i<daftarMahasiswa.length; i++) {
      daftarMahasiswa[i].tampilMahasiswa();
    }
  }

  static void tampilkanBuku(Buku07[] daftarBuku) {
    System.out.println("Daftar Buku:");
    for (int i=0; i<daftarBuku.length; i++) {
      daftarBuku[i].tampilBuku();
    }
  }

  static void tampilkanPeminjaman(Peminjaman07[] daftarPeminjaman) {
    System.out.println("Data Peminjaman:");
    for (int i=0; i<daftarPeminjaman.length; i++) {
      daftarPeminjaman[i].tampilPeminjaman();
    }
  }

  static void urutkanDenda(Peminjaman07[] daftarPeminjaman) {
    Peminjaman07[] tempPeminjaman = new Peminjaman07[daftarPeminjaman.length];
    for (int i=0; i<daftarPeminjaman.length; i++) {
      tempPeminjaman[i] = daftarPeminjaman[i];
    }

    for (int i=1; i<tempPeminjaman.length; i++) {
      Peminjaman07 key = tempPeminjaman[i];
      int j = i-1;
      while (j>=0 && tempPeminjaman[j].getDenda()<key.getDenda()) {
        tempPeminjaman[j+1] = tempPeminjaman[j];
        j--;
      }
      tempPeminjaman[j+1] = key;
    }

    System.out.println("Setelah diurutkan (Denda terbesar):");
    for (int i=0; i<tempPeminjaman.length; i++) {
      tempPeminjaman[i].tampilPeminjaman();
    }
  }

  static void cariPeminjamanByNIM(Peminjaman07[] daftarPeminjaman, Scanner sc) {
    System.out.print("Masukkan NIM: ");
    String nimCari = sc.nextLine();

    Peminjaman07[] tempPeminjaman = new Peminjaman07[daftarPeminjaman.length];
    for (int i=0; i<daftarPeminjaman.length; i++) {
      tempPeminjaman[i] = daftarPeminjaman[i];
    }

    for (int i=1; i<tempPeminjaman.length; i++) {
      Peminjaman07 key = tempPeminjaman[i];
      int j = i-1;
      while (j>=0 && tempPeminjaman[j].getNimMahasiswa().compareTo(key.getNimMahasiswa())>0) {
        tempPeminjaman[j+1] = tempPeminjaman[j];
        j--;
      }
      tempPeminjaman[j+1] = key;
    }

    int low = 0;
    int high = tempPeminjaman.length-1;
    boolean ditemukan = false;

    while (low<=high) {
      int mid = (low+high)/2;
      String nimMid = tempPeminjaman[mid].getNimMahasiswa();

      if (nimMid.equals(nimCari)) {
        System.out.println("Data ditemukan:");
        int kiri = mid;
        while (kiri>0 && tempPeminjaman[kiri-1].getNimMahasiswa().equals(nimCari)) {
          kiri--;
        }
        int kanan = mid;
        while (kanan<tempPeminjaman.length-1 && tempPeminjaman[kanan+1].getNimMahasiswa().equals(nimCari)) {
          kanan++;
        }
        for (int i=kiri; i<=kanan; i++) {
          tempPeminjaman[i].tampilPeminjaman();
        }
        ditemukan = true;
        break;
      } else if (nimMid.compareTo(nimCari)<0) {
        low = mid+1;
      } else {
        high = mid-1;
      }
    }

    if (!ditemukan) {
      System.out.println("Data peminjaman dengan NIM "+nimCari+" tidak ditemukan.");
    }
  }
}
