package heliovedha;
import java.util.Scanner;
public class max {
	public static void main(String ags[])
	{
		System.out.println("enter the three numbers");
		try (Scanner a = new Scanner(System.in)) {
			int[] g=new int[3];
			for(int i=0;i<3;i++) 
			{
				g[i]=a.nextInt();
			}
			int max=0;
			 g[3]=0;
			for(int i=0;i<3;i++)
			{
				if(g[i]>g[i+1]) {
					max=g[i];
				}
				else {
					max=g[i+1];
				}
			}
			System.out.println("largest"+max);
		}
		
	}

}