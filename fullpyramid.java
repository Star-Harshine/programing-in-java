package heliovedha;
import java.util.Scanner;


public class fullpyramid {
   public static void main(String[] args) {
	   System.out.println("enter the number of rows needed");
	   Scanner sc=new Scanner(System.in);
	   int n=sc.nextInt();
	   for(int i=0;i<=n;i++)
		   {
		    for(int s=1;s<=n-i;s++) {
		    	System.out.print(" ");
		    }
		    for(int j=1;j<=(2*i-1);j++)
		    {
		    	System.out.print("*");
		    }
		    System.out.println();
		   }
  }

}