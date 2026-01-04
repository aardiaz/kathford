package unit1.encapsulation;

public class ArrrayOfObject {
	
	public static void main(String[] args) {
		
		//create array of product
		
		Product products[] = new Product[5];
		
		//write data
		for(int i=0; i<products.length; i++) {
			Product p = new Product(232,"Mobile","Apple",78000);
			
			products[i] = p;
		}
		//read data
		int tp = 0;
		for(Product pd : products) {
			System.out.println(pd);
			tp += pd.getPrice();
		}
		
		System.out.println("Total price = "+tp);
		
	}

}
