import java.util.Scanner;

public class Day38 {

    public static void main(String[] args) {
       Scanner n = new Scanner(System.in);
       
        System.out.print("masukkan angka\t:");
        int angka = n.nextInt();
        
        if (angka > 0 ){
            System.out.println("positif");
        } else if (angka < 0){
            System.out.println("negatif");
        }else{
            System.out.println("nol");
        }
    }
    
}
