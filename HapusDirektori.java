import java.io.File;
import java.util.Scanner;

public class HapusDirektori {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.print("Masukkan path folder yang ingin dihapus: ");
        var pathDir = scanner.nextLine();
        
        var direktori = new File(pathDir);
        
        if (direktori.exists() && direktori.isDirectory()) {
            System.out.println("Folder ditemukan: " + direktori.getAbsolutePath());
            
            File[] isiDir = direktori.listFiles();
            
            if (isiDir != null) {
                System.out.println("Jumlah item dalam folder: " + isiDir.length);
                
                System.out.print("Konfirmasi penghapusan folder ini? (y/n): ");
                String jawaban = scanner.nextLine();
                
                if (jawaban.equalsIgnoreCase("y")) {
                    int jumlahDihapus = 0;
                    
                    for (File item : isiDir) {
                        if (item.isFile()) {
                            if (item.delete()) {
                                System.out.println("Dihapus: " + item.getName());
                                jumlahDihapus++;
                            } else {
                                System.out.println("Tidak bisa menghapus: " + item.getName());
                            }
                        }
                    }
                    
                    if (direktori.delete()) {
                        System.out.println("\nFolder berhasil dihapus!");
                        System.out.println("Total item yang dihapus: " + jumlahDihapus);
                    } else {
                        System.out.println("\nFolder gagal dihapus!");
                        System.out.println("Kemungkinan masih ada item yang tersisa.");
                    }
                } else {
                    System.out.println("Operasi dibatalkan.");
                }
            } else {
                System.out.println("Tidak dapat membaca isi folder.");
            }
        } else {
            System.out.println("Folder tidak ditemukan atau path tidak valid.");
        }
    }
}