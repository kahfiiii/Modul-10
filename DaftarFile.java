import java.io.File;
import java.util.Scanner;

public class DaftarFile {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.print("Masukkan path folder: ");
        var pathDir = scanner.nextLine();
        
        var direktori = new File(pathDir);
        
        if (direktori.exists() && direktori.isDirectory()) {
            System.out.println("\nIsi folder: " + direktori.getAbsolutePath());
            System.out.println("=".repeat(60));
            
            String[] isiDir = direktori.list();
            
            if (isiDir != null && isiDir.length > 0) {
                int nomor = 1;
                for (String item : isiDir) {
                    System.out.println(nomor + ". " + item);
                    nomor++;
                }
                System.out.println("\nJumlah: " + isiDir.length + " file/folder");
            } else {
                System.out.println("Folder tidak memiliki isi");
            }
        } else {
            System.out.println("Folder tidak ditemukan atau path tidak valid");
        }
    }
}