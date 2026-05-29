import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BacaFileTanpaCheck {
    public static void main(String[] args) {
        var namaFile = "file_tidak_ada.txt";
        
        System.out.println("Mencoba membuka file...");
        
        try {
            var fileReader = new FileReader(namaFile);
            var bufferedReader = new BufferedReader(fileReader);
            
            var baris = bufferedReader.readLine();
            while (baris != null) {
                System.out.println(baris);
                baris = bufferedReader.readLine();
            }
            
            bufferedReader.close();
            fileReader.close();
            
            System.out.println("File berhasil dibaca.");
        } catch (IOException e) {
            System.err.println("Kesalahan: " + e.getMessage());
            System.err.println("Jenis exception: " + e.getClass().getName());
        }
        
        System.out.println("Eksekusi selesai.");
    }
}