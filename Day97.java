import java.util.Scanner;

/**
 * Day97 Method Rekursif
 */
public class Day97 {
 // Method rekursif
 static void hitung (int n){
    //Kondisi berhenti
    if(n==0) {
        return;
    }
    // Mencetak angka
    System.out.print(n+ " ");
    // Memanggil method kembali
    hitung(n-1);
 }
 public static void main(String[] args) {
    Scanner z = new Scanner(System.in);
    System.out.print("Masukkan angka : ");
    int n = z.nextInt();
    // Memanggil method
    hitung(n);
 }
    
}
