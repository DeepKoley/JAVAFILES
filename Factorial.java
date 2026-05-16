import java.util.*;

class Factorials
{

    int CalculateFactorial(int n)
    {
        int fact=1;

        for(int i=1;i<=n;i++)
        {
            fact= fact*i;

        }
        return fact;
    }

}
public class Factorial
{
    public static void main(String[] args) {
         
        Scanner sc= new Scanner(System.in);

        Factorials obj= new Factorials();

         System.out.print("Enter a number : ");
          int num=sc.nextInt();

          int store= obj.CalculateFactorial(num);

          System.out.print("Factorial is : "+store);



    }
}