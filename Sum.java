import java.util.Scanner;
 
public class Sum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int r = 0

        while (n > 0){
            int c = c + n % 10;
            r = r*10 + c;
            n = n / 10;
         }
       System.out.print(r);
  }
} 


        