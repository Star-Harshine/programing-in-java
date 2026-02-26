package heliovedha;
import java.util.Scanner;

public class HarshadnumberORNivenNumber {
  public static void main(String[] arg)
  {
	  System.out.println("enter the number");
	  Scanner sc=new Scanner(System.in);
	  int a=sc.nextInt();
	  int temp=a;
	  int sum=0;
	  while(a!=0)
	  {
		  sum+=a%10;
		  a=a/10;
	  }
	  System.out.println(temp%sum==0 ?"harshad":"not harshad");
	  
  }
}