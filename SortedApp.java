import java.util.*;
public class SortedApp
{ public static void main(String x[])
  { Scanner xyz = new Scanner(System.in);
	int m[] = new int[5];
	System.out.println("Enter five values in array");
	for(int i=0; i<m.length; i++)
	{
	   m[i]=xyz.nextInt();
	}
	int result[]= getSort(m);
	System.out.println("Display sorted array");
	for(int i=0; i<result.length; i++)
	{ System.out.printf("%d\t",result[i]);
	}
  }
  public static int [] getSort(int a[])
  {
       for(int i=0; i<a.length; i++)
	   {
	       for(int j=(i+1); j<a.length; j++)
		   {
		       if(a[i]>a[j])
			   { int temp=a[i];
			      a[i]=a[j];
				  a[j]=temp;
			   }
		   }
	   }
	   return a; //base address 
  }
}