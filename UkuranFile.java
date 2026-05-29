import java.io.File;
import java.util.Scanner;

public class UkuranFile {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.print("Masukkan nama berkas: ");
        var namaFile = scanner.nextLine();
        
        var berkas = new File(namaFile);
        
        if (berkas.exists() && berkas.isFile()) {
            long totalByte = berkas.length();
            double totalKB = totalByte / 1024.0;
            double totalMB = totalKB / 1024.0;
            
            if (totalMB >= 1) {
                System.out.printf("Besar berkas: %.2f MB\n", totalMB);
            } else {
                System.out.printf("Besar berkas: %.2f KB\n", totalKB);
            }
            
            // Informasi tambahan
            System.out.printf("(Rincian: %d bytes)\n", totalByte);
        } else {
            System.out.println("Berkas tidak ditemukan atau bukan sebuah file");
        }
    }
}