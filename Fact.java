public class Fact{
    public static void main(String[] args){
        int n = 5;
        int factorial = n;
        int i = n - 1;
        while ( i > 1 ){
            factorial = factorial * i;
            i = i - 1;
        }
    System.out.print("Factorial of " + n + " is " + factorial);
   }
} 