import java.util.*;

class NnaturalNumber{

    public static void main(String[]args){
         Scanner sc= new Scanner(System.in);
         
         System.out.print("How many numbers will you want: ");
         int n=sc.nextInt();
         

         for(int i =1;i<=n;i++)
         {
            System.out.println("The numbers are: "+i);
         }
    }
}