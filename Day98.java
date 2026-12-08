import java.util.Scanner;
/**
 * Day98 Latihan deretan fibonacci dari 1-N dengan Method Rekursif
 */
public class Day98 {
  // Method rekursif untuk menghitung Fibonacci
  static int fibonacci (int n){
    // Kondisi dasar pertama
    if(n==1){
      return 1;
    }
    // Kondisi dasar kedua
    if(n==2){
      return 1;
    }
    // Memanggil method fibonacci kembali
    return fibonacci(n-1)+fibonacci(n-2);
  }
  public static void main(String[] args) {
    Scanner z = new Scanner(System.in);

    // Meminta pengguna memasukkan jumlah deret
    System.out.print("Masukkkan jumlah deret : ");
    int jumlahderet = z.nextInt();

    // Memeriksa input pengguna
    if(jumlahderet <=0){
      System.out.println("Jumlah deret harus lebih dari 0");

    }else{
      // Menampilkan deret Fibonacci
      for (int i=1; i<=jumlahderet; i++){

        //memanggil method fibonacci
        System.out.print(fibonacci(i)+" ");
      }
    }
  }
  
}
