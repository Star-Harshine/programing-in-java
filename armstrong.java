package heliovedha;
import java.util.Scanner;

public class Armstrongnumber {
  public static void main(String[] agr)
  {
	  System.out.println("enter the number for checking armstrong:");
	  Scanner sc=new Scanner(System.in);
	  int a=sc.nextInt();
	  int res=0;
	  int a1=String.valueOf(a).length();
	  int a2=a;
	  while(a!=0)
	  {
		int h=a%10;
		  res=(int) (res+Math.pow(h,a1));
		  a=a/10;
	  }
	  if(res==a2)
	  {
		  System.out.println("armstong");
	  }
	  else
	  {
		  System.out.println("not armstong");
	  }
  }

}
