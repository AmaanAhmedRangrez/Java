import java.util.Scanner;

public class clg {
    public static void main(String[] args){

        int a ;int b ;
        System.out.println("Enter no. TO Multiply ");
        System.err.println("Enter no. a : ");
    
        Scanner n = new Scanner (System.in);
        a = n.nextInt();

        System.err.println("Enter no. b :");
        Scanner s = new Scanner (System.in);
        b = s.nextInt();

        int sum = a + b;


       // System.out.println("Enter any no. to find Even or Odd ");
        ///Scanner sc = new Scanner (System.in);

       // int sum = sc.nextInt();
    
         if (sum==0){
            System.err.println("Even ");}
        else if (2%sum==0){
            System.out.println("The sum " + sum + " is ODD");
        }else if (2%sum!= 0) {
            
            System.err.println("The sum " + sum + " is EVEN ");
        }else if (sum==0){
            System.err.println("Even ");
        
        }else{ System.out.println(" Invalid no.");
        }
    }
}