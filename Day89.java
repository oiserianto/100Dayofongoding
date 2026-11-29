import java.util.Scanner;
/**
 * Day89 Method non-void
 */
public class Day89 {
    // Method untuk menjumlahkan dua angka
    static int jumlah(int a, int b){
        return a-b;
    }
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);
        
        // Memasukkan angka pertama
        System.out.print("Masukkan angka pertama: ");
        int angka1 = z.nextInt();

        // memasukkan angka kedua
        System.out.print("Masukkan angka kedua: ");
        int angka2 = z.nextInt();

        // Memanggil method dan menyimpan hasilnya
        int hasil= jumlah(angka1, angka2);

        // Menampilkan hasil
        System.out.print("Hasil pengurangan: "+hasil);
    }
}
