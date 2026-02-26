package heliovedha;
import java.util.Scanner;
public class stringpalindrom {
	public static void main(String args[])
	{
		System.out.println("enter the string");
	    Scanner input=new Scanner(System.in);
	    String  str=input.nextLine();
	    String reverse="";
	    for(int i=str.length()-1;i>=0;i--)
	    {
	    	 reverse=reverse+str.charAt(i);
	    }
	    if(str.equals(reverse))
	    {
	    	System.out.println("***true***");
	    }
	    else
	    {
	    	System.out.println("***false***");
	    }
	}

	private static String charAt(int i) {
		// TODO Auto-generated method stub
		return null;
	}

}