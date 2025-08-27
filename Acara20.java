import java.util.Scanner;

/**
 *
 * @author Anan
 */
public class Acara20{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int nilai;
        nilai = input.nextInt();
        
        if (nilai>=100){
            nilai+=10;
            System.out.println("Nilai lebih dari atau sama dengan 100. Nilai akhir: " + nilai);
        }
        else{
            nilai-=10;
            System.out.println ("Hasil Nilai Akhir adalah" +nilai);
            {
        }
    }
    
    }
}


