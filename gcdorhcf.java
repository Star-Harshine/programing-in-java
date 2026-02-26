package heliovedha;
import java.util.Scanner;

public class GCDORHCF {
	public static void main(String[] arg)
	{
		System.out.println("enter any two number for gcf calculation:");
	    Scanner sc=new Scanner(System.in);
	    int a=sc.nextInt();
	    int b=sc.nextInt();
	    while(b!=0)
	    {
	    	int temp=b;
	    	b=a%b;
	    	a=temp;
	    }
	    System.out.println(a);
	}

}