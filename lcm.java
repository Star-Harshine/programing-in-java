package heliovedha;
import java.util.Scanner;

public class LCM {
	public static void main(String[] arg)
	{
		System.out.println("enter th two value for claculating lcm:");
		Scanner sc=new Scanner(System.in);
		int a= sc.nextInt();
		int b= sc.nextInt();
		int c=sc.nextInt();
		int d=a;
		int g=b;
		while(g!=0)//similar to the calculation of hcf
		{
			int t=g;
			g=d % g;
			d=t;
		}
		int gcd=d;
		int temp=c;
		while(temp!=0)
		{
			int h=temp;
			temp=gcd % temp;
			gcd=h;
		}
		int lcm=(a*b*c)/gcd;
		System.out.println(lcm);
		
	}

}/*int a = 12, b = 18;
int gcd = a, temp = b;

while(temp != 0){
    int t = temp;
    temp = gcd % temp;
    gcd = t;
}
int lcm = (a * b) / gcd;
System.out.println(lcm); chat gpt code for reference*/

