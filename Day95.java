import java.util.Scanner;

/**
 * Day95 Latihan: menghitung penjumlahan, pengurangan, perkalian  dan pembagian  dengan Method non-void
 */
public class Day95 {
    // method penjumlahan
    static double tambah(double a, double b){
        return a+b;
    }
    // Method pengurangan
    static double kurang(double a, double b){
        return a-b;
    }
    // Method perkalian
    static double kali(double a, double b){
        return a*b;
    }
    // Method pembagian
    static double bagi(double a, double b){
        return a/b;
    }
    public static void main(String[] args) {
        
        Scanner z= new Scanner(System.in);
        System.out.print("Masukkan angka Pertama\t: ");
        double angka1 = z.nextDouble();
        System.out.print("Masukkan angka Kedua\t: ");
        double angka2 = z.nextDouble();

        // Memanggil semua Method
        System.out.println("Penjumlahan\t: "+tambah(angka1, angka2));
        System.out.println("Pengurangan\t: "+kurang(angka1, angka2));
        System.out.println("Perkalian\t: "+kali(angka1, angka2));
        if(angka2 !=0){
            System.out.println("Pembagian\t: "+bagi(angka1, angka2));
        }else{
            System.out.println("Pembagian tidak bisa dengan nol");
        }


    }
}
