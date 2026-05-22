package PracticeExaples;



class Product
{
	int productId;
	String productName;
	int price;
	
	Product()
	{
		System.out.println("Product Created");
	}
	
	Product(int productId, String productName, int price)
	{
		this.productId=productId;
		this.productName=productName;
		this.price=price;
	}
	
	void displayProduct()
	{
		System.out.println("Product id is:"+productId+" "+"Product Name is: "+productName+" "+"Product Prize is:"+price);
	}
	
}

public class constructorOverloading {

	public static void main(String[] args) 
	{
		
		Product p1= new Product();
		Product p2= new Product(1,"Laptop",25000);
		p2.displayProduct();
		
	}

}
