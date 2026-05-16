import java.util.*;

class  Function
{
    int CalculateSum(int num1,int num2)
    {
        

        int sum = num1+ num2;

        return sum;
        

    }
}
public class SumTwoNumbers
{
    public static void main(String[]args)
    {
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the Number for num1: ");
        int a= sc.nextInt();
        System.out.print("Enter the Number for num2: ");
        int b= sc.nextInt();

         Function s= new Function();

         int result= s.CalculateSum(a,b);
         
         System.out.println("The sum of two numbers are: "+result);
    }
}