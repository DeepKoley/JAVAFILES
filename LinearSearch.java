import java.util.*;

public class LinearSearch
{
    void input()
    {
         
        Scanner sc= new Scanner(System.in);
        System.out.print("How many number which will you want: ");
        int n= sc.nextInt();

        int[]arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }

        System.out.print("Enter Element to Serach: ");
         int key=sc.nextInt();

          boolean found =false;
         for(int i=0;i<arr.length;i++)
         {
            if(arr[i]==arr[key])
            {
                System.out.print("Element" +key+ "found at index: "+i );
                found=true;
                break;
            }
         }

         if(!found)
         {
            System.out.print("\nElement not found in array.");
         }

         
    }

     public static void main(String[] args) {
        LinearSearch ls = new LinearSearch();
        ls.input();
    }
}

