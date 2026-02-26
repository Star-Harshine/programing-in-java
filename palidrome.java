package heliovedha;
import java.util.Scanner;

public class Palindromenumber {
	public static void main(String[] arg)
	{
      System.out.println("enter the element for palindrom");
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int res=0;
      int a1=0;
      int t=a;
      while(a!=0) {
    	  a1=a%10;
    	  res=res*10+a1;
    	  a=a/10;
      }
      if(res==t)
      {
    	  System.out.println("palindrome");
      }
      else
      {
    	  System.out.println("not a palindrome");
      }
	}

}