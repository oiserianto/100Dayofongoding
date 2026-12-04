import java.util.Scanner;

/**
 * Day94 Latihan: Mencetak berdasarkan parameter Method void
 */
public class Day94 {
    // Mencetak Void dengan tiga parameter
    static void biodata(String nama, int umur,String alamat){

        // Mencetak data berdasarkan parameter
        System.out.println("\n=== BIODATA ===");
        System.out.println("Nama\t: "+ nama);
        System.out.println("Umur\t: "+ umur+" Tahun");
        System.out.println("Alamat\t: "+ alamat);
    }
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);

        // Memasukkan data
        System.out.print("Masukkan nama\t: ");
        String nama = z.nextLine();

        System.out.print("Masukkan Umur\t: ");
        int umur = z.nextInt();
        z.nextLine();
        System.out.print("Masukkan alamat\t: ");
        String alamat = z.nextLine();
        // Mengirim data ke method
        biodata(nama, umur, alamat);
    }
}
