package heliovedha;
import java.util.Scanner;

public class Automorphic {
	public static void main(String[] arg)
	{
		System.out.println("enter the number:");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int square=a*a;
		System.out.println(String.valueOf(square).endsWith(String.valueOf(a))
				? "automorphic":"Not automorphic");
		
	}

}