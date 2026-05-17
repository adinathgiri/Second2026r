import java.util.*;
public class RevApp
{
   public static void main(String x[])
   {  Scanner xyz  = new Scanner(System.in);
      System.out.println("Enter number from keyboard");
	  int n=xyz.nextInt();
	  int rev = getRev(n);//calling 
	  System.out.println("Reverse number is  "+rev);
   }
   public static int getRev(int no) //definition
   {
       int r=0;
	   while(no!=0)
	   {
	      int rem = no % 10;
		  no = no/10;
		  r=r*10+rem;
	   }
	   return r; //return value to calling point 
   }
}