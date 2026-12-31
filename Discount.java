import java.util.Scanner;
 
public class Discount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       
        System.out.print("Enter the total bill amount: ");
        int price = sc.nextInt();
      
        if (price > 1000){
        System.out.print("Discount is applicable");
        }
        else {
        System.out.print("Discount is not applicable");
        }
    } 
}
