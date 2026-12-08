import java.util.Scanner;
/**
 * Day99 Latihan Deretan Bilangan prima dari 1-N
 */
public class Day99 {
    // Mengecek bilangan prima
    static boolean prima (int angka){
        if(angka<2){
            return false;
        }
        for(int i=2; i<angka; i++){
            if(angka%i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);
        System.out.print("Masukkan batas N: ");
        int n = z.nextInt();

        for( int i=1; i<n; i++){
            if(prima(i)){
                System.out.print(i+" ");
            }
        }
       
         }
        }
    
    
