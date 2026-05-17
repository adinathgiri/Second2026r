import java.util.*;
public class MaxFinderApp
{
   public static void main(String x[])
   {
      Scanner xyz = new Scanner(System.in);
	  int arr[]=new int[5];//
	  System.out.println("Enter values in arrray");
	  for(int i=0; i<arr.length; i++)
	  { arr[i]=xyz.nextInt();
	  }
	  int result=getMax(arr);
	  System.out.println("Max value is  "+result);
	 
   }
   public static int getMax(int a[])
   {   int max=a[0];
	   for(int i=0; i<a.length; i++)
	   {
	        if(a[i]>max)
			{ max=a[i];
			}
	   }
	   return max;
   }
}