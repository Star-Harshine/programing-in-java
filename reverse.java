package heliovedha;
import java.util.Scanner;

public class reversenumber {
	public static void main(String[] arg) {
		System.out.println("enter the number for reverse:");
		Scanner sc=new Scanner (System.in);
		int a=sc.nextInt();
		int res=0;
		int a1;
		while(a!=0)
		{
			a1=a%10;
			res=res*10+a1;
			a=a/10;
		}
		System.out.println(res);
	}

}