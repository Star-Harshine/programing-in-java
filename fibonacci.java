package heliovedha;
import java.util.Scanner;

public class Fibonnaci {
	public static void main(String[] arg)
	{
		System.out.println("enter the number :");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;
		int t=1;
		int r;
		System.out.println(s);
		System.out.println(t);
		for(int i=2;i<n;i++)
		{
		   r=s+t;
		   System.out.println(r);
		   s=t;
		   t=r;
		}
	}
	

}
