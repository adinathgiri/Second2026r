import java.util.*;
public class StringRevApp
{
    public static void main(String x[])
	{  Scanner xyz  = new Scanner(System.in);
	   System.out.println("Enter string value from keyboard");
	   String s=xyz.nextLine();
	   
	   String result = getRev(s);
	   System.out.println("Result is  "+result);
	}
	public static String getRev(String str)
	{
	    int L=0,R=(str.length()-1);
		StringBuilder newString=new StringBuilder();
		char ch[]=str.toCharArray();
		while(L<R)
		{
		   char temp=ch[L];
		   ch[L]=ch[R];
		   ch[R]=temp;
		   L++;
		   R--;
		} //dcba
		for(int i=0;i<ch.length; i++)
		{
		   newString.append(ch[i]);
		}
		return newString.toString();	
	}
}
