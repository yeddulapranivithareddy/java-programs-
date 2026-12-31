public class Div{
    public static void main(String[] args){
        int i = 0;
        for (int n = 1; n <= 100; n++){
            if (n % 5 == 0){ 
                i++; 
            }
         }
    System.out.print( i + " numbers are divisible by 5 between 1 to 100");
        
  }
}