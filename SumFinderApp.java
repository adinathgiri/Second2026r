import java.util.*;
public class SumFinderApp
{  public static void main(String x[])
   {   Scanner xyz = new Scanner(System.in);
	  int arr[]=new int[5];//
	  System.out.println("Enter values in arrray");
	  for(int i=0; i<arr.length; i++)
	  { arr[i]=xyz.nextInt();
	  }
	  int result=getSum(arr);
	  System.out.println("sum of all  value is  "+result); 
   }
   public static int getSum(int a[])
   {   int sum=0;
	   for(int i=0; i<a.length; i++)
	   {
	         sum = sum + a[i];
	   }
	   return sum;
	    
   }
}