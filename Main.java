// Interface Kinerja
interface Kinerja {
    void deskripsiKerja();
}

// Kelas induk Pegawai
class Pegawai {
    // Atribut private (Enkapsulasi)
    private String nama;
    private int usia;
    private String jabatan;
    
    // Konstruktor
    public Pegawai(String nama, int usia, String jabatan) {
        this.nama = nama;
        this.usia = usia;
        this.jabatan = jabatan;
    }
    
    // Getter dan Setter (Enkapsulasi)
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public int getUsia() {
        return usia;
    }
    
    public void setUsia(int usia) {
        this.usia = usia;
    }
    
    public String getJabatan() {
        return jabatan;
    }
    
    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }
    
    // Method untuk menampilkan biodata
    public void tampilkanBiodata() {
        System.out.println("Nama    : " + nama);
        System.out.println("Usia    : " + usia + " tahun");
        System.out.println("Jabatan : " + jabatan);
    }
}

// Kelas turunan PegawaiTetap (Inheritance)
class PegawaiTetap extends Pegawai implements Kinerja {
    
    // Konstruktor
    public PegawaiTetap(String nama, int usia, String jabatan) {
        super(nama, usia, jabatan); // Memanggil konstruktor parent
    }
    
    // Override method deskripsiKerja (Polimorfisme)
    @Override
    public void deskripsiKerja() {
        System.out.println("Pegawai tetap bekerja full-time dan memiliki tunjangan.");
    }
}

// Kelas turunan PegawaiKontrak (Inheritance)
class PegawaiKontrak extends Pegawai implements Kinerja {
    
    // Konstruktor
    public PegawaiKontrak(String nama, int usia, String jabatan) {
        super(nama, usia, jabatan); // Memanggil konstruktor parent
    }
    
    // Override method deskripsiKerja (Polimorfisme)
    @Override
    public void deskripsiKerja() {
        System.out.println("Pegawai kontrak bekerja sesuai durasi perjanjian.");
    }
}

// Kelas Main
public class Main {
    public static void main(String[] args) {
        // ASCII Art Header
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║                                        ║");
        System.out.println("║    ____  _____   __  __    _    _ _    ║");
        System.out.println("║   |  _ \\|_   _| |  \\/  |  / \\  | | |   ║");
        System.out.println("║   | |_) | | |   | |\\/| | / _ \\ | | |   ║");
        System.out.println("║   |  __/  | |   | |  | |/ ___ \\| |_|   ║");
        System.out.println("║   |_|     |_|   |_|  |_/_/   \\_\\___/   ║");
        System.out.println("║                                        ║");
        System.out.println("║           Sistem Biodata Pegawai       ║");
        System.out.println("║                                        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
        
        // Membuat objek PegawaiTetap
        PegawaiTetap pegawai1 = new PegawaiTetap("Emir", 30, "Programmer");
        
        // Membuat objek PegawaiKontrak
        PegawaiKontrak pegawai2 = new PegawaiKontrak("Rasyid", 24, "Staff Marketing");
        
        // Menampilkan biodata Pegawai Tetap
        System.out.println("=== Data Pegawai Tetap ===");
        pegawai1.tampilkanBiodata();
        pegawai1.deskripsiKerja();
        
        System.out.println();
        
        // Menampilkan biodata Pegawai Kontrak
        System.out.println("=== Data Pegawai Kontrak ===");
        pegawai2.tampilkanBiodata();
        pegawai2.deskripsiKerja();
        
        // Penutup
        System.out.println("\n==============================================");
        System.out.println("Terima kasih sudah bekerja di perusahaan");
        System.out.println("         PT Maju Bersama");
        System.out.println("==============================================");
    }
}