import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PemotongFile {
    public static void main(String[] args) {

        System.out.println("Working Directory: " + new File("").getAbsolutePath());

        Scanner input = new Scanner(System.in);
        Queue<String> queue = new LinkedList<>();

        System.out.print("Masukkan nama file (contoh: data.txt): ");
        String fileName = input.nextLine();

        try {
            Scanner fileReader = new Scanner(new File(fileName));

            while (fileReader.hasNextLine()) {
                queue.add(fileReader.nextLine());
            }

            fileReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan");
            return;
        }

        System.out.print("Masukkan jumlah baris per bagian: ");
        int barisPerBagian = input.nextInt();

        int bagian = 1;

        System.out.println("\n= HASIL PEMOTONGAN FILE =");

        while (!queue.isEmpty()) {
            System.out.println("\n- Bagian " + bagian + " -");

            for (int i = 0; i < barisPerBagian && !queue.isEmpty(); i++) {
                System.out.println(queue.poll());
            }

            bagian++;
        }

        System.out.println("\nPemotongan file selesai!");
    }
}
