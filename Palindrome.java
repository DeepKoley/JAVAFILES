import java.util.*;

class Input
{
    void InputNumbers()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter which will you want: ");
        int n= sc.nextInt();

        checkPalindrome cp= new checkPalindrome();

        cp.isPalindrome(n);


    }

   
}

class checkPalindrome
{
    void isPalindrome(int num)
    {
        int temp=num;
        int rev=0,rem;

        while(num >0)
        {
            rem=num%10;
            rev= (rev*10)+rem;
            num=num/10;

        }

    if (rev == temp) 
    {
        System.out.println(temp + " is Palindrome");
    } 
    else 
    {
        System.out.println(temp + " is NOT Palindrome");
    }
 }

    
}


public class Palindrome
{
  public static void main(String[] args) 
  {
        Input obj = new Input();
        obj.InputNumbers();
  }
}  
