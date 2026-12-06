import java.util.Scanner;

/**
 * Day96 Latihan: Menghitung luas Persegi dengan method Non-void berdasarkan parameternya
 */
public class Day96 {
    
    static int luas(int luas){
        Scanner z = new Scanner(System.in);
        System.out.print("Masukkan panjang sisi : ");
        luas = z.nextInt();
        System.out.print("Luas Persegi : ");
        return luas*luas;
    }
    public static void main(String[] args) {
        System.out.print(luas(0));
    }
}
