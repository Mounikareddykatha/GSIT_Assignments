package Day9;
import java.util.*;

public class WA_Studentsmarks_calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			Scanner sc1=new Scanner(System.in);
			System.out.println("Enter size of array");
			int s=sc1.nextInt();
			int[]arr=new int[s];
			int sum=0;
			System.out.println("Enter marks of "+s+" subjects:");
			
			for(int i=0;i<arr.length;i++)
			{
				int num=sc1.nextInt();
				arr[i]=num;
				sum+=num;
			
			}
			System.out.println("Total Marks:"+sum);
			System.out.println("Average marks:"+sum/arr.length);
			sc1.close();
		}
		catch(InputMismatchException ex) {
			System.out.println("Invalid input! Please enter integer marks.");
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		
		finally
		{
			System.out.println("Marks calculation process completed.");
		}
		
		
	}
	
}
