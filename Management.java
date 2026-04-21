import java.util.ArrayList;
import java.util.Scanner;

public class Management {
    ArrayList<Mahasiswa> dftrMahasiswa = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    public void tambahData(){
        System.out.println("Input Data Mahasiswa Teknologi Informasi PNM");
        System.out.print("Masukan Nama         : ");
        String nama = input.nextLine();
        System.out.print("Masukan Jurusan      : ");
        String jurusan = input.nextLine();
        System.out.print("Masukan NIM          : ");
        String nim = input.nextLine();
        System.out.print("Masukan IPK          : ");
        double ipk = input.nextDouble();
        input.nextLine();

        Mahasiswa mhsPNM = new Mahasiswa(nama, jurusan, nim, ipk);
        dftrMahasiswa.add(mhsPNM);
        System.out.println("DATA MAHASISWA TEKNOLOGI INFORMASI POLITEKNIK NEGERI MADIUN BERHASIL DITAMBAHKAN!");

    }

    public void tampilMahasiswa(){
        if(dftrMahasiswa.isEmpty()){
            System.out.println("DATA MASIH KOSONG!");
        }else{
            System.out.println("DAFTAR MAHASISWA TEKNOLOGI INFORMASI PNM");
            for(Mahasiswa mahasiswa : dftrMahasiswa){
                System.out.println(mahasiswa.toString());
            }
        }
    }

    public Mahasiswa cariMahasiswa(String nim){
        for(Mahasiswa mahasiswa : dftrMahasiswa){
            if(mahasiswa.getNim().equals(nim)){
                return mahasiswa;
            }
        }
        return null;
    }

    public void updateData() {
        System.out.print("Masukan NIM yang akan di update: ");
        String nim = input.nextLine();
        Mahasiswa mahasiswa = cariMahasiswa(nim);

        if(mahasiswa != null){
            System.out.print("Masukan nama baru       : ");
            mahasiswa.setNama(input.nextLine());
            System.out.print("Masukan Jurusan baru    : ");
            mahasiswa.setJurusan(input.nextLine());
            System.out.print("Masukan nim baru        : ");
            mahasiswa.setNim(input.nextLine());
            System.out.print("Masukan ipk baru        : ");
            mahasiswa.setIpk(input.nextDouble());
            input.nextLine();
            System.out.println("Data Berhasil diperbarui!");
        }else{
            System.out.println("DATA TIDAK DITEMUKAN");
        }

    }

    public void hapusData(){
        System.out.print("Masukan NIM yang akan di hapus: ");
        String nim = input.nextLine();
        Mahasiswa mahasiswa = cariMahasiswa(nim);

        if(mahasiswa != null){
            dftrMahasiswa.remove(mahasiswa);
            System.out.println("Data Mahasiswa TI PNM berhasil dihapus");
        }else{
            System.out.println("DATA TIDAK DITEMUKAN!");
        }
    }
}
