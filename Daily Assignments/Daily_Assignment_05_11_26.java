package Day8Collections;
import java.util.*;
public class Daily_Assignment_05_11_26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer>arr2=new ArrayList<Integer>();
		arr2.add(10);
		arr2.add(20);
		arr2.add(30);
		arr2.add(10);
		arr2.add(40);
		arr2.add(20);
		arr2.add(50);
		arr2.add(30);
		System.out.println(arr2);
		Set<Integer>set2=new LinkedHashSet<Integer>();
		
		for(Integer arr3:arr2)
		{
			set2.add(arr3);
			
		}
		System.out.println("Unique elemnts:"+set2);
		System.out.println("Total elemnts:"+set2.size());
	}

}
