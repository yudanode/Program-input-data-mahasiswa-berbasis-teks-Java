import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Management managementMahasiswa = new Management();
        Scanner inputMHS = new Scanner(System.in);
        int pilihan = 0;

        while (pilihan != 6) {
            System.out.println("Aplikasi Management Mahasiswa TI Politeknik Negeri Madiun");
            System.out.println("1. Tambah Data Mahasiswa");
            System.out.println("2. Tampilkan Data Mahasiswa");
            System.out.println("3. Cari Data Mahasiswa");
            System.out.println("4. Update Data Mahasiwa");
            System.out.println("5. Hapus Data Mahasiswa");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu (1-6): ");
            pilihan = inputMHS.nextInt();
            inputMHS.nextLine();

            switch (pilihan) {
                case 1:
                    managementMahasiswa.tambahData();
                    break;
                case 2:
                    managementMahasiswa.tampilMahasiswa();
                    break;
                case 3:
                    System.out.println("Masukan NIM: ");
                    String cariNim = inputMHS.nextLine();
                    Mahasiswa mahasiswa = managementMahasiswa.cariMahasiswa(cariNim);

                    if (mahasiswa != null) {
                        System.out.println("Data Ditemukan: " + mahasiswa.toString());
                    } else {
                        System.out.println("Data Mahasiswa tidak ditemukan!");
                    }
                    break;
                case 4:
                    managementMahasiswa.updateData();
                    break;
                case 5:
                    managementMahasiswa.hapusData();
                case 6:
                    System.out.println("Keluar dari aplikasi");
                    break;
                default:
                    System.out.println("Pilihan Tidak Valid!");
            }
        }
          

    }
}
