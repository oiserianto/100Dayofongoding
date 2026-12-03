import java.util.Scanner;
/**
 * Day93 Latihan: Mencetak dengan Method Void
 */
public class Day93 {
    static void perkenalan(String nama, int umur){
        System.out.println("Nama: "+nama);
        System.out.println("Umur: "+umur);
        System.out.println("=== Sampai Jumpa di Day 94 ===");
    }
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);
        // Memasukkan data
        System.out.print("Masukkan nama : ");
        String nama = z.nextLine();

        System.out.print("Masukkan umur : ");
        int umur = z.nextInt();
        // Memanggil method
        perkenalan(nama, umur);
    }
}
