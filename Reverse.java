import java.util.*;

class Reverse{

    public static void main(String[]args){
         Scanner sc= new Scanner(System.in);
         
         System.out.print("How many numbers will you want: ");
         int n=sc.nextInt();
         

         for(int i =1;i<=n;i++)
         {
            System.out.println("The numbers are: "+i);
         }

         System.out.println("============================\n");
         System.out.println("Reverse Number are: ");
         System.out.println("============================\n");


        for(int i=n;i>0;i--)
        {
            System.out.println("The numbers are: "+i);
        }
    }
}