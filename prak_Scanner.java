import java.util.Scanner;

public class prak_Scanner {
    public static void main(String[] args){
        Scanner s1 = new Scanner (System.in);
       
        System.out.print("masukan nilai1 = ");
        int nilai1 = s1.nextInt();
        System.out.print("masukan nilai2 = ");
        int nilai2 = s1.nextInt();
        
        int jumlah = nilai1 + nilai2;
        System.out.println("jumlah = " + jumlah);
        
    }
}


