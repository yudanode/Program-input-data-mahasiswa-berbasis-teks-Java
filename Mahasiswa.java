public class Mahasiswa {
    private String nama,jurusan, nim;
    private double ipk;

    
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public Mahasiswa(String nama, String jurusan, String nim, double ipk){
        this.nama = nama;
        this.jurusan = jurusan;
        this.nim = nim;
        this.ipk = ipk;
    }

    // harus to string beb...
    @Override
    public String toString(){ 
        return "Nama: " + nama + " | Jurusan: " + jurusan + " | nim: " + nim + " | IPK: " + ipk;
    }

    


}
