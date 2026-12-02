import java.util.Scanner;
/**
 * Day92 Method ceil(), floor() dan round()
 */
public class Day92 {
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);
        // Memasukkan angka desimal
        System.out.print("Masukkan angka desimal: ");
        double angka = z.nextDouble();
        // Membulatkan keatas 
        System.out.println("Ceil: "+Math.ceil(angka));
        // membulatkan kebawah
        System.out.println("Floor: "+Math.floor(angka));
        // Membulatkan ke angka terdekat
        System.out.println("Round: "+Math.round(angka));
    }
}
