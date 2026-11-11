package Day8Collections;
import java.util.*;
class Product
{
	int productId;
	String productName;
	double price;
	int quantity;
	Product(int productId,String productName,double price,int quantity)
	{
		this.productId=productId;
		this.productName=productName;
		this.price=price;
		this.quantity=quantity;
	}
}
public class Daily_Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Product>list=new ArrayList<Product>();
		Product P1=new Product(101,"Laptop",55000,5);
		Product P2=new Product(102,"Mouse",800,10);
		Product P3=new Product(103,"Keyboard",1500,0);
		double temp=0.0;
		list.add(P1);
		list.add(P2);
		list.add(P3);
		double total=0.0;
		for(Product p:list)
		{
			System.out.println(p.productId+":"+p.productName+":"+p.price+":"+p.quantity);
			if(p.quantity<5)
			{
				System.out.println("Products<5:"+p.productName);
			}
			if(p.price>temp)
			{
				temp=p.price;
			}
			total=total+(p.price*p.quantity);
			if(p.quantity==0)
			{
				list.remove(p);
				break;
				
			}
			
		}

		System.out.println("Total inventory:"+total);
		System.out.println("Most expensive product:"+temp);
		P2.price=1000;
		System.out.println("Updated Mouse Price:"+P2.price);
		System.out.println("Final List:");
		for(Product p:list) {
			System.out.println(p.productId+":"+p.productName+":"+p.price+":"+p.quantity);
		}
		
	}

}
