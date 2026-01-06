package unit1.encapsulation;

public class Product {
	
	private int id;
	private String name;
	private String company;
	private int price;
	
	public Product() {}
	
	public Product(int id, String name, String company, int price) {
		this.id = id;
		this.name = name;
		this.company = company;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", company=" + company + ", price=" + price + "]";
	}

}
