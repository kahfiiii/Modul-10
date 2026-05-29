import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TulisFile1 {

public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Ketik teks yang ingin disimpan: ");
        var inputTeks = scanner.nextLine();

        try (var fileWriter = new FileWriter("test.txt", true)) {
            fileWriter.write(inputTeks);
        } catch (IOException e) {
            System.err.println("Terjadi kesalahan saat menulis file");
        }
    }
}