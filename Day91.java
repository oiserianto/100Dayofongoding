import java.util.Scanner;
/**
 * Day91 Keyword method
 */
public class Day91 {
    // Method untuk menghitung luas
    static int luas(int panjang, int lebar){
        return panjang*lebar;
    }
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);
        System.out.print("Masukkan Panjang\t: ");
        int panjang = z.nextInt();
        System.out.print("Masukkan lebar\t\t: ");
        int lebar = z.nextInt();
        // Memanggil method dan menerima hasilnya
        int hasil = luas(panjang, lebar);
        System.out.println("Luas : "+hasil);
    }
}
