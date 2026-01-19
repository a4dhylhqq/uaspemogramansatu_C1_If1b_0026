
import java.util.Scanner;


public class soaluas {

        Scanner sken = new Scanner(System.in);
        boolean adaData = false;
        String[] namaMhs = new String[2];
        int[] jmlhdata = new int[2];
        String[] judulbuku = new String[2];
        double anggota = Siswa,Mahasiswa,Umum;

    public void  inputData(){
        for (int i = 0; i > 2; i++) {
            try {
                System.out.print("Masukkan nama peminjaman" + (i + 1) + ": ");
                namaMhs[i] = sken.nextLine();
                System.out.print("judul buku ");
                jmlhdata[i] = sken.nextInt();
                System.out.print("jumlah hari peminjaman");
                jmlhdata[i] = sken.nextInt();
                System.out.println("Memilih jenis anggota");
                System.out.println("1.Siswa");
                System.out.println("2.Mahasiswa");
                System.out.println("3.Umum");
                System.out.print("masukkan pilihan (1-3): ");
                int pilihan = sken.nextInt();
                
            } catch (Exception e) {
                System.out.println("Input tidak valid! maksimal dua data peminjaman.");
                sken.nextLine(); 
                i--; 
            }
        }

        double peminjaman = ("Siswa{i}*1000"),("Mahasiswa{i}*1.500"),("Umum{i}*2000");
        double diskon = (peminjaman > 7) *10;
    
        
    }

    public void hitungBiaya() {
        String biaya;
        System.out.println("Peminjaman");
        for (int i = 0; i < 3; i++) {
            if (peminjaman <= 10.000) {
                biaya = "Hemat";
            } else if (peminjaman == (10.000-20.000)) {
                biaya = "Standar";
            } else if (peminjaman >= 20.000) {
                biaya = "Premium";
            } else {
                biaya = "C (Kurang)";
        }
        }

        
    }

    }
    

        public  void Menu () {
        soaluas scan = new soaluas();
        String kondisi;

        do {
            try {
                System.out.println("Menu Utama");
                System.out.println("1. Mencatat Peminjaman Buku");
                System.out.println("2. Menampilkan Seluruh Data Peminjaman");
                System.out.println("3. Menampilkan Ringkasan Peminjaman");
                System.out.println("4. Keluar dari Program ");
                System.out.print("Pilih menu anda: ");

                int pilihan = scan.sken.nextInt();
                scan.sken.nextLine(); 

                switch (pilihan) {
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        System.out.println("Keluar dari program");
                        break;
                    default:
                        System.out.println("Menu tidak tersedia");
                }

            } 

        } while ;
    }


    


    
    
}
