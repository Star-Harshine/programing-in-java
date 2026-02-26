package heliovedha;
import java.util.Scanner;
public class primeornot {
	public static void main(String arg[]) {
		System.out.println("enter the number for prime:");
		Scanner sc=new Scanner(System.in);
		 int g=sc.nextInt();
		 boolean isprime=true;
		 if(g<=1) isprime=false;
		 else { 
			 for(int i=2;i*i<=g;i++)
		    {
			if(g%i==0) 
		      isprime=false;
			break;
		    }
		 if(isprime==true) System.out.println("prime number");
		 else System.out.println("not a prime number");
	}}

}