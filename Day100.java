import java.util.Scanner;

/**
 * Day100
 */
public class Day100 {
  public static void main(String[] args) {
    Scanner z = new Scanner(System.in);
    String pin;
    System.out.print("Masukkan Pin 6 Digit: ");
    pin = z.nextLine();
    while (pin.length() !=6) {
      if(pin.length()<6){
        System.out.println("Pin terlalu pendek!");
      }else{
        System.out.println("Pin terlalu panjang!");
      }
      
      System.out.print("Masukkan Pin: ");
      pin=z.nextLine();
    }
    System.out.println("Pin berhasil di Terima");
  
    }
  }
