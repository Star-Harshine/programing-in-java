package heliovedha;
import java.util.Scanner;

public class perfectnumber {
  public static void main(String[] arg)
  {
	  System.out.println("enter the the number");
	  Scanner sc=new Scanner(System.in);
	  int a=sc.nextInt();
	  int sum=0;
	  for(int i=1;i<=a/2;i++)
	  {
		  if(a%i==0)sum+=i;
	  }
	  System.out.println(sum==a ? "perfect":"notperfect");
  }
}